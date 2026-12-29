package app.aaps.ui.compose.foodManagement

import app.aaps.core.data.model.FD
import kotlin.math.roundToInt

/**
 * The bundled Swiss Food Composition Database (BLV/FSVO, naehrwertdaten.ch, V7.1) and its
 * one-tap offline import into the food list. Data lives in [BlvFoodData] (generated from the
 * official Excel exports); nothing is downloaded at runtime.
 *
 * Source: Swiss Food Composition Database V7.1, FSVO/BLV, naehrwertdaten.ch — free use with
 * source acknowledgement, which the import dialog shows.
 */

/** Languages the BLV data is bundled in. German is the fallback (Swiss database). */
enum class BlvLanguage { DE, EN, FR, IT }

fun blvLanguageFor(languageTag: String?): BlvLanguage =
    when (languageTag?.lowercase()?.split('-', '_')?.firstOrNull()) {
        "en" -> BlvLanguage.EN
        "fr" -> BlvLanguage.FR
        "it" -> BlvLanguage.IT
        else -> BlvLanguage.DE
    }

/** One BLV food, values per 100 g edible portion, nutrients in tenths of a gram. */
data class BlvFood(
    val id: Int,
    val names: List<String>, // DE, EN, FR, IT — same order as BlvLanguage entries
    val categoryIndex: Int,
    val carbsTenths: Int,
    val fatTenths: Int,
    val proteinTenths: Int,
    val energyKj: Int,
) {

    fun name(language: BlvLanguage): String = names[language.ordinal]

    /** "Category/Subcategory" in [language], as published by BLV. */
    fun categoryPath(language: BlvLanguage): String =
        blvCategoryTables[language.ordinal].getOrElse(categoryIndex) { "" }

    /**
     * As an AAPS food: portion 100 g. FD nutrients are whole grams, so the BLV tenths are
     * rounded once here (11.6 g carbs becomes 12 g). BLV has no GI category: gi stays null.
     */
    fun toFd(language: BlvLanguage): FD {
        val path = categoryPath(language)
        return FD(
            name = name(language),
            category = path.substringBefore('/').ifBlank { null },
            subCategory = path.substringAfter('/', "").ifBlank { null },
            portion = 100.0,
            unit = "g",
            carbs = (carbsTenths / 10.0).roundToInt(),
            fat = (fatTenths / 10.0).roundToInt(),
            protein = (proteinTenths / 10.0).roundToInt(),
            energy = energyKj,
            gi = null,
        )
    }
}

private val blvCategoryTables: List<List<String>> by lazy {
    listOf(blvCategoriesDe, blvCategoriesEn, blvCategoriesFr, blvCategoriesIt)
        .map { chunks -> chunks.flatMap { it.lines() }.filter { it.isNotBlank() } }
}

/** All bundled BLV foods (1,246 in V7.1: 1,216 generic + 30 branded), parsed once. */
val blvFoods: List<BlvFood> by lazy { parseBlvFoods(blvFoodChunks) }

internal fun parseBlvFoods(chunks: List<String>): List<BlvFood> =
    chunks.flatMap { it.lines() }
        .filter { it.isNotBlank() }
        .mapNotNull { line ->
            val p = line.split('|')
            if (p.size != 10) return@mapNotNull null
            BlvFood(
                id = p[0].toIntOrNull() ?: return@mapNotNull null,
                names = p.subList(1, 5),
                categoryIndex = p[5].toIntOrNull() ?: return@mapNotNull null,
                carbsTenths = p[6].toIntOrNull() ?: 0,
                fatTenths = p[7].toIntOrNull() ?: 0,
                proteinTenths = p[8].toIntOrNull() ?: 0,
                energyKj = p[9].toIntOrNull() ?: 0,
            )
        }

/**
 * Which BLV foods an import would add, given the foods already stored, and how many it skips.
 *
 * FD has no source/id field to mark imported entries, so identity is the name: a BLV food is
 * skipped when a stored 100 g food already carries its name in any bundled language. That makes
 * re-import idempotent, also after an app-language change, and it never overwrites a user's
 * edit of an imported food (the edited entry keeps its name, so it is skipped). Renaming an
 * imported food breaks the identity and a re-import would add it again under the BLV name.
 */
fun blvImportPlan(existing: List<FD>, language: BlvLanguage): Pair<List<FD>, Int> {
    val knownNames = existing
        .filter { it.portion == 100.0 && it.unit == "g" }
        .mapTo(HashSet()) { it.name.trim().lowercase() }
    val toImport = mutableListOf<FD>()
    var skipped = 0
    for (food in blvFoods) {
        if (food.names.any { it.trim().lowercase() in knownNames }) {
            skipped++
        } else {
            toImport += food.toFd(language)
            knownNames += food.name(language).trim().lowercase()
        }
    }
    return toImport to skipped
}
