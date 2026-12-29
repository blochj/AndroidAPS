package app.aaps.core.interfaces.db

import app.aaps.core.data.model.FD
import app.aaps.core.keys.StringNonKey
import app.aaps.core.keys.interfaces.Preferences
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/**
 * Starred food favourites, kept in preferences instead of the database (food-database addon).
 *
 * The star syncs through Nightscout as the `favorite` field on the food document, like `gi`.
 * Locally it must NOT be a database column: with the food table identical to stock AAPS, this
 * build and a stock build can be installed over each other (same applicationId/versionCode)
 * without losing the database, history or an active pod. So this phone's copy of the stars is
 * a set of food keys in [StringNonKey.FoodFavorites], and [FD.favorite] is only ever filled in
 * memory: overlaid from this set when foods are read for the UI or uploaded, and written back
 * into this set when foods arrive from Nightscout or a star is toggled.
 *
 * A food is keyed by its Nightscout id when it has one (`id:<nsId>`) and always also by name
 * and category (`name:<name>|<category>`, lowercased). The name key covers foods that have no
 * Nightscout id yet (a fresh BLV/OFF/Migros import before its first upload, or a food starred
 * while offline); once the id arrives the id key matches as well, so the star survives the
 * transition. Matching is by either key.
 */
object FoodFavorites {

    private val json = Json { ignoreUnknownKeys = true }

    /** The keys [food] is starred under: its Nightscout id (if any) and its name+category. */
    fun keysFor(nsId: String?, name: String, category: String?): Set<String> =
        setOfNotNull(
            nsId?.takeIf { it.isNotBlank() }?.let { "id:$it" },
            "name:${name.trim().lowercase()}|${category?.trim()?.lowercase().orEmpty()}"
        )

    fun keysFor(food: FD): Set<String> = keysFor(food.ids.nightscoutId, food.name, food.category)

    fun starredKeys(preferences: Preferences): Set<String> =
        runCatching { json.decodeFromString<List<String>>(preferences.get(StringNonKey.FoodFavorites)) }
            .getOrDefault(emptyList())
            .toSet()

    fun isStarred(preferences: Preferences, food: FD): Boolean =
        keysFor(food).any { it in starredKeys(preferences) }

    /** Star or unstar one food in this phone's set. Both of its keys are added/removed together. */
    fun setStarred(preferences: Preferences, nsId: String?, name: String, category: String?, starred: Boolean) {
        val keys = keysFor(nsId, name, category)
        val current = starredKeys(preferences)
        val updated = if (starred) current + keys else current - keys
        if (updated != current) preferences.put(StringNonKey.FoodFavorites, json.encodeToString(updated.sorted()))
    }

    fun setStarred(preferences: Preferences, food: FD, starred: Boolean) =
        setStarred(preferences, food.ids.nightscoutId, food.name, food.category, starred)

    /**
     * Take the stars of foods that arrived from Nightscout into this phone's set:
     * `favorite = true` stars, `false`/absent unstars. One preferences write for the batch.
     */
    fun applyDownloaded(preferences: Preferences, foods: List<FD>) {
        if (foods.isEmpty()) return
        var updated = starredKeys(preferences)
        foods.forEach { food ->
            updated = if (food.favorite) updated + keysFor(food) else updated - keysFor(food)
        }
        if (updated != starredKeys(preferences)) {
            preferences.put(StringNonKey.FoodFavorites, json.encodeToString(updated.sorted()))
        }
    }

    /** [foods] with [FD.favorite] filled in from this phone's set (database foods always read unstarred). */
    fun overlay(preferences: Preferences, foods: List<FD>): List<FD> {
        val starred = starredKeys(preferences)
        if (starred.isEmpty()) return foods
        return foods.map { food ->
            val isStarred = keysFor(food).any { it in starred }
            if (food.favorite == isStarred) food else food.copy(favorite = isStarred)
        }
    }

    /** One food with [FD.favorite] filled in from this phone's set, for the Nightscout upload. */
    fun overlay(preferences: Preferences, food: FD): FD =
        if (food.favorite) food else food.copy(favorite = isStarred(preferences, food))
}
