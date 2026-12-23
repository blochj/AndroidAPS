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
    val basalText: String = ""
)

@Immutable
data class CobUiState(
    val text: String = "",
    val carbsReq: Int = 0,
    val cobValue: Double = 0.0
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
    val hasData: Boolean = false
)

/** Last loop run summary for the tappable "why" line; [detail] is the full APS reason. */
@Immutable
data class LoopWhyUiState(
    val summary: String = "",
    val detail: String = ""
)
