package app.aaps.ui.compose.wizardDialog

import androidx.compose.runtime.Immutable
import app.aaps.core.data.model.CarbsType
import app.aaps.core.data.model.FD
import kotlin.math.floor

/**
 * One stored food added to a bolus wizard meal, scaled by [percentage] (issue #5868).
 *
 * [carbs] is the exact scaled amount in grams and keeps its decimals: a meal total is the exact
 * sum of its items, rounded once at the end, never the sum of individually rounded items.
 * [gi] is the Nightscout GI category (1 = low, 2 = medium, 3 = high) when the food has one;
 * any other stored value is kept as-is here but does not count as a category.
 */
@Immutable
data class WizardMealItem(
    val name: String,
    val percentage: Int,
    val carbs: Double,
    val gi: Int? = null
) {

    /** The treatment-note fragment for this item, e.g. "Cornetto farcito 50%". */
    val noteFragment: String get() = "$name $percentage%"

    /**
     * Route-safe encoding for handing the first meal item from the Food list to the wizard.
     * The name travels as hex UTF-8 so any food name survives a navigation route unchanged.
     */
    fun encode(): String {
        val hexName = name.encodeToByteArray().joinToString("") { byte ->
            (byte.toInt() and 0xFF).toString(16).padStart(2, '0')
        }
        return listOf(hexName, percentage.toString(), carbs.toString(), gi?.toString() ?: "").joinToString(".")
    }

    companion object {

        fun decode(encoded: String?): WizardMealItem? {
            if (encoded.isNullOrBlank()) return null
            val parts = encoded.split(".")
            // The carbs value itself contains a dot, so it arrives as two parts.
            if (parts.size < 4) return null
            val name = runCatching {
                val hex = parts[0]
                require(hex.length % 2 == 0)
                ByteArray(hex.length / 2) { i -> hex.substring(i * 2, i * 2 + 2).toInt(16).toByte() }.decodeToString()
            }.getOrNull() ?: return null
            val percentage = parts[1].toIntOrNull() ?: return null
            val gi = parts.last().toIntOrNull()
            val carbsText = parts.subList(2, parts.size - 1).joinToString(".")
            val carbs = carbsText.toDoubleOrNull() ?: return null
            if (name.isBlank() || !carbs.isFinite() || carbs < 0.0) return null
            return WizardMealItem(name, clampMealPercentage(percentage), carbs, gi)
        }
    }
}

/** Food percentages are 1–500%: half a croissant is 50, five portions are 500. */
fun clampMealPercentage(percentage: Int): Int = percentage.coerceIn(1, 500)

/** The scaled meal item for [food] at [percentage]; the stored food itself is never changed. */
fun mealItemOf(food: FD, percentage: Int): WizardMealItem {
    val clamped = clampMealPercentage(percentage)
    return WizardMealItem(
        name = food.name,
        percentage = clamped,
        carbs = food.carbs * clamped / 100.0,
        gi = food.gi
    )
}

/** Exact meal CHO in grams, decimals kept. */
fun mealCarbsExact(items: List<WizardMealItem>): Double = items.sumOf { it.carbs }

/** Meal CHO rounded once, at the end, halves up. This is the gram value the wizard works with. */
fun mealCarbsRounded(items: List<WizardMealItem>): Int = floor(mealCarbsExact(items) + 0.5).toInt()

/** The automatic treatment note, e.g. "Cornetto farcito 50%, Cappuccino 100%". */
fun mealNote(items: List<WizardMealItem>): String = items.joinToString(", ") { it.noteFragment }

/**
 * CHO-weighted GI category of a meal and the meal type it suggests.
 *
 * Low GI absorbs slowly, so it suggests the delayed split (pizza); high GI absorbs fast, so it
 * suggests all carbs now (bread); medium suggests cake. The suggestion is only ever applied by
 * an explicit tap in the wizard. When a food that contributes carbs has no GI category the
 * average is [partial] and no suggestion is offered: guessing the missing category could move
 * carbs to eCarbs (or back) on no evidence.
 */
@Immutable
data class MealAbsorption(
    val averageGi: Double?,
    val partial: Boolean,
    val suggestedCarbsType: CarbsType?
)

fun mealAbsorption(items: List<WizardMealItem>): MealAbsorption {
    val contributing = items.filter { it.carbs > 0.0 }
    if (contributing.isEmpty()) return MealAbsorption(null, partial = false, suggestedCarbsType = null)
    val known = contributing.filter { it.gi in 1..3 }
    val partial = known.size < contributing.size
    val knownCarbs = known.sumOf { it.carbs }
    val average = if (knownCarbs > 0.0) known.sumOf { it.carbs * (it.gi ?: 0) } / knownCarbs else null
    val suggestion = when {
        partial || average == null -> null
        average < 1.5              -> CarbsType.PIZZA // low GI: slow absorption, delayed split
        average < 2.5              -> CarbsType.CAKE  // medium GI
        else                       -> CarbsType.BREAD // high GI: fast absorption, all carbs now
    }
    return MealAbsorption(average, partial, suggestion)
}

/**
 * The wizard state after the meal list changed: CHO is the exact meal total rounded once, plus
 * the manual delta the user added by editing CHO themselves. The delta survives additions and
 * removals; it is only re-based when the total would leave 0..[maxCarbs], so the displayed CHO
 * is always exactly the CHO handed to the calculation. The note follows the meal until the user
 * edits it ([WizardDialogUiState.notesEditedByUser]).
 */
fun WizardDialogUiState.withMealItems(items: List<WizardMealItem>): WizardDialogUiState {
    val rounded = mealCarbsRounded(items)
    val total = (rounded + mealManualDelta).coerceIn(0, maxCarbs.coerceAtLeast(0))
    return copy(
        mealItems = items,
        carbs = total,
        mealManualDelta = total - rounded,
        notes = if (notesEditedByUser) notes else mealNote(items)
    )
}

/**
 * Adding a food to a wizard that already holds manually entered CHO keeps those grams as the
 * manual delta instead of silently dropping or double-counting them.
 */
fun WizardDialogUiState.withAddedMealItem(item: WizardMealItem): WizardDialogUiState {
    val base = if (mealItems.isEmpty() && mealManualDelta == 0 && carbs > 0) copy(mealManualDelta = carbs) else this
    return base.withMealItems(base.mealItems + item)
}

fun WizardDialogUiState.withRemovedMealItem(index: Int): WizardDialogUiState =
    if (index in mealItems.indices) withMealItems(mealItems.filterIndexed { i, _ -> i != index }) else this

/** A manual CHO edit: with a meal present the difference to the meal total becomes the delta. */
fun WizardDialogUiState.withManualCarbs(value: Int): WizardDialogUiState {
    val clamped = value.coerceIn(0, maxCarbs.coerceAtLeast(0))
    return copy(
        carbs = clamped,
        mealManualDelta = if (mealItems.isEmpty()) mealManualDelta else clamped - mealCarbsRounded(mealItems)
    )
}

/** True when the CHO total differs from the meal sum because the user edited it. */
val WizardDialogUiState.mealTotalManuallyAdjusted: Boolean
    get() = mealItems.isNotEmpty() && mealManualDelta != 0

val WizardDialogUiState.absorption: MealAbsorption
    get() = mealAbsorption(mealItems)
