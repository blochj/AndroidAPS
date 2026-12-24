package app.aaps.ui.compose.overview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.aaps.core.interfaces.navigation.ElementType
import app.aaps.core.ui.CoreUiStrings
import app.aaps.core.ui.compose.AapsCard
import app.aaps.core.ui.compose.LocalClientRole
import app.aaps.core.ui.compose.dialogs.OkCancelDialog
import app.aaps.core.ui.compose.navigation.NavigationRequest
import app.aaps.core.ui.compose.navigation.icon
import app.aaps.core.ui.compose.navigation.label
import app.aaps.core.ui.compose.stringResource
import app.aaps.core.ui.compose.stringResourceOrNull
import app.aaps.ui.UiStrings
import app.aaps.ui.compose.overview.chips.CobUiState
import app.aaps.ui.compose.overview.chips.ExtraPillsUiState
import app.aaps.ui.compose.overview.chips.IobUiState
import app.aaps.ui.compose.overview.chips.LoopWhyUiState
import app.aaps.ui.compose.overview.chips.PillContent
import app.aaps.ui.compose.overview.chips.ProfileCardUiState
import app.aaps.ui.compose.overview.chips.SensitivityUiState
import app.aaps.ui.compose.overview.statusLights.StatusUiState
import kotlin.math.roundToInt

/**
 * Home pills/cards above the charts (UI-Jona v2): the first two configured contents are large
 * cards (IOB/COB by default), the rest a compact row (basal, sensitivity, target, profile by
 * default). Each value appears once here; the old duplicate chips beside BG are gone.
 *
 * Order/content are user-configurable via the Edit button and persisted by ChipsViewModel.
 * Temp target / timed profile switch show remaining time (in the value text) plus a filling
 * timer bar; in the normal state there is no bar. UI only, all values from existing state.
 */
