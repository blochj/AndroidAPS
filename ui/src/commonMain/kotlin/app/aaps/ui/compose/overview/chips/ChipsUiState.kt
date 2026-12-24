package app.aaps.ui.compose.overview.chips

import androidx.compose.runtime.Immutable
import app.aaps.core.interfaces.overview.IsfStep

/**
 * What the overview chips show.
 *
 * Kept in their own file rather than beside `ChipsViewModel`: these are plain values with no Android
 * in them, and every composable and preview that reads them can then be shared code.
 */
@Immutable
data class IobUiState(
    val text: String = "",
    val iobTotal: Double = 0.0,
    /** Bolus part of IOB, formatted with units, for the metric card split */
    val bolusText: String = "",
    /** Basal (temp basal / extended) part of IOB, formatted with units */
    val basalText: String = "",
    /** Bolus part without units, for the one-line card detail ("Bolus 0.00 · Basal 0.56") */
    val bolusShortText: String = "",
    /** Basal part without units, for the one-line card detail */
    val basalShortText: String = ""
)

@Immutable
data class CobUiState(
    val text: String = "",
    val carbsReq: Int = 0,
    val cobValue: Double = 0.0,
    /** Remaining absorption time from the COB graph decay, e.g. "40m", empty when unknown */
    val timeLeftText: String = ""
)

@Immutable
data class SensitivityUiState(
    val asText: String = "",
    val isfFrom: String = "",
    val isfTo: String = "",
    val isfStep: IsfStep = IsfStep.SAME,
    val dialogText: String = "",
    val ratio: Double = 1.0,
    val isEnabled: Boolean = true,
    val hasData: Boolean = false
)

/**
 * Current-profile values for the overview profile / basal cards. All strings are formatted in the
 * ViewModel from the running effective profile; empty when no profile is loaded.
 */
@Immutable
data class ProfileCardUiState(
    val profileName: String = "",
    /** Profile basal for now, e.g. "0.85 U/h" */
    val basalText: String = "",
    /** Basal actually running now (temp basal absolute rate when a TBR runs), e.g. "1.02 U/h" */
    val basalNowText: String = "",
    /** Running basal as a share of profile basal, e.g. "120%", empty when no TBR / unknown */
    val tbrPercentText: String = "",
    val targetText: String = "",
    val isfText: String = "",
    val icText: String = "",
    val diaText: String = "",
    /** Running profile switch percentage, e.g. "110%", empty when unknown */
    val profilePercentText: String = "",
    /** Basal actually running now without units, e.g. "1.02", for the compact card */
    val basalNowShortText: String = "",
    /** Target value without units (temp target when one runs, else profile target), e.g. "5.5" */
    val targetShortText: String = "",
    /** Glucose unit for the target detail line, e.g. "mmol/L" */
    val targetUnitText: String = "",
    /** Remaining temp target time, e.g. "42m", empty when no finite temp target runs */
    val tempTargetRemainingText: String = "",
    /** ISF without units, e.g. "5.0", for the sensitivity card detail */
    val isfShortText: String = "",
    /** Remaining timed profile switch time, e.g. "2h15m", empty when permanent */
    val profileRemainingText: String = "",
    val hasData: Boolean = false
)

/** Last loop run summary for the tappable "why" line; [detail] is the full APS reason. */
@Immutable
data class LoopWhyUiState(
    val summary: String = "",
    val detail: String = ""
)

/**
 * Content a Home pill/card can show (UI-Jona v2). The first two slots render as large cards, the
 * rest as a compact row; users reorder slots and replace content in the pill settings, persisted
 * as comma-separated enum names. Only contents with a real data source are listed.
 */
enum class PillContent {
    IOB, COB, BASAL, SENSITIVITY, TARGET, PROFILE, TEMP_TARGET, ISF, IC,
    RESERVOIR, CANNULA, SENSOR, PUMP, STEPS, HEART_RATE, BGI, DEVIATION
}

val DEFAULT_PILL_CONTENTS: List<PillContent> = listOf(
    PillContent.IOB, PillContent.COB, PillContent.BASAL,
    PillContent.SENSITIVITY, PillContent.TARGET, PillContent.PROFILE
)

/** Parse a persisted pill config; unknown names are skipped, empty/invalid falls back to default. */
fun parsePillContents(stored: String): List<PillContent> {
    val parsed = stored.split(',').mapNotNull { name ->
        PillContent.entries.firstOrNull { it.name == name.trim() }
    }.distinct()
    return parsed.ifEmpty { DEFAULT_PILL_CONTENTS }
}

fun serializePillContents(contents: List<PillContent>): String =
    contents.joinToString(",") { it.name }

/** Latest values for the optional pill contents that come from the graph data flows. */
@Immutable
data class ExtraPillsUiState(
    val stepsText: String = "",
    val heartRateText: String = "",
    val bgiText: String = "",
    val deviationText: String = ""
)
