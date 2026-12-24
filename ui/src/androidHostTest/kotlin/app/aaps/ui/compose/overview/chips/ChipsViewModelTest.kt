package app.aaps.ui.compose.overview.chips

import app.aaps.core.interfaces.aps.Loop
import app.aaps.core.interfaces.configuration.Config
import app.aaps.core.interfaces.db.PersistenceLayer
import app.aaps.core.interfaces.iob.IobCobCalculator
import app.aaps.core.interfaces.overview.SensitivityOverview
import app.aaps.core.interfaces.overview.graph.CobGraphData
import app.aaps.core.interfaces.overview.graph.IobGraphData
import app.aaps.core.interfaces.overview.graph.OverviewDataCache
import app.aaps.core.interfaces.profile.ProfileFunction
import app.aaps.core.interfaces.profile.ProfileUtil
import app.aaps.core.interfaces.resources.ResourceHelper
import app.aaps.core.interfaces.rx.bus.RxBus
import app.aaps.core.interfaces.utils.DateUtil
import app.aaps.core.interfaces.overview.graph.BgiGraphData
import app.aaps.core.interfaces.overview.graph.DeviationsGraphData
import app.aaps.core.interfaces.overview.graph.HeartRateGraphData
import app.aaps.core.interfaces.overview.graph.StepsGraphData
import app.aaps.core.interfaces.utils.DecimalFormatter
import app.aaps.core.keys.StringNonKey
import app.aaps.core.keys.interfaces.Preferences
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
internal class ChipsViewModelTest {

    @Mock private lateinit var cache: OverviewDataCache
    @Mock private lateinit var iobCobCalculator: IobCobCalculator
    @Mock private lateinit var loop: Loop
    @Mock private lateinit var config: Config
    @Mock private lateinit var persistenceLayer: PersistenceLayer
    @Mock private lateinit var sensitivityOverview: SensitivityOverview
    @Mock private lateinit var rh: ResourceHelper
    @Mock private lateinit var decimalFormatter: DecimalFormatter
    @Mock private lateinit var profileFunction: ProfileFunction
    @Mock private lateinit var profileUtil: ProfileUtil
    @Mock private lateinit var dateUtil: DateUtil
    @Mock private lateinit var rxBus: RxBus
    @Mock private lateinit var preferences: Preferences

    private lateinit var sut: ChipsViewModel

    @BeforeEach
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        // The stateIn/shareIn coroutines are deferred by StandardTestDispatcher, but the cold combine chains
        // are built at construction, so the cache graph flows they reference must be non-null.
        Dispatchers.setMain(StandardTestDispatcher())
        whenever(cache.iobGraphFlow).thenReturn(MutableStateFlow(IobGraphData(emptyList(), emptyList())))
        whenever(cache.cobGraphFlow).thenReturn(MutableStateFlow(CobGraphData(emptyList(), emptyList())))
        whenever(cache.predictionsFlow).thenReturn(MutableStateFlow(emptyList()))
        whenever(cache.profileFlow).thenReturn(MutableStateFlow(null))
        whenever(cache.stepsGraphFlow).thenReturn(MutableStateFlow(StepsGraphData(emptyList())))
        whenever(cache.heartRateGraphFlow).thenReturn(MutableStateFlow(HeartRateGraphData(emptyList())))
        whenever(cache.bgiGraphFlow).thenReturn(MutableStateFlow(BgiGraphData(emptyList(), emptyList())))
        whenever(cache.deviationsGraphFlow).thenReturn(MutableStateFlow(DeviationsGraphData(emptyList())))
        whenever(preferences.get(StringNonKey.OverviewPillConfig)).thenReturn("")
        sut = ChipsViewModel(cache, iobCobCalculator, loop, config, persistenceLayer, sensitivityOverview, rh, decimalFormatter, profileFunction, profileUtil, dateUtil, preferences, rxBus)
    }

    @AfterEach
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `default uiState exposes empty initial values`() {
        assertThat(sut.iobUiState.value.iobTotal).isEqualTo(0.0)
        assertThat(sut.iobUiState.value.text).isEmpty()
        assertThat(sut.cobUiState.value.text).isEmpty()
        assertThat(sut.cobUiState.value.carbsReq).isEqualTo(0)
        assertThat(sut.sensitivityUiState.value.ratio).isEqualTo(1.0)
        assertThat(sut.sensitivityUiState.value.isEnabled).isTrue()
        assertThat(sut.sensitivityUiState.value.hasData).isFalse()
    }

    @Test
    fun `pill config defaults, moves, replaces with swap, and persists`() {
        // IOB left, COB right by default (UI-Jona v4 mockup)
        assertThat(DEFAULT_PILL_CONTENTS.take(2))
            .containsExactly(PillContent.IOB, PillContent.COB).inOrder()
        assertThat(sut.pillContents.value).containsExactlyElementsIn(DEFAULT_PILL_CONTENTS).inOrder()
        sut.movePill(0, 1)
        assertThat(sut.pillContents.value.take(2)).containsExactly(PillContent.COB, PillContent.IOB).inOrder()
        sut.replacePill(0, PillContent.IOB)
        assertThat(sut.pillContents.value.take(2)).containsExactly(PillContent.IOB, PillContent.COB).inOrder()
        sut.replacePill(5, PillContent.RESERVOIR)
        assertThat(sut.pillContents.value.last()).isEqualTo(PillContent.RESERVOIR)
        assertThat(parsePillContents(serializePillContents(sut.pillContents.value)))
            .containsExactlyElementsIn(sut.pillContents.value).inOrder()
        assertThat(parsePillContents("nonsense")).containsExactlyElementsIn(DEFAULT_PILL_CONTENTS).inOrder()
    }
}
