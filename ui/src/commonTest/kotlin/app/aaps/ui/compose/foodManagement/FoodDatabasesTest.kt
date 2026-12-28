package app.aaps.ui.compose.foodManagement

import app.aaps.core.data.model.FD
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.utils.io.ByteReadChannel
import kotlinx.coroutines.test.runTest
import kotlinx.io.IOException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * The bundled Swiss database and the Open Food Facts mapping: counts, rounding, and above
 * all dedupe, because importing 1,246 foods twice must not double the food list.
 */
class FoodDatabasesTest {

    @Test
    fun `bundled BLV data parses to the V7_1 count with four names each`() {
        assertEquals(1246, blvFoods.size)
        assertTrue(blvFoods.all { it.names.size == 4 && it.names.all { name -> name.isNotBlank() } })
        assertEquals(blvFoods.size, blvFoods.map { it.id }.toSet().size)
    }

    @Test
    fun `BLV spot values and rounding to whole grams`() {
        val apple = blvFoods.first { it.id == 378 }
        assertEquals("Apfel, roh", apple.name(BlvLanguage.DE))
        assertEquals("Apple, fresh", apple.name(BlvLanguage.EN))
        val fd = apple.toFd(BlvLanguage.DE)
        assertEquals(100.0, fd.portion)
        assertEquals("g", fd.unit)
        assertEquals(12, fd.carbs) // 11.6 g per 100 g
        assertEquals(222, fd.energy)
        assertNull(fd.gi)

        val bread = blvFoods.first { it.id == 823 }.toFd(BlvLanguage.DE)
        assertEquals("Weissbrot", bread.name)
        assertEquals(49, bread.carbs) // 48.9 g per 100 g
        assertEquals("Brote, Flocken und Frühstückscerealien", bread.category)
        assertEquals("Brote und Brotwaren", bread.subCategory)
    }

    @Test
    fun `BLV import skips foods already present in any language and keeps user edits`() {
        val existing = listOf(
            FD(name = "Apfel, roh", portion = 100.0, unit = "g", carbs = 99), // user-edited import
            FD(name = "White bread", portion = 100.0, unit = "g", carbs = 49), // imported in English
            FD(name = "Weissbrot", portion = 50.0, unit = "g", carbs = 24), // own portion, no identity
        )
        val (toImport, skipped) = blvImportPlan(existing, BlvLanguage.DE)
        assertEquals(2, skipped)
        assertEquals(1244, toImport.size)
        assertTrue(toImport.none { it.name == "Apfel, roh" })
    }

    @Test
    fun `BLV language falls back to German`() {
        assertEquals(BlvLanguage.DE, blvLanguageFor("de-CH"))
        assertEquals(BlvLanguage.EN, blvLanguageFor("en-US"))
        assertEquals(BlvLanguage.FR, blvLanguageFor("fr"))
        assertEquals(BlvLanguage.IT, blvLanguageFor("it_IT"))
        assertEquals(BlvLanguage.DE, blvLanguageFor("es-ES"))
        assertEquals(BlvLanguage.DE, blvLanguageFor(null))
    }

    /**
     * Search-a-licious mock: the Swiss-filtered query (q contains the countries filter)
     * answers [swiss], the unfiltered query answers [world]; barcode lookups go to the
     * world host and answer [barcode]. Null body = HTTP 503, like the old cgi search.
     */
    private fun offClient(
        swiss: String? = null,
        world: String? = null,
        barcode: String? = null,
        failWithIo: Boolean = false,
    ): OpenFoodFactsClient {
        val engine = MockEngine { request ->
            if (failWithIo) throw IOException("offline")
            val body = when {
                request.url.host == "world.openfoodfacts.org" -> barcode
                request.url.parameters["q"]?.contains("switzerland") == true -> swiss
                else -> world
            }
            if (body == null) {
                respond(ByteReadChannel("{}"), HttpStatusCode.ServiceUnavailable, JSON)
            } else {
                respond(ByteReadChannel(body), HttpStatusCode.OK, JSON)
            }
        }
        return OpenFoodFactsClient(HttpClient(engine))
    }

