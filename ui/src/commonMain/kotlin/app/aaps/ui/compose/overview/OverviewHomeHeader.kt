package app.aaps.ui.compose.overview

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.aaps.core.data.model.RM
import app.aaps.core.data.model.TrendArrow
import app.aaps.core.interfaces.navigation.ElementType
import app.aaps.core.interfaces.overview.graph.BgInfoData
import app.aaps.core.ui.CoreUiStrings
import app.aaps.core.ui.compose.AapsCard
import app.aaps.core.ui.compose.LocalClientRole
import app.aaps.core.ui.compose.dialogs.OkCancelDialog
import app.aaps.core.ui.compose.navigation.NavigationRequest
import app.aaps.core.ui.compose.statusLevelToColor
import app.aaps.core.ui.compose.stringResource
import app.aaps.ui.UiStrings
import app.aaps.ui.compose.overview.chips.LoopWhyUiState
import app.aaps.ui.compose.overview.chips.RunningModeChip
import app.aaps.ui.compose.overview.statusLights.StatusItem
import app.aaps.ui.compose.overview.statusLights.StatusUiState

/**
 * Compact Home header (UI-Jona v4, stacked layout): smaller BG circle on the left, a compact
 * status block beside it (trend, reservoir, sensor/pump, short loop line), and the edit-pills
 * tile on the right. This replaces the old layout's empty space beside the circle, the separate
 * status bar row, the long loop-reason card and the full-width "Edit home pills" row, so the
 * charts below get the height. Nothing is lost: tapping the status lines expands the full status
 * section, tapping the loop line opens the full loop reason.
 */
@Composable
fun OverviewHomeHeader(
    bgInfo: BgInfoData?,
    timeAgoText: String,
    calcProgress: Int,
    statusState: StatusUiState,
    loopWhyUiState: LoopWhyUiState,
    runningMode: RM.Mode?,
    runningModeText: String,
    runningModeRemaining: String,
    runningModeProgress: Float,
    runningModeSceneManaged: Boolean = false,
    smbEnabled: Boolean = false,
    commandsAllowed: Boolean = true,
    onNavigate: (NavigationRequest) -> Unit,
    onStatusClick: () -> Unit,
    onEditPillsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showWhyDialog by remember { mutableStateOf(false) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 4.dp, end = 4.dp, top = 2.dp, bottom = 4.dp)
            .height(HEADER_HEIGHT),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        BgInfoSection(
            bgInfo = bgInfo,
            timeAgoText = timeAgoText,
            size = BG_CIRCLE_SIZE,
            updateProgress = if (calcProgress in 1..99) calcProgress / 100f else 0f
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                HeaderLine(
                    text = stringResource(UiStrings.overview_trend_label) + " " +
                        (bgInfo?.trendArrow?.takeIf { it != TrendArrow.NONE }?.symbol ?: "–"),
                    bold = true,
                    modifier = Modifier.weight(1f)
                )
                if (runningModeText.isNotEmpty()) {
                    RunningModeChip(
                        mode = runningMode,
                        text = runningModeText,
                        progress = runningModeProgress,
                        remaining = runningModeRemaining,
                        sceneManaged = runningModeSceneManaged,
                        smbEnabled = smbEnabled,
                        enabled = commandsAllowed &&
                            LocalClientRole.current.allows(ElementType.RUNNING_MODE.role),
                        onClick = { onNavigate(NavigationRequest.Element(ElementType.RUNNING_MODE)) }
                    )
                }
            }
            HeaderStatusLine(
                label = stringResource(CoreUiStrings.reservoir_label),
                item = statusState.insulinStatus,
                value = statusState.insulinStatus?.level ?: statusState.insulinStatus?.age,
                onClick = onStatusClick
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                HeaderStatusLine(
                    label = stringResource(CoreUiStrings.sensor_label),
                    item = statusState.sensorStatus,
                    value = statusState.sensorStatus?.age ?: statusState.sensorStatus?.level,
                    onClick = onStatusClick,
                    modifier = Modifier.weight(1f)
                )
                HeaderStatusLine(
                    label = stringResource(CoreUiStrings.pump),
                    item = statusState.batteryStatus,
                    value = statusState.batteryStatus?.level ?: statusState.batteryStatus?.age,
                    onClick = onStatusClick,
                    modifier = Modifier.weight(1f)
                )
            }
            if (loopWhyUiState.summary.isNotEmpty()) {
                HeaderLine(
                    text = loopWhyUiState.summary + " · " + stringResource(UiStrings.overview_loop_ok),
                    modifier = Modifier.clickable {
                        if (loopWhyUiState.detail.isNotEmpty()) showWhyDialog = true
                    }
                )
            } else {
                HeaderLine(text = " ")
            }
        }

        AapsCard(
            onClick = onEditPillsClick,
            modifier = Modifier
                .width(EDIT_TILE_WIDTH)
                .fillMaxHeight()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .padding(horizontal = 4.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                AutoShrinkText(
                    text = stringResource(UiStrings.overview_pills_edit_short),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    minFontSize = 9,
                    maxFontSize = 12
                )
            }
        }
    }

    if (showWhyDialog) {
        OkCancelDialog(
            title = loopWhyUiState.summary,
            message = loopWhyUiState.detail,
            onConfirm = { showWhyDialog = false },
            onDismiss = { showWhyDialog = false }
        )
    }
}

@Composable
private fun HeaderLine(text: String, bold: Boolean = false, modifier: Modifier = Modifier) {
    AutoShrinkText(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = if (bold) FontWeight.SemiBold else FontWeight.Normal,
        color = if (bold) MaterialTheme.colorScheme.onSurface
        else MaterialTheme.colorScheme.onSurfaceVariant,
        minFontSize = 9,
        maxFontSize = 14,
        modifier = modifier
    )
}

/** One status value with its label; the value keeps its status colour, tapping expands status. */
@Composable
private fun HeaderStatusLine(
    label: String,
    item: StatusItem?,
    value: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val color = item?.let {
        statusLevelToColor(if (it.level != null && value == it.level) it.levelStatus else it.ageStatus)
    } ?: MaterialTheme.colorScheme.onSurfaceVariant
    AutoShrinkText(
        text = "$label  ${value ?: "–"}",
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.SemiBold,
        color = color,
        minFontSize = 9,
        maxFontSize = 14,
        modifier = modifier.clickable(onClick = onClick)
    )
}

/** Header height: the BG circle plus its padding; the status block and tile match it. */
private val HEADER_HEIGHT = 116.dp

/** Smaller than the default 126 dp circle, so the header leaves the charts more height. */
private val BG_CIRCLE_SIZE = 108.dp

private val EDIT_TILE_WIDTH = 68.dp
