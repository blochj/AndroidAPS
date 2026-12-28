package app.aaps.ui.compose.foodManagement

import app.aaps.core.data.model.FD
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders
import io.ktor.http.isSuccess
import kotlinx.coroutines.CancellationException
import kotlinx.io.IOException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlin.math.roundToInt

/**
 * Online search in Open Food Facts (data: Open Food Facts, ODbL), for branded/packaged
 * products the bundled Swiss database does not cover. Only the typed query (or barcode)
 * leaves the phone; no account, no API key, no health data.
 *
 * Name search uses Search-a-licious (search.openfoodfacts.org): the old cgi search
 * (ch/world.openfoodfacts.org/cgi/search.pl) and /api/v2/search now answer HTTP 503
 * "Page accessible to users with an Open Food Facts account" (verified 2026-12-27), while
 * GET https://search.openfoodfacts.org/search?q=reis&page_size=3 returns 200 JSON hits.
 * Swiss results first via the query filter countries:"en:switzerland" (verified: q=reis
 * countries:"en:switzerland" -> 51 hits with nutriments); when that finds fewer than
 * [MIN_SWISS_RESULTS], the unfiltered search runs as well and its extra hits are appended,
 * so a product not sold in Switzerland is still found. A purely numeric query is treated as
 * a barcode and looked up on world.openfoodfacts.org/api/v2/product/{code} (verified 200).
 * Searches happen only on explicit submit, never per keystroke (Open Food Facts asks for
 * at most ~10 searches/minute).
 */
internal class OpenFoodFactsClient(private val http: HttpClient) {

    private val json = Json { ignoreUnknownKeys = true }

    /** Last query and its results, so re-opening the sheet does not spend another search. */
    private var cachedQuery: String? = null
    private var cachedResults: List<OffProduct> = emptyList()

    sealed interface Result {
        data class Success(val products: List<OffProduct>) : Result
        data class Error(val kind: OffSearchError, val httpStatus: Int? = null) : Result
    }

