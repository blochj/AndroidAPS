package app.aaps.ui.compose.overview.chips

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.aaps.core.data.model.GlucoseUnit
import app.aaps.core.interfaces.InterfacesStrings
import app.aaps.core.interfaces.aps.Loop
import app.aaps.core.interfaces.configuration.Config
import app.aaps.core.interfaces.db.PersistenceLayer
import app.aaps.core.interfaces.iob.IobCobCalculator
import app.aaps.core.interfaces.overview.SensitivityOverview
import app.aaps.core.interfaces.overview.graph.OverviewDataCache
import app.aaps.core.interfaces.profile.ProfileFunction
import app.aaps.core.interfaces.profile.ProfileUtil
import app.aaps.core.interfaces.resources.TextResolver
import app.aaps.core.interfaces.rx.bus.RxBus
import app.aaps.core.interfaces.rx.events.EventShowDialog
import app.aaps.core.interfaces.utils.DateUtil
import app.aaps.core.interfaces.utils.DecimalFormatter
import app.aaps.core.keys.StringNonKey
import app.aaps.core.keys.interfaces.Preferences
import app.aaps.core.objects.extensions.round
import app.aaps.core.ui.CoreUiStrings
import app.aaps.core.ui.extensions.displayText
import dev.zacsweers.metro.Assisted
import dev.zacsweers.metro.AssistedFactory
import dev.zacsweers.metro.AssistedInject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Stable
@AssistedInject
class ChipsViewModel(
    @Assisted cache: OverviewDataCache,
    private val iobCobCalculator: IobCobCalculator,
    private val loop: Loop,
    private val config: Config,
    private val persistenceLayer: PersistenceLayer,
    private val sensitivityOverview: SensitivityOverview,
    private val rh: TextResolver,
    private val decimalFormatter: DecimalFormatter,
    private val profileFunction: ProfileFunction,
    private val profileUtil: ProfileUtil,
    private val dateUtil: DateUtil,
    private val preferences: Preferences,
    private val rxBus: RxBus
) : ViewModel() {

    @AssistedFactory
    interface Factory {

        fun create(cache: OverviewDataCache): ChipsViewModel
    }

    private val iobCobTicker = flow {
        while (true) {
            emit(Unit)
            delay(150_000L) // 2.5 minutes
        }
    }.shareIn(viewModelScope, SharingStarted.WhileSubscribed(5000), replay = 1)

    val iobUiState: StateFlow<IobUiState> = iobCobTicker.combine(cache.iobGraphFlow) { _, _ ->
        val bolusIob = iobCobCalculator.calculateIobFromBolus().round()
        val basalIob = iobCobCalculator.calculateIobFromTempBasalsIncludingConvertedExtended().round()
        val total = bolusIob.iob + basalIob.basaliob
        IobUiState(
            text = rh.gs(InterfacesStrings.format_insulin_units, total),
            iobTotal = total,
            bolusText = rh.gs(InterfacesStrings.format_insulin_units, bolusIob.iob),
            basalText = rh.gs(InterfacesStrings.format_insulin_units, basalIob.basaliob),
            bolusShortText = decimalFormatter.to2Decimal(bolusIob.iob),
            basalShortText = decimalFormatter.to2Decimal(basalIob.basaliob)
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = IobUiState()
    )

    val cobUiState: StateFlow<CobUiState> = iobCobTicker.combine(cache.cobGraphFlow) { _, cobGraph ->
        val cobInfo = iobCobCalculator.getCobInfo("ChipsViewModel COB")
        var cobText = cobInfo.displayText(rh, decimalFormatter)
            ?: rh.gs(CoreUiStrings.value_unavailable_short)
        var carbsReq = 0

        val constraintsProcessed = loop.lastRun?.constraintsProcessed
        val lastRun = loop.lastRun
        if (config.APS && constraintsProcessed != null && lastRun != null) {
            if (constraintsProcessed.carbsReq > 0) {
                val lastCarbsTime = persistenceLayer.getNewestCarbs()?.timestamp ?: 0L
                if (lastCarbsTime < lastRun.lastAPSRun) {
                    cobText = rh.gs(CoreUiStrings.value_with_unit, cobText, rh.gs(CoreUiStrings.value_with_unit, constraintsProcessed.carbsReq.toString(), rh.gs(CoreUiStrings.required)))
                }
                carbsReq = constraintsProcessed.carbsReq
            }
        }

        CobUiState(
            text = cobText,
            carbsReq = carbsReq,
            cobValue = cobInfo.displayCob ?: 0.0,
            // Remaining absorption: when the COB decay curve reaches ~0 in the future.
            timeLeftText = if ((cobInfo.displayCob ?: 0.0) > 0.5) {
                cobGraph.cob.firstOrNull { it.timestamp > dateUtil.now() && it.value <= 0.5 }
                    ?.let { dateUtil.untilString(it.timestamp, rh, withParentheses = false) } ?: ""
            } else ""
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CobUiState()
    )

    // The IOB graph is published before the loop runs in the same calculation chain, so on its
    // own it would show the previous loop's ratio and variable ISF. Predictions are published
    // right after the loop ran on the master, and right after a device status came in on a
    // client, so they carry the fresh values on both sides.
    val sensitivityUiState: StateFlow<SensitivityUiState> = combine(iobCobTicker, cache.iobGraphFlow, cache.predictionsFlow) { _, _, _ ->
        buildSensitivityUiState()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SensitivityUiState()
    )

    private suspend fun buildSensitivityUiState(): SensitivityUiState {
        // Worked out in one place for the chip, its dialog and the watch - see SensitivityOverview
        val data = sensitivityOverview.build()
        return SensitivityUiState(
            asText = data.asText,
            isfFrom = data.isfFrom,
            isfTo = data.isfTo,
            isfStep = data.isfStep,
            dialogText = data.lines.joinToString("\n"),
            ratio = data.ratio,
            isEnabled = data.isEnabled,
            hasData = data.hasData
        )
    }

    /**
     * Running-profile values for the overview profile / basal metric cards. Read from the effective
     * profile (never hardcoded); refreshed on the same ticker / graph publications as the chips.
     */
    val profileCardUiState: StateFlow<ProfileCardUiState> = combine(
        iobCobTicker, cache.iobGraphFlow, cache.profileFlow, cache.tempTargetFlow
    ) { _, _, profileData, tempTargetData ->
        val now = dateUtil.now()
        buildProfileCardUiState(
            profilePercentage = profileData?.percentage,
            profileRemainingText = profileData
                ?.takeIf { it.duration > 0 && it.timestamp + it.duration > now }
                ?.let { dateUtil.untilString(it.timestamp + it.duration, rh, withParentheses = false) } ?: "",
            // targetRangeText is always the current target: temp target, APS-adjusted, or profile
            tempTargetShortText = tempTargetData?.targetRangeText ?: "",
            tempTargetRemainingText = tempTargetData
                ?.takeIf { it.duration > 0 && it.timestamp + it.duration > now }
                ?.let { dateUtil.untilString(it.timestamp + it.duration, rh, withParentheses = false) } ?: ""
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ProfileCardUiState()
    )

    private suspend fun buildProfileCardUiState(
        profilePercentage: Int?,
        profileRemainingText: String = "",
        tempTargetShortText: String = "",
        tempTargetRemainingText: String = ""
    ): ProfileCardUiState {
        val profile = profileFunction.getProfile() ?: return ProfileCardUiState()
        val basalData = iobCobCalculator.getBasalData(profile, dateUtil.now())
        val basalNow = if (basalData.isTempBasalRunning) basalData.tempBasalAbsolute else basalData.basal
        val tbrPercent = if (basalData.isTempBasalRunning && basalData.basal > 0.0)
            rh.gs(CoreUiStrings.formatPercent, basalNow / basalData.basal * 100.0) else ""
        return ProfileCardUiState(
            profileName = profileFunction.getOriginalProfileName(),
            basalText = rh.gs(CoreUiStrings.pump_base_basal_rate, profile.getBasal()),
            basalNowText = rh.gs(CoreUiStrings.pump_base_basal_rate, basalNow),
            tbrPercentText = tbrPercent,
            targetText = profileUtil.fromMgdlToStringWithUnits(profile.getTargetMgdl()),
            isfText = profileUtil.fromMgdlToStringWithUnits(profile.getIsfMgdl("OverviewProfileCard")),
            icText = decimalFormatter.to1Decimal(profile.getIc()),
            diaText = decimalFormatter.to1Decimal(profile.iCfg.dia),
            profilePercentText = profilePercentage?.let { rh.gs(CoreUiStrings.formatPercent, it.toDouble()) } ?: "",
            basalNowShortText = decimalFormatter.to2Decimal(basalNow),
            targetShortText = tempTargetShortText.ifEmpty {
                profileUtil.fromMgdlToStringInUnits(profile.getTargetMgdl())
            },
            targetUnitText = rh.gs(
                if (profileUtil.units == GlucoseUnit.MMOL) CoreUiStrings.mmol else CoreUiStrings.mgdl
            ),
            tempTargetRemainingText = tempTargetRemainingText,
            isfShortText = profileUtil.fromMgdlToStringInUnits(profile.getIsfMgdl("OverviewProfileCard")),
            profileRemainingText = profileRemainingText,
            hasData = true
        )
    }

    /**
     * Last loop run for the tappable "why" line. Summary is time + SMB (when any); the detail is the
     * APS result reason verbatim, so the line never invents an explanation.
     */
    val loopWhyUiState: StateFlow<LoopWhyUiState> = combine(iobCobTicker, cache.predictionsFlow) { _, _ ->
        val lastRun = loop.lastRun
        val result = lastRun?.constraintsProcessed
        if (lastRun == null || result == null) LoopWhyUiState()
        else LoopWhyUiState(
            summary = buildString {
                append(dateUtil.timeString(lastRun.lastAPSRun))
                if (result.smb > 0.0) append(" · SMB ").append(rh.gs(InterfacesStrings.format_insulin_units, result.smb))
            },
            detail = result.reason
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LoopWhyUiState()
    )


    /** Latest steps / heart rate / -BGI / deviation values for optional pill contents. */
    val extraPillsUiState: StateFlow<ExtraPillsUiState> = combine(
        iobCobTicker, cache.stepsGraphFlow, cache.heartRateGraphFlow, cache.bgiGraphFlow, cache.deviationsGraphFlow
    ) { _, steps, heartRate, bgi, deviations ->
        val now = dateUtil.now()
        ExtraPillsUiState(
            stepsText = steps.steps.lastOrNull { it.timestamp <= now }?.let { decimalFormatter.to0Decimal(it.value) } ?: "",
            heartRateText = heartRate.segments.lastOrNull()?.lastOrNull { it.timestamp <= now }
                ?.let { decimalFormatter.to0Decimal(it.value) } ?: "",
            bgiText = bgi.bgi.lastOrNull { it.timestamp <= now }?.let { decimalFormatter.to1Decimal(it.value) } ?: "",
            deviationText = deviations.deviations.lastOrNull { it.timestamp <= now }
                ?.let { decimalFormatter.to1Decimal(it.value) } ?: ""
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ExtraPillsUiState()
    )

    // Home pill/card order + content (UI-Jona v2), persisted per device.
    private val _pillContents = MutableStateFlow(
        runCatching { parsePillContents(preferences.get(StringNonKey.OverviewPillConfig)) }.getOrDefault(DEFAULT_PILL_CONTENTS)
    )
    val pillContents: StateFlow<List<PillContent>> = _pillContents.asStateFlow()

    private fun savePillContents(contents: List<PillContent>) {
        _pillContents.value = contents
        preferences.put(StringNonKey.OverviewPillConfig, serializePillContents(contents))
    }

    fun movePill(index: Int, delta: Int) {
        val contents = _pillContents.value.toMutableList()
        val target = index + delta
        if (index !in contents.indices || target !in contents.indices) return
        val item = contents.removeAt(index)
        contents.add(target, item)
        savePillContents(contents)
    }

    fun replacePill(index: Int, content: PillContent) {
        val contents = _pillContents.value.toMutableList()
        if (index !in contents.indices) return
        // One slot per content: replacing with a content already shown swaps the two slots.
        val existing = contents.indexOf(content)
        if (existing >= 0) contents[existing] = contents[index]
        contents[index] = content
        savePillContents(contents)
    }

    fun resetPills() = savePillContents(DEFAULT_PILL_CONTENTS)

    fun showIobInfo() {
        viewModelScope.launch {
            val bolusIob = iobCobCalculator.calculateIobFromBolus().round()
            val basalIob = iobCobCalculator.calculateIobFromTempBasalsIncludingConvertedExtended().round()
            val total = bolusIob.iob + basalIob.basaliob
            val message = listOf(
                CoreUiStrings.bolus_iob_label to bolusIob.iob,
                CoreUiStrings.treatments_wizard_basaliob_label to basalIob.basaliob,
                CoreUiStrings.iob to total
            ).joinToString("\n") { (label, insulin) ->
                rh.gs(InterfacesStrings.confirmation_line, rh.gs(label), rh.gs(InterfacesStrings.format_insulin_units, insulin))
            }
            rxBus.send(
                EventShowDialog.Ok(
                    title = rh.gs(CoreUiStrings.iob),
                    message = message
                )
            )
        }
    }
}