    @Test
    fun `OFF swiss results first, world fills up, duplicates by barcode removed`() = runTest {
        val client = offClient(
            swiss = hits(RIVELLA),
            world = hits(RIVELLA, FREY),
        )
        val result = client.search("rivella")
        val products = (result as OpenFoodFactsClient.Result.Success).products
        assertEquals(listOf("7610097111072", "7616500012134"), products.map { it.code })

        val rivella = products.first().toFd()!!
        assertEquals("Rivella rot", rivella.name) // product_name_de preferred, brand already in it
        assertEquals(100.0, rivella.portion)
        assertEquals("ml", rivella.unit)
        assertEquals(9, rivella.carbs)
        assertEquals(160, rivella.energy)
        assertEquals("Open Food Facts", rivella.category)
        assertEquals("7610097111072", rivella.subCategory)
        assertEquals("Frey", products[1].brand) // "xx:Frey" prefix stripped
    }

    @Test
    fun `OFF barcode lookup uses product API shape`() = runTest {
        val client = offClient(barcode = """{"code":"7613034626844","product":$CHOCAPIC}""")
        val products = (client.search("7613034626844") as OpenFoodFactsClient.Result.Success).products
        assertEquals(1, products.size)
        assertEquals("Chocapic", products.first().name)
        assertEquals("Nestlé", products.first().brand) // comma string, first brand
        assertEquals(74, products.first().toFd()!!.carbs)
    }

    @Test
    fun `OFF product without carbs cannot be added and stored barcode dedupes`() {
        val noCarbs = OffProduct(
            code = "123", name = "Water", brand = null, unit = "ml",
            carbs100 = null, fat100 = 0.0, protein100 = 0.0, energyKj100 = 0.0,
            countries = emptyList()
        )
        assertNull(noCarbs.toFd())

        val stored = listOf(
            FD(name = "Rivella rot", category = "Open Food Facts",
                subCategory = "7610097111072", portion = 100.0, unit = "ml", carbs = 9)
        )
        val again = OffProduct(
            code = "7610097111072", name = "Rivella rot", brand = "Rivella", unit = "ml",
            carbs100 = 9.0, fat100 = 0.0, protein100 = 0.0, energyKj100 = 160.0,
            countries = listOf("en:switzerland")
        )
        assertTrue(again.alreadyStored(stored))
    }

    @Test
    fun `OFF HTTP failure and offline are distinct error results, not crashes`() = runTest {
        assertEquals(
            OpenFoodFactsClient.Result.Error(OffSearchError.HTTP, 503),
            offClient().search("rivella")
        )
        assertEquals(
            OpenFoodFactsClient.Result.Error(OffSearchError.NETWORK),
            offClient(failWithIo = true).search("rivella")
        )
    }

    private fun hits(vararg items: String): String =
        """{"count":${items.size},"hits":[${items.joinToString(",")}]}"""

    companion object {
        private val JSON = headersOf(HttpHeaders.ContentType, "application/json")

        // Search-a-licious hit shape: brands/countries arrays, product_name_de.
        private const val RIVELLA = """
            {"code":"7610097111072","product_name":"Rivella","product_name_de":"Rivella rot",
             "brands":["xx:Rivella"],"countries":["en:france","en:germany","en:switzerland"],
             "nutrition_data_per":"100ml","product_quantity_unit":"ml",
             "nutriments":{"carbohydrates_100g":9,"fat_100g":0,"proteins_100g":0,"energy-kj_100g":160}}
        """

        private const val FREY = """
            {"code":"7616500012134","product_name":"Schokolade","brands":["xx:Frey","xx:Migros"],
             "countries":["en:switzerland"],"nutrition_data_per":"100g",
             "product_quantity_unit":"g",
             "nutriments":{"carbohydrates_100g":32,"fat_100g":50.4,"proteins_100g":7.6,"energy-kj_100g":2359}}
        """

        // Product API shape: brands comma string, countries_tags array.
        private const val CHOCAPIC = """
            {"code":"7613034626844","product_name":"Chocapic","brands":"Nestlé, Chocapic",
             "countries_tags":["en:france","en:switzerland"],"nutrition_data_per":"100g",
             "nutriments":{"carbohydrates_100g":73.6,"fat_100g":4.7,"proteins_100g":6.4,"energy-kj_100g":1638}}
        """
    }
}