@Composable
fun OverviewMetricCards(
    iobUiState: IobUiState,
    cobUiState: CobUiState,
    sensitivityUiState: SensitivityUiState,
    profileCardUiState: ProfileCardUiState,
    extraPillsUiState: ExtraPillsUiState,
    pillContents: List<PillContent>,
    statusState: StatusUiState,
    profileName: String,
    profileProgress: Float,
    tempTargetText: String,
    tempTargetProgress: Float,
    loopWhyUiState: LoopWhyUiState,
    onNavigate: (NavigationRequest) -> Unit,
    onIobChipClick: () -> Unit,
    onTbrChipClick: () -> Unit,
    onMovePill: (Int, Int) -> Unit,
    onReplacePill: (Int, PillContent) -> Unit,
    onResetPills: () -> Unit,
    commandsAllowed: Boolean = true,
    modifier: Modifier = Modifier
) {
    var showPillSettings by remember { mutableStateOf(false) }

    @Composable
    fun display(content: PillContent): PillDisplay {
        val unavailable = stringResource(CoreUiStrings.value_unavailable_short)
        return when (content) {
            PillContent.IOB          -> PillDisplay(
                title = stringResource(CoreUiStrings.iob),
                value = iobUiState.text.ifEmpty { unavailable },
                detail = listOf(
                    stringResource(CoreUiStrings.bolus_iob_label) to iobUiState.bolusText,
                    stringResource(CoreUiStrings.treatments_wizard_basaliob_label) to iobUiState.basalText
                ).filter { it.second.isNotEmpty() }.joinToString(" · ") { "${it.first} ${it.second}" },
                onClick = onIobChipClick
            )

            PillContent.COB          -> PillDisplay(
                title = stringResource(CoreUiStrings.cob),
                value = cobUiState.text.ifEmpty { unavailable },
                detail = cobUiState.timeLeftText
            )

            PillContent.BASAL        -> PillDisplay(
                title = stringResource(CoreUiStrings.basal_long_label),
                value = profileCardUiState.basalNowText.ifEmpty { unavailable },
                // Absolute rate above, % of profile basal below (100% when no temp basal runs)
                detail = if (profileCardUiState.hasData) profileCardUiState.tbrPercentText.ifEmpty { "100%" } else "",
                onClick = onTbrChipClick
            )

            PillContent.SENSITIVITY  -> PillDisplay(
                title = stringResource(CoreUiStrings.sensitivity),
                value = sensitivityUiState.asText.ifEmpty {
                    if (sensitivityUiState.hasData) "${(sensitivityUiState.ratio * 100).roundToInt()}%" else unavailable
                },
                detail = listOf(
                    profileCardUiState.isfText.takeIf { it.isNotEmpty() }
                        ?.let { "${stringResource(CoreUiStrings.isf_short)} $it" },
                    profileCardUiState.icText.takeIf { it.isNotEmpty() }
                        ?.let { "${stringResource(CoreUiStrings.ic_short)} $it" }
                ).filterNotNull().joinToString(" · ")
            )

            PillContent.TARGET       -> PillDisplay(
                title = stringResource(CoreUiStrings.target_label),
                value = tempTargetText.ifEmpty { profileCardUiState.targetText }.ifEmpty { unavailable },
                detail = "",
                progress = tempTargetProgress.takeIf { it > 0f },
                onClick = if (commandsAllowed) {
                    { onNavigate(NavigationRequest.Element(ElementType.TEMP_TARGET_MANAGEMENT)) }
                } else null
            )

            PillContent.PROFILE      -> PillDisplay(
                title = stringResource(CoreUiStrings.profile),
                value = profileName.ifEmpty { profileCardUiState.profileName }
                    .ifEmpty { stringResource(CoreUiStrings.no_profile_set) },
                detail = profileCardUiState.profilePercentText,
                progress = profileProgress.takeIf { it > 0f },
                onClick = { onNavigate(NavigationRequest.Element(ElementType.PROFILE_MANAGEMENT)) }
            )

            PillContent.TEMP_TARGET  -> PillDisplay(
                title = stringResource(CoreUiStrings.temp_target_management),
                value = tempTargetText.ifEmpty { unavailable },
                detail = "",
                progress = tempTargetProgress.takeIf { it > 0f },
                onClick = if (commandsAllowed) {
                    { onNavigate(NavigationRequest.Element(ElementType.TEMP_TARGET_MANAGEMENT)) }
                } else null
            )

            PillContent.ISF          -> PillDisplay(
                title = stringResource(CoreUiStrings.isf_short),
                value = profileCardUiState.isfText.ifEmpty { unavailable },
                detail = ""
            )

            PillContent.IC           -> PillDisplay(
                title = stringResource(CoreUiStrings.ic_short),
                value = profileCardUiState.icText.ifEmpty { unavailable },
                detail = ""
            )

            PillContent.RESERVOIR    -> PillDisplay(
                title = stringResource(CoreUiStrings.reservoir_label),
                value = statusState.insulinStatus?.level ?: statusState.insulinStatus?.age ?: unavailable,
                detail = if (statusState.insulinStatus?.level != null) statusState.insulinStatus.age else ""
            )

            PillContent.CANNULA      -> PillDisplay(
                title = stringResource(CoreUiStrings.cannula),
                value = statusState.cannulaStatus?.age ?: unavailable,
                detail = statusState.cannulaStatus?.level ?: ""
            )

            PillContent.SENSOR       -> PillDisplay(
                title = stringResource(CoreUiStrings.sensor_label),
                value = statusState.sensorStatus?.age ?: unavailable,
                detail = statusState.sensorStatus?.level ?: ""
            )

            PillContent.PUMP         -> PillDisplay(
                title = stringResource(CoreUiStrings.pump),
                value = statusState.batteryStatus?.level ?: statusState.batteryStatus?.age ?: unavailable,
                detail = if (statusState.batteryStatus?.level != null) statusState.batteryStatus.age else ""
            )

            PillContent.STEPS        -> PillDisplay(
                title = stringResource(CoreUiStrings.graph_series_steps),
                value = extraPillsUiState.stepsText.ifEmpty { unavailable },
                detail = ""
            )

            PillContent.HEART_RATE   -> PillDisplay(
                title = stringResource(CoreUiStrings.graph_series_heart_rate),
                value = extraPillsUiState.heartRateText.ifEmpty { unavailable },
                detail = ""
            )

            PillContent.BGI          -> PillDisplay(
                title = stringResource(CoreUiStrings.bgi_shortname),
                value = extraPillsUiState.bgiText.ifEmpty { unavailable },
                detail = ""
            )

            PillContent.DEVIATION    -> PillDisplay(
                title = stringResource(CoreUiStrings.deviation_shortname),
                value = extraPillsUiState.deviationText.ifEmpty { unavailable },
                detail = ""
            )
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Large cards: first two configured contents (IOB / COB by default)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            pillContents.take(2).forEach { content ->
                PillCard(display = display(content), large = true, modifier = Modifier.weight(1f))
            }
            if (pillContents.size < 2) Spacer(Modifier.weight(1f))
        }
        // Compact row(s): the rest, four per row (basal / sens. / target / profile by default)
        pillContents.drop(2).chunked(4).forEach { rowContents ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowContents.forEach { content ->
                    PillCard(display = display(content), large = false, modifier = Modifier.weight(1f))
                }
                repeat(4 - rowContents.size) { Spacer(Modifier.weight(1f)) }
            }
        }
        if (loopWhyUiState.summary.isNotEmpty()) {
            var showWhyDialog by remember { mutableStateOf(false) }
            PillCard(
                display = PillDisplay(
                    title = loopWhyUiState.summary,
                    value = "",
                    detail = loopWhyUiState.detail.lineSequence().firstOrNull().orEmpty(),
                    onClick = { if (loopWhyUiState.detail.isNotEmpty()) showWhyDialog = true }
                ),
                large = false,
                modifier = Modifier.fillMaxWidth()
            )
            if (showWhyDialog) {
                OkCancelDialog(
                    title = loopWhyUiState.summary,
                    message = loopWhyUiState.detail,
                    onConfirm = { showWhyDialog = false },
                    onDismiss = { showWhyDialog = false }
                )
            }
        }
        // Large action buttons, at least 56dp tall: Bolus / Carbs / Calculator.
        // Temp target and profile are reached from their cards above, not repeated here.
        val role = LocalClientRole.current
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(ElementType.INSULIN, ElementType.CARBS, ElementType.BOLUS_WIZARD).forEach { element ->
                ActionButton(
                    element = element,
                    enabled = commandsAllowed && role.allows(element.role),
                    onNavigate = onNavigate,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = { showPillSettings = true }) {
                Text(text = stringResource(UiStrings.overview_pills_edit))
            }
        }
    }

    if (showPillSettings) {
        PillSettingsDialog(
            pillContents = pillContents,
            titleFor = { content -> display(content).title },
            onMovePill = onMovePill,
            onReplacePill = onReplacePill,
            onResetPills = onResetPills,
            onDismiss = { showPillSettings = false }
        )
    }
}

