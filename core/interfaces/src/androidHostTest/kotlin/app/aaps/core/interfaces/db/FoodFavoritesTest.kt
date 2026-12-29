package app.aaps.core.interfaces.db

import app.aaps.core.data.model.FD
import app.aaps.core.data.model.IDs
import app.aaps.core.keys.StringNonKey
import app.aaps.core.keys.interfaces.Preferences
import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.any
import org.mockito.kotlin.eq
import org.mockito.kotlin.whenever

/**
 * Stars live in preferences, not the database, so this build and stock AAPS can be installed
 * over each other. A food matches by Nightscout id or by name+category, so a star set before
 * the first upload (no id yet) still matches after the id arrives.
 */
internal class FoodFavoritesTest {

    @Mock private lateinit var preferences: Preferences

    private val store = mutableMapOf<String, String>()

    @BeforeEach
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        store.clear()
        whenever(preferences.get(StringNonKey.FoodFavorites)).thenAnswer { store[StringNonKey.FoodFavorites.key] ?: "[]" }
        whenever(preferences.put(eq(StringNonKey.FoodFavorites), any<String>())).thenAnswer {
            store[StringNonKey.FoodFavorites.key] = it.getArgument<String>(1); Unit
        }
    }

    private fun food(name: String = "Apple", category: String? = "Fruit", nsId: String? = null, favorite: Boolean = false) =
        FD(name = name, category = category, portion = 100.0, carbs = 12, favorite = favorite, ids = IDs(nightscoutId = nsId))

    @Test
    fun `starred without a Nightscout id still matches after the id arrives`() {
        FoodFavorites.setStarred(preferences, food(), true)

        assertThat(FoodFavorites.isStarred(preferences, food())).isTrue()
        assertThat(FoodFavorites.isStarred(preferences, food(nsId = "f1"))).isTrue()
        // Same name, other category: a different food.
        assertThat(FoodFavorites.isStarred(preferences, food(category = "Drink", nsId = "f2"))).isFalse()
    }

    @Test
    fun `starred by id matches even after a rename`() {
        FoodFavorites.setStarred(preferences, food(nsId = "f1"), true)

        assertThat(FoodFavorites.isStarred(preferences, food(name = "Apfel", category = null, nsId = "f1"))).isTrue()
    }

    @Test
    fun `unstar removes both keys`() {
        FoodFavorites.setStarred(preferences, food(nsId = "f1"), true)
        FoodFavorites.setStarred(preferences, food(nsId = "f1"), false)

        assertThat(FoodFavorites.isStarred(preferences, food(nsId = "f1"))).isFalse()
        assertThat(FoodFavorites.isStarred(preferences, food())).isFalse()
    }

    @Test
    fun `downloaded stars update the set both ways`() {
        FoodFavorites.setStarred(preferences, food(name = "Pear", nsId = "f2"), true)

        FoodFavorites.applyDownloaded(
            preferences,
            listOf(food(nsId = "f1", favorite = true), food(name = "Pear", nsId = "f2", favorite = false))
        )

        assertThat(FoodFavorites.isStarred(preferences, food(nsId = "f1"))).isTrue()
        assertThat(FoodFavorites.isStarred(preferences, food(name = "Pear", nsId = "f2"))).isFalse()
    }

    @Test
    fun `overlay fills the flag from the set and leaves other foods alone`() {
        FoodFavorites.setStarred(preferences, food(nsId = "f1"), true)

        val result = FoodFavorites.overlay(preferences, listOf(food(nsId = "f1"), food(name = "Pear", nsId = "f2")))

        assertThat(result.map { it.favorite }).containsExactly(true, false).inOrder()
    }
}