    suspend fun search(query: String): Result {
        val q = query.trim()
        if (q.isBlank()) return Result.Success(emptyList())
        if (q == cachedQuery) return Result.Success(cachedResults)

        val products = try {
            if (q.all { it.isDigit() } && q.length in 8..14) {
                listOfNotNull(barcode(q))
            } else {
                val swiss = searchAlicious(q, swissOnly = true)
                if (swiss.size >= MIN_SWISS_RESULTS) {
                    swiss
                } else {
                    val known = swiss.mapTo(HashSet()) { it.code }
                    swiss + searchAlicious(q, swissOnly = false).filterNot { it.code in known }
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: OffHttpException) {
            return Result.Error(OffSearchError.HTTP, e.status)
        } catch (e: IOException) {
            return Result.Error(OffSearchError.NETWORK)
        } catch (_: Exception) {
            return Result.Error(OffSearchError.BAD_RESPONSE)
        }
        cachedQuery = q
        cachedResults = products
        return Result.Success(products)
    }

    private suspend fun searchAlicious(query: String, swissOnly: Boolean): List<OffProduct> {
        // Strip quotes so a typed query cannot break out of the filter syntax.
        val terms = query.replace("\"", " ").trim()
        val response = http.get("https://$SEARCH_HOST/search") {
            header(HttpHeaders.UserAgent, USER_AGENT)
            parameter("q", if (swissOnly) "$terms countries:\"en:switzerland\"" else terms)
            parameter("page_size", PAGE_SIZE)
            parameter("fields", FIELDS)
        }
        if (!response.status.isSuccess()) throw OffHttpException(response.status.value)
        val root = json.parseToJsonElement(response.bodyAsText()) as? JsonObject
            ?: throw IllegalStateException("bad JSON")
        val hits = root["hits"] as? JsonArray ?: return emptyList()
        return hits.mapNotNull { (it as? JsonObject)?.let(::parseOffProduct) }
    }

    private suspend fun barcode(code: String): OffProduct? {
        val response = http.get("https://$WORLD_HOST/api/v2/product/$code") {
            header(HttpHeaders.UserAgent, USER_AGENT)
            parameter("fields", FIELDS)
        }
        if (response.status.value == 404) return null // unknown barcode: "no products", not an error
        if (!response.status.isSuccess()) throw OffHttpException(response.status.value)
        val root = json.parseToJsonElement(response.bodyAsText()) as? JsonObject
            ?: throw IllegalStateException("bad JSON")
        return (root["product"] as? JsonObject)?.let(::parseOffProduct)
    }

    companion object {
        private const val SEARCH_HOST = "search.openfoodfacts.org"
        private const val WORLD_HOST = "world.openfoodfacts.org"
        private const val USER_AGENT = "AndroidAPS-FoodMultiMeal/4.0.1 (blochj fork; github.com/blochj/AndroidAPS)"
        private const val PAGE_SIZE = 25
        private const val MIN_SWISS_RESULTS = 5
        private const val FIELDS =
            "code,product_name,product_name_de,brands,nutriments,countries,countries_tags," +
                "nutrition_data_per,product_quantity_unit,quantity"
    }
}

/** One Open Food Facts product, values per 100 g (or 100 ml when [unit] is "ml"). */
data class OffProduct(
    val code: String,
    val name: String,
    val brand: String?,
    val unit: String,
    val carbs100: Double?,
    val fat100: Double?,
    val protein100: Double?,
    val energyKj100: Double?,
    val countries: List<String>,
) {

    /** Display/save name, brand included so two same-named products stay distinguishable. */
    val displayName: String
        get() = if (brand.isNullOrBlank() || name.contains(brand, ignoreCase = true)) name else "$name ($brand)"

    /**
     * As an AAPS food: portion 100 g/ml, whole grams as FD stores them. Category marks the
     * source and subCategory carries the barcode, which is the dedupe identity on re-adding.
     * Products without carbohydrate data cannot be used for a meal and return null.
     */
    fun toFd(): FD? {
        val carbs = carbs100 ?: return null
        return FD(
            name = displayName,
            category = OFF_CATEGORY,
            subCategory = code.ifBlank { null },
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
        const val OFF_CATEGORY = "Open Food Facts"
    }
}

/** True when this product is already in the local list (same barcode marker, or same name). */
fun OffProduct.alreadyStored(existing: List<FD>): Boolean =
    existing.any {
        (code.isNotBlank() && it.category == OffProduct.OFF_CATEGORY && it.subCategory == code) ||
            it.name.equals(displayName, ignoreCase = true)
    }

internal fun parseOffProduct(product: JsonObject): OffProduct? {
    // Search-a-licious hits carry product_name_de for German-named products; prefer it
    // (Swiss/German results first), fall back to the generic product_name.
    val name = product.str("product_name_de").trim().ifBlank { product.str("product_name").trim() }
    if (name.isBlank()) return null
    val nutriments = product["nutriments"] as? JsonObject
    fun nutrient(key: String): Double? =
        (nutriments?.get(key) as? JsonPrimitive)?.doubleOrNull
            ?: (nutriments?.get(key) as? JsonPrimitive)?.contentOrNull?.toDoubleOrNull()
    val perMl = product.str("nutrition_data_per") == "100ml" ||
        product.str("product_quantity_unit") == "ml"
    return OffProduct(
        code = product.str("code").trim(),
        name = name,
        brand = parseBrand(product),
        unit = if (perMl) "ml" else "g",
        carbs100 = nutrient("carbohydrates_100g"),
        fat100 = nutrient("fat_100g"),
        protein100 = nutrient("proteins_100g"),
        energyKj100 = nutrient("energy-kj_100g") ?: nutrient("energy_100g"),
        countries = ((product["countries"] as? JsonArray) ?: (product["countries_tags"] as? JsonArray))
            ?.mapNotNull { (it as? JsonPrimitive)?.contentOrNull }
            .orEmpty(),
    )
}

/**
 * First brand, from either shape: Search-a-licious hits have brands as an array with a
 * language prefix ("xx:Rivella", "xx:Gut & Günstig"), the product API has a comma string.
 */
private fun parseBrand(product: JsonObject): String? {
    val raw = when (val brands = product["brands"]) {
        is JsonArray -> (brands.firstOrNull() as? JsonPrimitive)?.contentOrNull
        is JsonPrimitive -> brands.contentOrNull?.split(',')?.firstOrNull()
        else -> null
    }?.trim() ?: return null
    val unprefixed = if (raw.length > 3 && raw[2] == ':') raw.substring(3) else raw
    return unprefixed.trim().ifBlank { null }
}

/** Why an Open Food Facts search failed, so the UI can say more than "check connection". */
enum class OffSearchError { NETWORK, HTTP, BAD_RESPONSE }

private class OffHttpException(val status: Int) : Exception("Open Food Facts HTTP $status")

private fun JsonObject.str(key: String): String =
    (this[key] as? JsonPrimitive)?.contentOrNull ?: ""
