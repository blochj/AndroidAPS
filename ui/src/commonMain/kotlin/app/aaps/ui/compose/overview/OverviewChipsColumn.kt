package app.aaps.ui.compose.overview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.aaps.core.data.model.RM
import app.aaps.core.interfaces.navigation.ElementType
import app.aaps.core.ui.compose.LocalClientRole
import app.aaps.core.ui.compose.navigation.NavigationRequest
import app.aaps.ui.compose.overview.chips.RunningModeChip

/**
 * Chips beside the BG circle. Only the running mode stays here (UI-Jona v2): profile, temp
 * target, temp basal, IOB/COB and sensitivity are shown once on the Home pill cards above the
 * charts (see OverviewMetricCards), not repeated as chips.
 */
@Composable
fun OverviewChipsColumn(
    runningMode: RM.Mode?,
    runningModeText: String,
    runningModeRemaining: String,
    runningModeProgress: Float,
    runningModeSceneManaged: Boolean = false,
    smbEnabled: Boolean = false,
    onNavigate: (NavigationRequest) -> Unit,
    // The running-mode chip opens a mutating screen — its click is disabled on an unpaired client
    // (same MASTER_OR_PAIRED_CLIENT gate as nav/Manage), while the chip stays visible as status.
    commandsAllowed: Boolean = true,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        if (runningModeText.isNotEmpty()) {
            RunningModeChip(
                mode = runningMode,
                text = runningModeText,
                progress = runningModeProgress,
                remaining = runningModeRemaining,
                sceneManaged = runningModeSceneManaged,
                smbEnabled = smbEnabled,
                enabled = commandsAllowed && LocalClientRole.current.allows(ElementType.RUNNING_MODE.role),
                onClick = { onNavigate(NavigationRequest.Element(ElementType.RUNNING_MODE)) }
            )
        }
    }
}
