package app.aaps.ui.compose.foodManagement

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.intl.Locale
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.aaps.core.data.model.FD
import app.aaps.core.data.model.IDs
import app.aaps.core.data.ue.Action
import app.aaps.core.data.ue.Sources
import app.aaps.core.interfaces.db.PersistenceLayer
import app.aaps.core.interfaces.db.observeChanges
import app.aaps.core.interfaces.concurrent.aapsIoDispatcher
import app.aaps.core.interfaces.logging.AAPSLogger
import app.aaps.core.interfaces.logging.LTag
import app.aaps.core.interfaces.resources.TextRefValueRegistry
import app.aaps.ui.compose.wizardDialog.WizardMealItem
import app.aaps.ui.compose.wizardDialog.clampMealPercentage
import app.aaps.ui.compose.wizardDialog.mealItemOf
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// Registers itself: @ViewModelKey infers the key from the class. No graph entry, and deliberately
// unscoped so each screen gets its own.
@ContributesIntoMap(AppScope::class, binding = binding<ViewModel>())
@ViewModelKey
@Inject
class FoodManagementViewModel(
    private val persistenceLayer: PersistenceLayer,
    private val aapsLogger: AAPSLogger,
) : ViewModel() {


    private val _uiState = MutableStateFlow(FoodManagementUiState())
    val uiState: StateFlow<FoodManagementUiState> = _uiState.asStateFlow()

    /** Derived: foods filtered by current search query and category/subcategory filters */
    val filteredFoods: StateFlow<List<FD>> = uiState
        .distinctUntilChanged { a, b ->
            a.foods === b.foods && a.searchQuery == b.searchQuery &&
                a.filterCategory == b.filterCategory && a.filterSubCategory == b.filterSubCategory
        }
        .map { s ->
            s.foods.filter { food ->
                (s.searchQuery.isBlank() || food.name.contains(s.searchQuery, ignoreCase = true))
                    && (s.filterCategory == null || food.category == s.filterCategory)
                    && (s.filterSubCategory == null || food.subCategory == s.filterSubCategory)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    /** Derived: subcategories available for the currently selected category filter */
    val filteredSubCategories: StateFlow<List<String>> = uiState
        .distinctUntilChanged { a, b -> a.foods === b.foods && a.filterCategory == b.filterCategory }
        .map { s ->
            val foods = s.foods
            val cat = s.filterCategory
            val relevant = if (cat != null) foods.filter { it.category == cat } else foods
            relevant.mapNotNull { it.subCategory }.filter { it.isNotBlank() }.distinct().sorted()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        loadData()
        observeChanges()
    }

    @OptIn(FlowPreview::class)
    private fun observeChanges() {
        persistenceLayer.observeChanges<FD>()
            .debounce(1000L)
            .onEach { loadData() }
            .launchIn(viewModelScope)
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                val foods = persistenceLayer.getFoods()
                val categories = foods.mapNotNull { it.category }.filter { it.isNotBlank() }.distinct().sorted()
                val subCategories = foods.mapNotNull { it.subCategory }.filter { it.isNotBlank() }.distinct().sorted()
                _uiState.update {
                    it.copy(
                        foods = foods,
                        allCategories = categories,
                        allSubCategories = subCategories,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to load foods", e)
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setFilterCategory(category: String?) {
        _uiState.update { it.copy(filterCategory = category, filterSubCategory = null) }
    }

    fun setFilterSubCategory(subCategory: String?) {
        _uiState.update { it.copy(filterSubCategory = subCategory) }
    }

    fun openEditor(food: FD? = null) {
        _uiState.update { it.withEditorFood(food, FoodSheetMode.EDIT) }
    }

    /**
     * The calculator icon (#5868): the same sheet, read-only, with a percentage preview.
     * The editor fields keep the stored values; only the preview scales, so ADD can never
     * write a scaled portion back over the saved food.
     */
    fun openAddToMeal(food: FD) {
        _uiState.update { it.withEditorFood(food, FoodSheetMode.ADD_TO_MEAL) }
    }

    /** Unlock the fields of the add-to-meal preview for editing the stored food. */
    fun startEditingFromPreview() {
        _uiState.update { it.copy(editorEditing = true, editorSaveAttempted = false) }
    }

    /**
     * Cancel while editing from the preview: discard the edits, back to the read-only
     * preview with the percentage kept. In every other state Cancel closes the sheet.
     */
    fun cancelEditor() {
        val state = uiState.value
        if (state.editorMode == FoodSheetMode.ADD_TO_MEAL && state.editorEditing) {
            _uiState.update {
                it.withEditorFood(it.editorFood, FoodSheetMode.ADD_TO_MEAL)
                    .copy(mealPercentage = it.mealPercentage, mealPercentageText = it.mealPercentageText)
            }
        } else {
            closeEditor()
        }
    }

    fun updateMealPercentage(percentage: Int) {
        val clamped = clampMealPercentage(percentage)
        _uiState.update { it.copy(mealPercentage = clamped, mealPercentageText = clamped.toString()) }
    }

    fun stepMealPercentage(delta: Int) = updateMealPercentage(uiState.value.mealPercentage + delta)

    /** Typed percentage: keep the text as typed, apply the clamped value when it parses. */
    fun updateMealPercentageText(text: String) {
        val parsed = text.toIntOrNull()
        _uiState.update {
            it.copy(
                mealPercentageText = text,
                mealPercentage = parsed?.let(::clampMealPercentage) ?: it.mealPercentage
            )
        }
    }

    /** The scaled food ADD sends to the wizard, from the stored values and the percentage. */
    fun mealItemForAdd(): WizardMealItem? {
        val state = uiState.value
        val food = state.editorFood ?: return null
        val current = food.copy(
            name = state.editorName.trim().ifBlank { food.name },
            carbs = state.editorCarbs.toIntOrNull() ?: food.carbs,
            gi = state.editorGi
        )
        return mealItemOf(current, state.mealPercentage)
    }

    fun closeEditor() {
        _uiState.update { it.copy(showEditor = false) }
    }

    fun updateEditorName(v: String) = _uiState.update { it.copy(editorName = v) }
    fun updateEditorCategory(v: String) = _uiState.update { it.copy(editorCategory = v) }
    fun updateEditorSubCategory(v: String) = _uiState.update { it.copy(editorSubCategory = v) }
    fun updateEditorPortion(v: String) = _uiState.update { it.copy(editorPortion = v) }
    fun updateEditorUnit(v: String) = _uiState.update { it.copy(editorUnit = v) }
    fun updateEditorCarbs(v: String) = _uiState.update { it.copy(editorCarbs = v) }
    fun updateEditorFat(v: String) = _uiState.update { it.copy(editorFat = v) }
    fun updateEditorProtein(v: String) = _uiState.update { it.copy(editorProtein = v) }
    fun updateEditorEnergy(v: String) = _uiState.update { it.copy(editorEnergy = v) }
    fun updateEditorGi(v: Int?) = _uiState.update { it.copy(editorGi = v) }

    fun saveFood() {
        _uiState.update { it.copy(editorSaveAttempted = true) }
        val state = uiState.value
        val name = state.editorName.trim()
        if (name.isBlank()) return

        val food = FD(
            id = state.editorFood?.id ?: 0,
            version = state.editorFood?.version ?: 0,
            dateCreated = state.editorFood?.dateCreated ?: -1,
            isValid = true,
            referenceId = state.editorFood?.referenceId,
            ids = state.editorFood?.ids ?: IDs(),
            name = name,
            category = state.editorCategory.trim().ifBlank { null },
            subCategory = state.editorSubCategory.trim().ifBlank { null },
            portion = state.editorPortion.toDoubleOrNull() ?: 0.0,
            unit = state.editorUnit.trim().ifBlank { "g" },
            carbs = state.editorCarbs.toIntOrNull() ?: 0,
            fat = state.editorFat.toIntOrNull(),
            protein = state.editorProtein.toIntOrNull(),
            energy = state.editorEnergy.toIntOrNull(),
            // Preserve the GI category (#5868): writing FD without gi cleared it and the
            // cleared value synced back to Nightscout.
            gi = state.editorGi,
        )

        viewModelScope.launch {
            try {
                persistenceLayer.insertOrUpdateFood(food)
                _uiState.update {
                    if (it.editorMode == FoodSheetMode.ADD_TO_MEAL) {
                        // Saved from the preview: back to read-only, percentage kept (#5868).
                        it.withEditorFood(food, FoodSheetMode.ADD_TO_MEAL)
                            .copy(mealPercentage = it.mealPercentage, mealPercentageText = it.mealPercentageText)
                    } else {
                        it.copy(showEditor = false)
                    }
                }
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to save food", e)
            }
        }
    }

    /**
     * One-tap import of the bundled Swiss Food Composition Database (BLV V7.1, offline).
     * Runs on the IO dispatcher; each food goes through the normal insert path, so imported
     * foods behave (and sync to Nightscout) like manually added ones. Re-import skips foods
     * already present by name (see [blvImportPlan]) and never overwrites user edits.
     */
    fun importSwissDatabase() {
        if (uiState.value.blvImporting) return
        _uiState.update { it.copy(blvImporting = true, blvImportProgress = 0, blvImportResult = null) }
        viewModelScope.launch {
            try {
                val (imported, skipped) = withContext(aapsIoDispatcher) {
                    val language = blvLanguageFor(TextRefValueRegistry.locale ?: Locale.current.toLanguageTag())
                    val (toImport, skipped) = blvImportPlan(persistenceLayer.getFoods(), language)
                    toImport.forEachIndexed { index, food ->
                        persistenceLayer.insertOrUpdateFood(food)
                        if (index % 100 == 0) {
                            _uiState.update { it.copy(blvImportProgress = index) }
                        }
                    }
                    toImport.size to skipped
                }
                _uiState.update {
                    it.copy(blvImporting = false, blvImportProgress = 0, blvImportResult = imported to skipped)
                }
                loadData()
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to import Swiss food database", e)
                _uiState.update { it.copy(blvImporting = false, blvImportProgress = 0, blvImportResult = -1 to 0) }
            }
        }
    }

    fun clearBlvImportResult() {
        _uiState.update { it.copy(blvImportResult = null) }
    }

    fun setOffQuery(query: String) {
        _uiState.update { it.copy(offQuery = query) }
    }

    /**
     * A barcode from the camera scanner: put it in the query field (visible, editable,
     * re-searchable) and run the same lookup a typed barcode would. The product is only
     * shown with name/carbs and the normal Add button — scanning never adds by itself.
     */
    fun searchOffBarcode(code: String) {
        val normalized = normalizeScannedBarcode(code) ?: code.trim()
        if (normalized.isBlank()) return
        _uiState.update { it.copy(offQuery = normalized) }
        searchOpenFoodFacts()
    }

    /** Explicit-submit Open Food Facts search (never per keystroke; see client rate notes). */
    fun searchOpenFoodFacts() {
        val query = uiState.value.offQuery.trim()
        if (query.isBlank() || uiState.value.offSearching) return
        _uiState.update { it.copy(offSearching = true, offSearchError = null, offSearchHttpStatus = null) }
        viewModelScope.launch {
            val result = withContext(aapsIoDispatcher) { sharedOpenFoodFacts.search(query) }
            _uiState.update {
                when (result) {
                    is OpenFoodFactsClient.Result.Success -> it.copy(
                        offSearching = false,
                        offResults = result.products,
                        offSearched = true,
                        offSearchError = null,
                        offSearchHttpStatus = null
                    )
                    is OpenFoodFactsClient.Result.Error -> it.copy(
                        offSearching = false,
                        offResults = emptyList(),
                        offSearched = true,
                        offSearchError = result.kind,
                        offSearchHttpStatus = result.httpStatus
                    )
                }
            }
        }
    }

    /** Add an Open Food Facts product to the local list; duplicates by barcode/name are skipped. */
    fun addOffProduct(product: OffProduct) {
        val fd = product.toFd() ?: return
        if (product.alreadyStored(uiState.value.foods)) {
            _uiState.update { it.copy(offAddedCodes = it.offAddedCodes + product.code) }
            return
        }
        viewModelScope.launch {
            try {
                persistenceLayer.insertOrUpdateFood(fd)
                _uiState.update {
                    it.copy(
                        foods = it.foods + fd,
                        offAddedCodes = it.offAddedCodes + product.code
                    )
                }
                loadData()
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to add Open Food Facts product", e)
            }
        }
    }

    fun deleteFood(food: FD) {
        viewModelScope.launch {
            try {
                persistenceLayer.invalidateFood(food.id, Action.FOOD_REMOVED, Sources.Food)
                _uiState.update {
                    it.copy(
                        foods = it.foods.filter { f -> f.id != food.id },
                        undoFood = food
                    )
                }
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to delete food", e)
            }
        }
    }

    fun deleteAndCloseEditor() {
        val food = uiState.value.editorFood ?: return
        deleteFood(food)
        closeEditor()
    }

    fun undoDelete() {
        val food = uiState.value.undoFood ?: return
        viewModelScope.launch {
            try {
                persistenceLayer.insertOrUpdateFood(food.copy(isValid = true))
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to undo food delete", e)
            } finally {
                _uiState.update { it.copy(undoFood = null) }
            }
        }
    }

    fun clearUndo() {
        _uiState.update { it.copy(undoFood = null) }
    }

    companion object {

        /**
         * One client (and its last-query cache) for all food screens, created on first search
         * so constructing the ViewModel never starts an HTTP engine.
         */
        private val sharedOpenFoodFacts: OpenFoodFactsClient by lazy {
            OpenFoodFactsClient(
                HttpClient {
                    install(HttpTimeout) {
                        connectTimeoutMillis = 10_000
                        requestTimeoutMillis = 20_000
                    }
                }
            )
        }
    }
}

@Immutable
data class FoodManagementUiState(
    val foods: List<FD> = emptyList(),
    val isLoading: Boolean = true,
    // Filters
    val searchQuery: String = "",
    val filterCategory: String? = null,
    val filterSubCategory: String? = null,
    val allCategories: List<String> = emptyList(),
    val allSubCategories: List<String> = emptyList(),
    // Editor
    val showEditor: Boolean = false,
    val editorFood: FD? = null,
    val editorName: String = "",
    val editorCategory: String = "",
    val editorSubCategory: String = "",
    val editorPortion: String = "",
    val editorUnit: String = "g",
    val editorCarbs: String = "",
    val editorFat: String = "",
    val editorProtein: String = "",
    val editorEnergy: String = "",
    val editorGi: Int? = null,
    val editorSaveAttempted: Boolean = false,
    // Add-to-meal preview (#5868)
    val editorMode: FoodSheetMode = FoodSheetMode.EDIT,
    val editorEditing: Boolean = true,
    val mealPercentage: Int = 100,
    val mealPercentageText: String = "100",
    // Undo
    val undoFood: FD? = null,
    // Swiss BLV import
    val blvImporting: Boolean = false,
    val blvImportProgress: Int = 0,
    /** (imported, skipped duplicates); imported = -1 on failure. */
    val blvImportResult: Pair<Int, Int>? = null,
    // Open Food Facts search
    val offQuery: String = "",
    val offSearching: Boolean = false,
    val offSearched: Boolean = false,
    val offSearchError: OffSearchError? = null,
    val offSearchHttpStatus: Int? = null,
    val offResults: List<OffProduct> = emptyList(),
    val offAddedCodes: Set<String> = emptySet(),
)

/** Which sheet the food editor is: plain editing, or the read-only add-to-meal preview. */
enum class FoodSheetMode { EDIT, ADD_TO_MEAL }

/** True while the add-to-meal sheet shows its greyed-out percentage preview. */
val FoodManagementUiState.editorReadOnly: Boolean
    get() = editorMode == FoodSheetMode.ADD_TO_MEAL && !editorEditing

/** Fill the editor fields from [food] (or blank for a new food) and show the sheet. */
internal fun FoodManagementUiState.withEditorFood(food: FD?, mode: FoodSheetMode): FoodManagementUiState = copy(
    editorFood = food,
    editorName = food?.name ?: "",
    editorCategory = food?.category ?: "",
    editorSubCategory = food?.subCategory ?: "",
    editorPortion = food?.portion?.toString() ?: "",
    editorUnit = food?.unit ?: "g",
    editorCarbs = food?.carbs?.toString() ?: "",
    editorFat = food?.fat?.toString() ?: "",
    editorProtein = food?.protein?.toString() ?: "",
    editorEnergy = food?.energy?.toString() ?: "",
    editorGi = food?.gi,
    editorSaveAttempted = false,
    editorMode = mode,
    editorEditing = mode == FoodSheetMode.EDIT,
    mealPercentage = 100,
    mealPercentageText = "100",
    showEditor = true
)
