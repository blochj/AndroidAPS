package app.aaps.ui.compose.overview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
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
import app.aaps.ui.compose.overview.chips.CobUiState
import app.aaps.ui.compose.overview.chips.IobUiState
import app.aaps.ui.compose.overview.chips.LoopWhyUiState
import app.aaps.ui.compose.overview.chips.ProfileCardUiState
import app.aaps.ui.compose.overview.chips.SensitivityUiState

/**
 * Metric cards, last-loop "why" line and large action buttons under the BG / chips / status area.
 *
 * UI only: every value comes from the existing chips/profile/loop state, and the buttons navigate to
 * the same elements the chips and Manage sheet open (same commandsAllowed + client-role gating).
 * The profile card shows the running profile's own name and values, wired in ChipsViewModel.
 */
@Composable
fun OverviewMetricCards(
    iobUiState: IobUiState,
    cobUiState: CobUiState,
    sensitivityUiState: SensitivityUiState,
    profileCardUiState: ProfileCardUiState,
    loopWhyUiState: LoopWhyUiState,
    onNavigate: (NavigationRequest) -> Unit,
    onIobChipClick: () -> Unit,
    commandsAllowed: Boolean = true,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MetricCard(
                title = stringResource(CoreUiStrings.iob),
                value = iobUiState.text,
                detail = listOf(
                    stringResource(CoreUiStrings.bolus_iob_label) to iobUiState.bolusText,
                    stringResource(CoreUiStrings.treatments_wizard_basaliob_label) to iobUiState.basalText
                ).filter { it.second.isNotEmpty() }.joinToString(" · ") { "${it.first} ${it.second}" },
                onClick = onIobChipClick,
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                title = stringResource(CoreUiStrings.cob),
                value = cobUiState.text,
                detail = "",
                modifier = Modifier.weight(1f)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MetricCard(
                title = stringResource(CoreUiStrings.basal_long_label),
                value = profileCardUiState.basalNowText,
                detail = listOf(
                    profileCardUiState.tbrPercentText.takeIf { it.isNotEmpty() }?.let { "TBR $it" },
                    profileCardUiState.basalText.takeIf { it.isNotEmpty() }
                        ?.let { "${stringResource(CoreUiStrings.profile)} $it" }
                ).filterNotNull().joinToString(" · "),
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                title = stringResource(CoreUiStrings.sensitivity),
                value = sensitivityUiState.asText,
                detail = listOf(
                    profileCardUiState.isfText.takeIf { it.isNotEmpty() }
                        ?.let { "${stringResource(CoreUiStrings.isf_short)} $it" },
                    profileCardUiState.icText.takeIf { it.isNotEmpty() }
                        ?.let { "${stringResource(CoreUiStrings.ic_short)} $it" }
                ).filterNotNull().joinToString(" · "),
                modifier = Modifier.weight(1f)
            )
        }
        if (profileCardUiState.hasData) {
            MetricCard(
                title = stringResource(CoreUiStrings.profile),
                value = profileCardUiState.profileName.ifEmpty { stringResource(CoreUiStrings.no_profile_set) },
                detail = listOf(
                    "${stringResource(CoreUiStrings.basal_short)} ${profileCardUiState.basalText}",
                    "${stringResource(CoreUiStrings.target_short)} ${profileCardUiState.targetText}",
                    "${stringResource(CoreUiStrings.isf_short)} ${profileCardUiState.isfText}",
                    "${stringResource(CoreUiStrings.ic_short)} ${profileCardUiState.icText}",
                    "${stringResource(CoreUiStrings.dia_label)} ${profileCardUiState.diaText} h"
                ).joinToString(" · "),
                onClick = { onNavigate(NavigationRequest.Element(ElementType.PROFILE_MANAGEMENT)) },
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (loopWhyUiState.summary.isNotEmpty()) {
            var showWhyDialog by remember { mutableStateOf(false) }
            MetricCard(
                title = loopWhyUiState.summary,
                value = "",
                detail = loopWhyUiState.detail.lineSequence().firstOrNull().orEmpty(),
                onClick = { if (loopWhyUiState.detail.isNotEmpty()) showWhyDialog = true },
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
        // Large action buttons, 2x2, at least 56dp tall for easy tapping.
        val role = LocalClientRole.current
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ActionButton(
                element = ElementType.INSULIN,
                enabled = commandsAllowed && role.allows(ElementType.INSULIN.role),
                onNavigate = onNavigate,
                modifier = Modifier.weight(1f)
            )
            ActionButton(
                element = ElementType.CARBS,
                enabled = commandsAllowed && role.allows(ElementType.CARBS.role),
                onNavigate = onNavigate,
                modifier = Modifier.weight(1f)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ActionButton(
                element = ElementType.TEMP_TARGET_MANAGEMENT,
                enabled = commandsAllowed && role.allows(ElementType.TEMP_TARGET_MANAGEMENT.role),
                onNavigate = onNavigate,
                modifier = Modifier.weight(1f)
            )
            ActionButton(
                element = ElementType.PROFILE_MANAGEMENT,
                // Profile management opens read-only on an unpaired client, like the profile chip.
                enabled = true,
                onNavigate = onNavigate,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun MetricCard(
    title: String,
    value: String,
    detail: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    AapsCard(modifier = modifier, onClick = onClick) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (value.isNotEmpty()) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            if (detail.isNotEmpty()) {
                Text(
                    text = detail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
        }
    }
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
            Text(text = stringResourceOrNull(element.label()) ?: element.name)
        }
    }
}
