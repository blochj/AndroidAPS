package app.aaps.ui.compose.wizardDialog

import app.aaps.core.data.model.CarbsType
import app.aaps.core.data.model.FD
import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

/** Pure meal logic for the multi-food bolus wizard (#5868). */
internal class WizardMealTest {

    private fun food(name: String, carbs: Int, gi: Int? = null) =
        FD(name = name, portion = 100.0, carbs = carbs, gi = gi)

    @Test
    fun `percentage scales carbs with decimals and clamps to 1-500`() {
        assertThat(mealItemOf(food("Croissant", 38), 50).carbs).isEqualTo(19.0)
        assertThat(mealItemOf(food("Croissant", 38), 33).carbs).isWithin(0.001).of(12.54)
        assertThat(mealItemOf(food("Croissant", 38), 0).percentage).isEqualTo(1)
        assertThat(mealItemOf(food("Croissant", 38), 900).percentage).isEqualTo(500)
        assertThat(mealItemOf(food("Croissant", 38), 900).carbs).isEqualTo(190.0)
    }

    @Test
    fun `total is the exact sum rounded once at the end`() {
        // 12.5 + 12.5 = 25 exactly; rounding each item first would give 13 + 13 = 26.
        val items = listOf(mealItemOf(food("A", 25), 50), mealItemOf(food("B", 25), 50))
        assertThat(mealCarbsExact(items)).isEqualTo(25.0)
        assertThat(mealCarbsRounded(items)).isEqualTo(25)
        assertThat(mealCarbsRounded(listOf(mealItemOf(food("A", 25), 50)))).isEqualTo(13)
    }

    @Test
    fun `manual delta survives additions and removals`() {
        var state = WizardDialogUiState(maxCarbs = 200)
            .withAddedMealItem(mealItemOf(food("Croissant", 38), 50))
        assertThat(state.carbs).isEqualTo(19)
        assertThat(state.mealTotalManuallyAdjusted).isFalse()

        state = state.withManualCarbs(24)
        assertThat(state.mealManualDelta).isEqualTo(5)
        assertThat(state.mealTotalManuallyAdjusted).isTrue()

        state = state.withAddedMealItem(mealItemOf(food("Cappuccino", 10), 100))
        assertThat(state.carbs).isEqualTo(34) // 19 + 10 + 5 delta

        state = state.withRemovedMealItem(0)
        assertThat(state.carbs).isEqualTo(15) // 10 + 5 delta
        assertThat(state.mealTotalManuallyAdjusted).isTrue()
    }

    @Test
    fun `removing all foods keeps only the manual delta and clears the auto note`() {
        var state = WizardDialogUiState(maxCarbs = 200)
            .withAddedMealItem(mealItemOf(food("Croissant", 38), 50))
            .withManualCarbs(24)
        state = state.withRemovedMealItem(0)
        assertThat(state.mealItems).isEmpty()
        assertThat(state.carbs).isEqualTo(5)
        assertThat(state.notes).isEmpty()
    }

    @Test
    fun `pre-entered carbs become the delta instead of being dropped or doubled`() {
        val state = WizardDialogUiState(maxCarbs = 200, carbs = 20)
            .withAddedMealItem(mealItemOf(food("Croissant", 38), 50))
        assertThat(state.carbs).isEqualTo(39)
        assertThat(state.mealManualDelta).isEqualTo(20)
    }

    @Test
    fun `total never leaves the allowed range and displayed equals fed`() {
        var state = WizardDialogUiState(maxCarbs = 30)
            .withAddedMealItem(mealItemOf(food("Big", 100), 100))
        assertThat(state.carbs).isEqualTo(30)
        state = state.withRemovedMealItem(0)
        assertThat(state.carbs).isEqualTo(0)
    }

    @Test
    fun `note is automatic until the user edits it`() {
        var state = WizardDialogUiState(maxCarbs = 200)
            .withAddedMealItem(mealItemOf(food("Cornetto farcito", 38), 50))
            .withAddedMealItem(mealItemOf(food("Cappuccino", 10), 100))
        assertThat(state.notes).isEqualTo("Cornetto farcito 50%, Cappuccino 100%")

        state = state.copy(notes = "my note", notesEditedByUser = true)
            .withRemovedMealItem(0)
        assertThat(state.notes).isEqualTo("my note")
    }

