package app.aaps.ui.compose.foodManagement

import app.aaps.core.data.model.FD
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.contentType
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.isSuccess
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlin.math.roundToInt

/**
 * Fallback product search on migros.ch, used only when Open Food Facts finds nothing
 * (or fails), for Swiss Migros own-brand products Open Food Facts does not cover.
 *
 * Migros has no official public API; this uses the same guest endpoints as the Migros
 * website (shapes per the community migros-api-wrapper): a guest token from
 * /authentication/public/v1/api/guest (token in the `leshopch` response header, body
 * {"userid":"guest-..."}), product search POST /onesearch-oc-seaapi/public/v5/search
 * {"regionId":"national","language":"de","query":...} -> {"productIds":[...]}, then
 * GET /product-display/public/v2/product-detail?uids=...&warehouseId=1&storeType=OFFLINE
 * &region=national -> [product] with name/brand/gtins/categories and a nutrition table
 * (productInformation.nutrientsInformation.nutrientsTable: headers + rows of strings
 * like "~ 9 g", energy "~ 160 kJ (~ 37 kcal)"). A barcode is sent as the search query
 * and only products whose gtins contain it are kept.
 *
 * Unofficial, so it can break at any time: every failure is a plain [Result.Error] and
 * the Open Food Facts flow is unaffected. Only the typed query/barcode leaves the phone;
 * guest token is cached in memory and refreshed once on 401/403.
 */
internal class MigrosClient(private val http: HttpClient) {

    private val json = Json { ignoreUnknownKeys = true }
    private var guestToken: String? = null
    private var cachedQuery: String? = null
    private var cachedResults: List<MigrosProduct> = emptyList()

    sealed interface Result {
        data class Success(val products: List<MigrosProduct>) : Result
        data object Error : Result
    }

