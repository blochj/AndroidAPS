package app.aaps.ui.compose.foodManagement

import app.aaps.core.data.model.FD
import app.aaps.core.interfaces.db.PersistenceLayer
import app.aaps.core.interfaces.logging.AAPSLogger
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import kotlinx.coroutines.runBlocking
import org.mockito.kotlin.any
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
internal class FoodManagementViewModelTest {

    @Mock private lateinit var persistenceLayer: PersistenceLayer
    @Mock private lateinit var aapsLogger: AAPSLogger

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var sut: FoodManagementViewModel

    @BeforeEach
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        // StandardTestDispatcher defers the init{} loadData() launch (no advanceUntilIdle), so construction
        // stays clean and we test the synchronous update methods against the default state. The observeChanges()
        // cold flow is still built synchronously during init, so it must be stubbed non-null.
        Dispatchers.setMain(testDispatcher)
        whenever(persistenceLayer.observeChanges(FD::class)).thenReturn(emptyFlow())
        sut = FoodManagementViewModel(persistenceLayer, aapsLogger)
    }

    @AfterEach
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `default uiState is loading with empty filters`() {
        val state = sut.uiState.value
        assertThat(state.isLoading).isTrue()
        assertThat(state.searchQuery).isEmpty()
        assertThat(state.filterCategory).isNull()
        assertThat(state.filterSubCategory).isNull()
        assertThat(state.showEditor).isFalse()
    }

    @Test
    fun `setSearchQuery updates the state`() {
        sut.setSearchQuery("apple")

        assertThat(sut.uiState.value.searchQuery).isEqualTo("apple")
    }

    @Test
    fun `setFilterCategory sets category and clears subcategory`() {
        sut.setFilterSubCategory("Sub")
        sut.setFilterCategory("Fruit")

        val state = sut.uiState.value
        assertThat(state.filterCategory).isEqualTo("Fruit")
        assertThat(state.filterSubCategory).isNull()
    }

    @Test
    fun `setFilterSubCategory updates the state`() {
        sut.setFilterSubCategory("Berries")

        assertThat(sut.uiState.value.filterSubCategory).isEqualTo("Berries")
    }

    @Test
    fun `editor update setters update the state`() {
        sut.updateEditorName("Banana")
        sut.updateEditorCategory("Fruit")
        sut.updateEditorSubCategory("Tropical")
        sut.updateEditorPortion("120")
        sut.updateEditorUnit("g")
        sut.updateEditorCarbs("27")
        sut.updateEditorFat("0")
        sut.updateEditorProtein("1")
        sut.updateEditorEnergy("105")

        val state = sut.uiState.value
        assertThat(state.editorName).isEqualTo("Banana")
        assertThat(state.editorCategory).isEqualTo("Fruit")
        assertThat(state.editorSubCategory).isEqualTo("Tropical")
        assertThat(state.editorPortion).isEqualTo("120")
        assertThat(state.editorUnit).isEqualTo("g")
        assertThat(state.editorCarbs).isEqualTo("27")
        assertThat(state.editorFat).isEqualTo("0")
        assertThat(state.editorProtein).isEqualTo("1")
        assertThat(state.editorEnergy).isEqualTo("105")
    }

    @Test
    fun `openEditor with null resets editor fields to defaults and shows editor`() {
        sut.updateEditorName("stale")
        sut.openEditor(null)

        val state = sut.uiState.value
        assertThat(state.showEditor).isTrue()
        assertThat(state.editorFood).isNull()
        assertThat(state.editorName).isEmpty()
        assertThat(state.editorUnit).isEqualTo("g")
        assertThat(state.editorSaveAttempted).isFalse()
    }

    @Test
    fun `closeEditor hides the editor`() {
        sut.openEditor(null)
        sut.closeEditor()

        assertThat(sut.uiState.value.showEditor).isFalse()
    }

    @Test
    fun `add to meal opens read-only preview and percentage steps clamp`() {
        val food = FD(name = "Croissant", portion = 80.0, carbs = 38, gi = 2)
        sut.openAddToMeal(food)

        var state = sut.uiState.value
        assertThat(state.showEditor).isTrue()
        assertThat(state.editorReadOnly).isTrue()
        assertThat(state.editorGi).isEqualTo(2)
        assertThat(state.mealPercentage).isEqualTo(100)

        sut.stepMealPercentage(-5)
        sut.stepMealPercentage(-45)
        assertThat(sut.uiState.value.mealPercentage).isEqualTo(50)
        assertThat(sut.mealItemForAdd()?.carbs).isEqualTo(19.0)
        assertThat(sut.mealItemForAdd()?.gi).isEqualTo(2)
        // The stored food is never changed by the percentage.
        assertThat(food.carbs).isEqualTo(38)

        sut.updateMealPercentageText("900")
        assertThat(sut.uiState.value.mealPercentage).isEqualTo(500)
        sut.updateMealPercentageText("")
        assertThat(sut.uiState.value.mealPercentage).isEqualTo(500)
        state = sut.uiState.value
        assertThat(state.editorCarbs).isEqualTo("38")
    }

    @Test
    fun `cancel while editing from preview discards edits and keeps percentage`() {
        sut.openAddToMeal(FD(name = "Croissant", portion = 80.0, carbs = 38, gi = 1))
        sut.updateMealPercentage(50)
        sut.startEditingFromPreview()
        sut.updateEditorCarbs("99")
        sut.updateEditorGi(3)
        sut.cancelEditor()

        val state = sut.uiState.value
        assertThat(state.showEditor).isTrue()
        assertThat(state.editorReadOnly).isTrue()
        assertThat(state.editorCarbs).isEqualTo("38")
        assertThat(state.editorGi).isEqualTo(1)
        assertThat(state.mealPercentage).isEqualTo(50)
    }

    @Test
    fun `save preserves gi and returns to preview keeping percentage`() {
        runBlocking {
            whenever(persistenceLayer.insertOrUpdateFood(any()))
                .thenReturn(PersistenceLayer.TransactionResult())
        }
        sut.openAddToMeal(FD(name = "Croissant", portion = 80.0, carbs = 38, gi = 2))
        sut.updateMealPercentage(50)
        sut.startEditingFromPreview()
        sut.saveFood()
        testDispatcher.scheduler.advanceUntilIdle()

        val captor = argumentCaptor<FD>()
        runBlocking { verify(persistenceLayer).insertOrUpdateFood(captor.capture()) }
        assertThat(captor.firstValue.gi).isEqualTo(2)
        assertThat(captor.firstValue.carbs).isEqualTo(38)

        val state = sut.uiState.value
        assertThat(state.showEditor).isTrue()
        assertThat(state.editorReadOnly).isTrue()
        assertThat(state.mealPercentage).isEqualTo(50)
    }

    @Test
    fun `clearUndo clears the undo food`() {
        sut.clearUndo()

        assertThat(sut.uiState.value.undoFood).isNull()
    }
}
