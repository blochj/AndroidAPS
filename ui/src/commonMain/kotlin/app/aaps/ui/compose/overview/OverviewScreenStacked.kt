package app.aaps.ui.compose.overview

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.aaps.core.data.model.ActiveSceneState
import app.aaps.core.data.model.RM
import app.aaps.core.data.model.TT
import app.aaps.core.interfaces.overview.graph.TbrState
import app.aaps.core.ui.compose.AapsTheme
import app.aaps.core.ui.compose.LocalConfig
import app.aaps.core.ui.compose.navigation.NavigationRequest
import app.aaps.core.ui.compose.preference.PreferenceSubScreenDef
import app.aaps.ui.compose.main.TempTargetChipState
import app.aaps.ui.compose.main.VersionOverlay
import app.aaps.ui.compose.manageSheet.ManageViewModel
import app.aaps.ui.compose.overview.aapsClient.AapsClientStatusCard
import app.aaps.ui.compose.overview.chips.ChipsViewModel
import app.aaps.ui.compose.overview.graphs.GraphViewModel
import app.aaps.ui.compose.overview.graphs.GraphsSection
import app.aaps.ui.compose.overview.statusLights.StatusViewModel
import app.aaps.ui.compose.scenes.ActiveSceneBanner

@Composable
fun OverviewScreenStacked(
    profileName: String,
    isProfileModified: Boolean,
    profileProgress: Float,
    profileSceneManaged: Boolean = false,
    tempTargetText: String,
    tempTargetState: TempTargetChipState,
    tempTargetProgress: Float,
    tempTargetReason: TT.Reason?,
    tempTargetSceneManaged: Boolean = false,
    runningMode: RM.Mode?,
    runningModeText: String,
    runningModeRemaining: String,
    runningModeProgress: Float,
    runningModeSceneManaged: Boolean = false,
    tbrState: TbrState,
    tbrText: String = "",
    tbrProgress: Float = 0f,
    smbEnabled: Boolean,
    isSimpleMode: Boolean,
    graphViewModel: GraphViewModel,
    chipsViewModel: ChipsViewModel,
    manageViewModel: ManageViewModel,
    statusViewModel: StatusViewModel,
    statusLightsDef: PreferenceSubScreenDef,
    onNavigate: (NavigationRequest) -> Unit,
    onTbrChipClick: () -> Unit,
    onIobChipClick: () -> Unit,
    paddingValues: PaddingValues,
    activeSceneState: ActiveSceneState? = null,
    sceneExpired: Boolean = false,
    activeSceneChainTargetName: String? = null,
    onEndScene: () -> Unit = {},
    onDismissScene: () -> Unit = {},
    endSceneEnabled: Boolean = true,
    commandsAllowed: Boolean = true,
    formatDuration: (Long) -> String = { ms -> "${(ms / 60000L).toInt()}m" },
    /** The "time to eat" bar, under the scene bar. */
    eatReminderBanner: @Composable () -> Unit = {},
    /** Height of the bars drawn over the content in preview mode (a short window, e.g. split screen); added to the end space. */
    overlaidBarsHeight: Dp = 0.dp,
    /** Progress of the IOB / graph calculation, 100 when done. Shown as a thin ring inside the BG ring. */
    calcProgress: Int = 100,
    /**
     * Opens the menu while the top bar is hidden: then the menu button sits in the empty top left corner
     * of the BG circle, where it is in the full bar too. Null while the full bar shows.
     */
    onCompactMenuClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val config = LocalConfig.current
    val bgInfoState by graphViewModel.bgInfoState.collectAsStateWithLifecycle()
    val sensitivityUiState by chipsViewModel.sensitivityUiState.collectAsStateWithLifecycle()
    val iobUiState by chipsViewModel.iobUiState.collectAsStateWithLifecycle()
    val cobUiState by chipsViewModel.cobUiState.collectAsStateWithLifecycle()
    val statusState by statusViewModel.uiState.collectAsStateWithLifecycle()
    val profileCardUiState by chipsViewModel.profileCardUiState.collectAsStateWithLifecycle()
    val loopWhyUiState by chipsViewModel.loopWhyUiState.collectAsStateWithLifecycle()
    val extraPillsUiState by chipsViewModel.extraPillsUiState.collectAsStateWithLifecycle()
    val pillContents by chipsViewModel.pillContents.collectAsStateWithLifecycle()

    var statusExpanded by rememberSaveable { mutableStateOf(false) }
    var showPillSettings by rememberSaveable { mutableStateOf(false) }

    // Header, client card and pill cards stay at the top; the graphs scale into the height that
    // is left, so everything is in view without scrolling (UI-Jona v4). That needs height, see
    // PINNED_LAYOUT_MIN_HEIGHT: in a short window everything scrolls together. Measured outside
    // the padding, so showing and hiding the top bar does not switch it. Above them the version
    // has its own line, so it is not drawn over BG.
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val pinned = maxHeight >= PINNED_LAYOUT_MIN_HEIGHT
        val scrollState = rememberScrollState()
        val metricCards: @Composable () -> Unit = {
            // The short loop line and the edit-pills tile live in the header above, so the
            // cards are only pills + action buttons here.
            OverviewMetricCards(
                iobUiState = iobUiState,
                cobUiState = cobUiState,
                sensitivityUiState = sensitivityUiState,
                profileCardUiState = profileCardUiState,
                extraPillsUiState = extraPillsUiState,
                pillContents = pillContents,
                statusState = statusState,
                profileName = profileName,
                profileProgress = profileProgress,
                tempTargetText = tempTargetText,
                tempTargetProgress = tempTargetProgress,
                loopWhyUiState = loopWhyUiState,
                onNavigate = onNavigate,
                onIobChipClick = onIobChipClick,
                onTbrChipClick = onTbrChipClick,
                onMovePill = chipsViewModel::movePill,
                onReplacePill = chipsViewModel::replacePill,
                onResetPills = chipsViewModel::resetPills,
                commandsAllowed = commandsAllowed,
                showPillSettings = showPillSettings,
                onShowPillSettingsChange = { showPillSettings = it },
                showLoopWhyCard = false,
                showEditRow = false
            )
        }
        val graphs: @Composable (Dp?) -> Unit = { fitToHeight ->
            GraphsSection(
                graphViewModel = graphViewModel, isSimpleMode = isSimpleMode, iobText = iobUiState.text, cobText = cobUiState.text,
                overlaidBarsHeight = overlaidBarsHeight,
                fitToHeight = fitToHeight
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .then(if (pinned) Modifier else Modifier.verticalScroll(scrollState))
        ) {
            // The version above the content, in its own line, so it is not drawn over BG. While the top bar
            // is hidden the menu button is on the left of this line, its lines level with the version text
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = if (onCompactMenuClick != null) VERSION_LINE_MIN_HEIGHT else 0.dp)
            ) {
                VersionOverlay(modifier = Modifier.align(Alignment.CenterEnd))
                if (onCompactMenuClick != null) {
                    CompactMenuButton(onClick = onCompactMenuClick, modifier = ZeroSizeInLine, iconLift = COMPACT_MENU_ICON_LIFT)
                }
            }
            ActiveSceneBanner(
                activeState = activeSceneState,
                expired = sceneExpired,
                chainTargetName = activeSceneChainTargetName,
                onEndClick = onEndScene,
                onDismiss = onDismissScene,
                endEnabled = endSceneEnabled,
                formatDuration = formatDuration
            )
            eatReminderBanner()
            // Compact header (UI-Jona v4): BG circle, status block and edit-pills tile in one
            // row. The status summary and the short loop line live here; tapping them expands
            // the full status section / opens the full loop reason.
            OverviewHomeHeader(
                bgInfo = bgInfoState.bgInfo,
                timeAgoText = bgInfoState.timeAgoText,
                calcProgress = calcProgress,
                statusState = statusState,
                loopWhyUiState = loopWhyUiState,
                runningMode = runningMode,
                runningModeText = runningModeText,
                runningModeRemaining = runningModeRemaining,
                runningModeProgress = runningModeProgress,
                runningModeSceneManaged = runningModeSceneManaged,
                smbEnabled = smbEnabled,
                commandsAllowed = commandsAllowed,
                onNavigate = onNavigate,
                onStatusClick = { statusExpanded = !statusExpanded },
                onEditPillsClick = { showPillSettings = true }
            )

            // On a client, the client status card comes before the status lights
            if (config.AAPSCLIENT) {
                val nsClientStatus by graphViewModel.nsClientStatusFlow.collectAsStateWithLifecycle()
                val flavorTint = when {
                    config.AAPSCLIENT3 -> AapsTheme.generalColors.flavorClient3Tint
                    config.AAPSCLIENT2 -> AapsTheme.generalColors.flavorClient2Tint
                    else               -> AapsTheme.generalColors.flavorClient1Tint
                }
                AapsClientStatusCard(
                    statusData = nsClientStatus,
                    flavorTint = flavorTint
                )
            }

            // The collapsed status row is the header block above; the full section (ages,
            // levels, fill/sensor/battery actions, status-light settings) shows when expanded.
            if (statusExpanded) {
                OverviewStatusSection(
                    sensorStatus = statusState.sensorStatus,
                    insulinStatus = statusState.insulinStatus,
                    cannulaStatus = statusState.cannulaStatus,
                    batteryStatus = statusState.batteryStatus,
                    showFill = statusState.showFill,
                    showPumpBatteryChange = statusState.showPumpBatteryChange,
                    commandsAllowed = commandsAllowed,
                    onNavigate = onNavigate,
                    statusLightsDef = statusLightsDef,
                    expanded = true,
                    onExpandedChange = { statusExpanded = it }
                )
            }

            metricCards()

            if (pinned) {
                // The graphs get exactly the height that is left and scale to fit it, so all
                // of them are visible without scrolling. In a window too short for that (or
                // with banners/status expanded eating the room), they keep their configured
                // heights and scroll instead.
                BoxWithConstraints(modifier = Modifier.weight(1f)) {
                    if (maxHeight >= FIT_GRAPHS_MIN_HEIGHT) {
                        graphs(maxHeight)
                    } else {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(scrollState)
                        ) {
                            graphs(null)
                        }
                    }
                }
            } else {
                graphs(null)
            }
        }
    }
}