private data class PillDisplay(
    val title: String,
    val value: String,
    val detail: String,
    val progress: Float? = null,
    val onClick: (() -> Unit)? = null
)

@Composable
private fun PillCard(display: PillDisplay, large: Boolean, modifier: Modifier = Modifier) {
    AapsCard(modifier = modifier, onClick = display.onClick) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(
                text = display.title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (display.value.isNotEmpty()) {
                Text(
                    text = display.value,
                    style = if (large) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (display.detail.isNotEmpty()) {
                Text(
                    text = display.detail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            // Filling timer bar: only while a temp target / timed profile switch runs
            display.progress?.let { progress ->
                LinearProgressIndicator(
                    progress = { progress.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                )
            }
        }
    }
}

/**
 * Pill settings: reorder slots with up/down (first two slots are the large cards), tap a slot to
 * replace its content from all available contents. Changes persist immediately via ChipsViewModel.
 */
@Composable
private fun PillSettingsDialog(
    pillContents: List<PillContent>,
    titleFor: @Composable (PillContent) -> String,
    onMovePill: (Int, Int) -> Unit,
    onReplacePill: (Int, PillContent) -> Unit,
    onResetPills: () -> Unit,
    onDismiss: () -> Unit
) {
    var replacingIndex by remember { mutableStateOf<Int?>(null) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = stringResource(UiStrings.overview_pills_title)) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                val replacing = replacingIndex
                if (replacing == null) {
                    Text(
                        text = stringResource(UiStrings.overview_pills_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    pillContents.forEachIndexed { index, content ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            TextButton(
                                onClick = { replacingIndex = index },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "${index + 1}. ${titleFor(content)}",
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            TextButton(
                                onClick = { onMovePill(index, -1) },
                                enabled = index > 0
                            ) { Text(text = "↑") }
                            TextButton(
                                onClick = { onMovePill(index, 1) },
                                enabled = index < pillContents.lastIndex
                            ) { Text(text = "↓") }
                        }
                    }
                } else {
                    PillContent.entries.forEach { content ->
                        TextButton(
                            onClick = {
                                onReplacePill(replacing, content)
                                replacingIndex = null
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = (if (content == pillContents.getOrNull(replacing)) "✓ " else "") + titleFor(content),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(CoreUiStrings.ok))
            }
        },
        dismissButton = {
            TextButton(onClick = onResetPills) {
                Text(text = stringResource(UiStrings.overview_pills_reset))
            }
        }
    )
}

@Composable
private fun ActionButton(
    element: ElementType,
    enabled: Boolean,
    onNavigate: (NavigationRequest) -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = { onNavigate(NavigationRequest.Element(element)) },
        enabled = enabled,
        modifier = modifier.heightIn(min = 56.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = element.icon(),
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = stringResourceOrNull(element.label()) ?: element.name,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