    suspend fun search(query: String, language: String = "de"): Result {
        val q = query.trim()
        if (q.isBlank()) return Result.Success(emptyList())
        val cacheKey = "$language:$q"
        if (cacheKey == cachedQuery) return Result.Success(cachedResults)
        val products = try {
            val ids = searchIds(q, language).take(MAX_RESULTS)
            if (ids.isEmpty()) {
                emptyList()
            } else {
                val details = productDetails(ids)
                val parsed = details.mapNotNull(::parseMigrosProduct)
                if (q.all { it.isDigit() } && q.length in 8..14) {
                    // Barcode: keep exact GTIN matches; a single result without GTIN
                    // data is kept, anything else would risk the wrong product.
                    val exact = parsed.filter { q in it.gtins }
                    exact.ifEmpty { parsed.filter { it.gtins.isEmpty() }.take(1) }
                } else {
                    parsed
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            return Result.Error
        }
        cachedQuery = cacheKey
        cachedResults = products
        return Result.Success(products)
    }

    private suspend fun searchIds(query: String, language: String): List<String> {
        val body = """{"regionId":"national","language":"$language","productIds":[],"query":${JsonPrimitive(query)},"sortFields":[],"sortOrder":"ASC","algorithm":"DEFAULT"}"""
        val root = withGuestToken { token ->
            http.post("$BASE/onesearch-oc-seaapi/public/v5/search") {
                header(HttpHeaders.Accept, "application/json, text/plain, */*")
                header("leshopch", token)
                contentType(ContentType.Application.Json)
                setBody(body)
            }
        }
        val ids = (root as? JsonObject)?.get("productIds") as? JsonArray ?: return emptyList()
        return ids.mapNotNull { (it as? JsonPrimitive)?.contentOrNull }
    }

    private suspend fun productDetails(ids: List<String>): List<JsonObject> {
        val root = withGuestToken { token ->
            http.get("$BASE/product-display/public/v2/product-detail") {
                header(HttpHeaders.Accept, "application/json, text/plain, */*")
                header("leshopch", token)
                parameter("uids", ids.joinToString(","))
                parameter("warehouseId", 1)
                parameter("storeType", "OFFLINE")
                parameter("region", "national")
            }
        }
        return when (root) {
            is JsonArray -> root.mapNotNull { it as? JsonObject }
            is JsonObject -> listOf(root)
            else -> emptyList()
        }
    }

    /** Run [call] with the guest token; on 401/403 fetch a fresh token and retry once. */
    private suspend fun withGuestToken(call: suspend (String) -> HttpResponse): kotlinx.serialization.json.JsonElement {
        var response = call(guestToken())
        if (response.status.value == 401 || response.status.value == 403) {
            guestToken = null
            response = call(guestToken())
        }
        if (!response.status.isSuccess()) throw MigrosHttpException(response.status.value)
        return json.parseToJsonElement(response.bodyAsText())
    }

    private suspend fun guestToken(): String {
        guestToken?.let { return it }
        val response = http.get("$BASE/authentication/public/v1/api/guest") {
            header(HttpHeaders.Accept, "application/json, text/plain, */*")
        }
        if (!response.status.isSuccess()) throw MigrosHttpException(response.status.value)
        val token = response.headers["leshopch"]?.takeIf { it.isNotBlank() }
            ?: throw IllegalStateException("no guest token")
        guestToken = token
        return token
    }

    companion object {
        private const val BASE = "https://www.migros.ch"
        private const val MAX_RESULTS = 10
    }
}

private class MigrosHttpException(val status: Int) : Exception("Migros HTTP $status")

/** One Migros product, values per 100 g (or 100 ml when [unit] is "ml"). */
data class MigrosProduct(
    val uid: String,
    val name: String,
    val brand: String?,
    val category: String?,
    val gtins: List<String>,
    val unit: String,
    val carbs100: Double?,
    val fat100: Double?,
    val protein100: Double?,
    val energyKj100: Double?,
) {

    val displayName: String
        get() = if (brand.isNullOrBlank() || name.contains(brand, ignoreCase = true)) name else "$name ($brand)"

    /** Dedupe identity stored in FD.subCategory, e.g. "Migros:7610097111072". */
    val marker: String get() = "Migros:${gtins.firstOrNull() ?: uid}"

    /**
     * As an AAPS food: portion 100 g/ml, whole grams as FD stores them, Migros category
     * when present. No carbohydrate data = not usable for a meal, returns null.
     */
    fun toFd(): FD? {
        val carbs = carbs100 ?: return null
        return FD(
            name = displayName,
            category = category?.takeIf { it.isNotBlank() } ?: MIGROS_CATEGORY,
            subCategory = marker,
            portion = 100.0,
            unit = unit,
            carbs = carbs.roundToInt(),
            fat = fat100?.roundToInt(),
            protein = protein100?.roundToInt(),
            energy = energyKj100?.roundToInt(),
            gi = null,
        )
    }

    companion object {
        const val MIGROS_CATEGORY = "Migros"
    }
}

/** True when this product is already in the local list (same Migros marker, or same name). */
fun MigrosProduct.alreadyStored(existing: List<FD>): Boolean =
    existing.any {
        it.subCategory == marker || it.name.equals(displayName, ignoreCase = true)
    }

internal fun parseMigrosProduct(product: JsonObject): MigrosProduct? {
    val info = product["productInformation"] as? JsonObject
    val main = info?.get("mainInformation") as? JsonObject
    val name = product.str("name").ifBlank { product.str("title") }.trim()
    if (name.isBlank()) return null
    val brand = product.str("brand").trim().ifBlank {
        ((main?.get("brand") as? JsonObject)?.str("name") ?: "").trim()
    }.ifBlank { null }
    val categories = (product["categories"] as? JsonArray)
        ?.mapNotNull { (it as? JsonObject)?.str("name")?.trim()?.ifBlank { null } }
        .orEmpty()
    val gtins = (product["gtins"] as? JsonArray)
        ?.mapNotNull { (it as? JsonPrimitive)?.contentOrNull?.trim()?.ifBlank { null } }
        .orEmpty()
    val table = ((info?.get("nutrientsInformation") ?: product["nutrientsInformation"]) as? JsonObject)
        ?.get("nutrientsTable") as? JsonObject
    val nutrition = parseNutritionTable(table)
    return MigrosProduct(
        uid = product.str("uid").ifBlank { product.str("migrosId") },
        name = name,
        brand = brand,
        category = categories.lastOrNull(),
        gtins = gtins,
        unit = nutrition.unit,
        carbs100 = nutrition.carbs,
        fat100 = nutrition.fat,
        protein100 = nutrition.protein,
        energyKj100 = nutrition.energyKj,
    )
}

private data class MigrosNutrition(
    val unit: String = "g",
    val carbs: Double? = null,
    val fat: Double? = null,
    val protein: Double? = null,
    val energyKj: Double? = null,
)

/**
 * Nutrition table: headers label the columns (the per-100 column is the one mentioning
 * 100, unit g or ml), rows label nutrients in the search language with string values
 * ("~ 9 g", "~ 160 kJ (~ 37 kcal)"). Labels matched in de/en/fr/it.
 */
private fun parseNutritionTable(table: JsonObject?): MigrosNutrition {
    if (table == null) return MigrosNutrition()
    val headers = (table["headers"] as? JsonArray)?.map { header ->
        when (header) {
            is JsonObject -> listOf(header.str("label"), header.str("unit")).joinToString(" ")
            is JsonPrimitive -> header.contentOrNull ?: ""
            else -> ""
        }
    }.orEmpty()
    val column = headers.indexOfFirst { it.contains("100") }.takeIf { it >= 0 } ?: 0
    val unit = if (headers.getOrNull(column)?.contains("ml", ignoreCase = true) == true) "ml" else "g"
    var result = MigrosNutrition(unit = unit)
    val rows = (table["rows"] as? JsonArray)?.mapNotNull { it as? JsonObject }.orEmpty()
    for (row in rows) {
        val label = row.str("label").lowercase()
        val value = ((row["values"] as? JsonArray)?.getOrNull(column) as? JsonPrimitive)
            ?.contentOrNull?.let(::parseMigrosValue) ?: continue
        result = when {
            label.containsAny("kohlenhydrat", "carbohydrate", "glucide", "carboidrat") ->
                result.copy(carbs = value)
            label.containsAny("energie", "energy", "énergie", "energia") ->
                result.copy(energyKj = value)
            label.containsAny("eiweiss", "eiweiß", "protein", "protéine", "proteine") ->
                result.copy(protein = value)
            (label.containsAny("fett", "fat", "matières grasses", "grassi")) &&
                !label.containsAny("gesättigt", "satur", "saturé", "saturi") ->
                result.copy(fat = value)
            else -> result
        }
    }
    return result
}

/** First number in a Migros value string: "~ 9 g" -> 9, "~ 0,03 g" -> 0.03, kJ before kcal. */
internal fun parseMigrosValue(raw: String): Double? =
    Regex("""\d+(?:[.,]\d+)?""").find(raw)?.value?.replace(',', '.')?.toDoubleOrNull()

private fun String.containsAny(vararg needles: String): Boolean = needles.any { contains(it) }

private fun JsonObject.str(key: String): String =
    (this[key] as? JsonPrimitive)?.contentOrNull ?: ""