/**
 * Least height of the whole overview area, also under the top and bottom bars, for BG, the chips and the
 * status lights to stay at the top while only the graphs scroll. Phones in portrait have it. Landscape
 * that is too narrow for two columns and split screen do not: there the pinned part left the graphs
 * almost no room, so the whole overview scrolls.
 */
private val PINNED_LAYOUT_MIN_HEIGHT = 600.dp

/**
 * Least height left for the graphs section to scale all graphs into it (BG floor 110 dp, three
 * graphs below at 44 dp, belt, padding and the toolbar spacer). Below this the graphs keep
 * their configured heights and scroll.
 */
private val FIT_GRAPHS_MIN_HEIGHT = 340.dp

/**
 * The menu button on the left of the version line. It takes no space in the line, so the line does not
 * grow: its touch area reaches down over the empty top left corner of the round BG circle. The icon is
 * moved up so its three lines span the height of the version line.
 */
private val ZeroSizeInLine = Modifier.layout { measurable, _ ->
    val placeable = measurable.measure(Constraints())
    layout(0, 0) { placeable.place(0, 0) }
}

/** Least height of the version line while the menu button is on it, also in a build that shows no version. */
private val VERSION_LINE_MIN_HEIGHT = 12.dp

/**
 * The icon's lines start 6 dp below the top of its box. Lifted by 2 dp they sit about level with the
 * version text; lifted more, the top line went under the status bar.
 */
private val COMPACT_MENU_ICON_LIFT = 2.dp