    @Test
    fun `weighted GI suggests pizza for slow, cake for medium, bread for fast`() {
        val slow = mealAbsorption(listOf(mealItemOf(food("A", 30, gi = 1), 100), mealItemOf(food("B", 10, gi = 2), 100)))
        assertThat(slow.averageGi).isWithin(0.001).of(1.25)
        assertThat(slow.partial).isFalse()
        assertThat(slow.suggestedCarbsType).isEqualTo(CarbsType.PIZZA)

        val medium = mealAbsorption(listOf(mealItemOf(food("A", 20, gi = 2), 100)))
        assertThat(medium.suggestedCarbsType).isEqualTo(CarbsType.CAKE)

        val fast = mealAbsorption(listOf(mealItemOf(food("A", 20, gi = 3), 100), mealItemOf(food("B", 20, gi = 2), 100)))
        assertThat(fast.averageGi).isWithin(0.001).of(2.5)
        assertThat(fast.suggestedCarbsType).isEqualTo(CarbsType.BREAD)
    }

    @Test
    fun `missing GI on a carb food makes the average partial with no suggestion`() {
        val partial = mealAbsorption(listOf(mealItemOf(food("A", 20, gi = 1), 100), mealItemOf(food("B", 20), 100)))
        assertThat(partial.partial).isTrue()
        assertThat(partial.suggestedCarbsType).isNull()

        // A food without carbs does not make it partial, and a legacy non-category GI does.
        val zeroCarb = mealAbsorption(listOf(mealItemOf(food("A", 20, gi = 1), 100), mealItemOf(food("Water", 0), 100)))
        assertThat(zeroCarb.partial).isFalse()
        val legacy = mealAbsorption(listOf(mealItemOf(food("A", 20, gi = 40), 100)))
        assertThat(legacy.partial).isTrue()
        assertThat(legacy.suggestedCarbsType).isNull()
    }

    @Test
    fun `encode decode round-trips name percentage carbs and gi`() {
        val item = WizardMealItem("Cornetto farcito / 50%.x", 50, 19.25, 2)
        assertThat(WizardMealItem.decode(item.encode())).isEqualTo(item)
        assertThat(WizardMealItem.decode(null)).isNull()
        assertThat(WizardMealItem.decode("garbage")).isNull()
        assertThat(WizardMealItem.decode(mealItemOf(food("A", 10), 100).encode())?.gi).isNull()
    }

    @Test
    fun `BLV OFF and manual foods are plain FDs and reach the same CHO total`() {
        // 50% of a 26 g food is exactly 13 g.
        assertThat(mealItemOf(food("Cornetto vuoto", 26), 50).carbs).isEqualTo(13.0)

        // BLV Weissbrot: 48.9 g/100 g stored as whole grams = 49 g; 50% = 24.5 g.
        // OFF Rivella rot: 9 g/100 ml; 100% = 9 g. Exact total 33.5, rounded once = 34.
        val blv = FD(name = "Weissbrot", portion = 100.0, carbs = 49, unit = "g")
        val off = FD(name = "Rivella rot", portion = 100.0, carbs = 9, unit = "ml")
        val state = WizardDialogUiState(maxCarbs = 200)
            .withAddedMealItem(mealItemOf(blv, 50))
            .withAddedMealItem(mealItemOf(off, 100))
        assertThat(state.mealItems.map { it.carbs }).containsExactly(24.5, 9.0).inOrder()
        assertThat(state.carbs).isEqualTo(34)
        assertThat(state.notes).isEqualTo("Weissbrot 50%, Rivella rot 100%")

        // A manually created food with the same values behaves identically.
        val manual = WizardDialogUiState(maxCarbs = 200)
            .withAddedMealItem(mealItemOf(food("Weissbrot", 49), 50))
            .withAddedMealItem(mealItemOf(food("Rivella rot", 9), 100))
        assertThat(manual.carbs).isEqualTo(state.carbs)
        assertThat(manual.notes).isEqualTo(state.notes)
    }
}
