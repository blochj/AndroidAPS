package app.aaps.ui.compose.foodManagement

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.intl.Locale
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.aaps.core.data.model.FD
import app.aaps.core.data.ue.Sources
import app.aaps.core.interfaces.bolus.BatchAction
import app.aaps.core.interfaces.bolus.BatchExecutor
import app.aaps.core.interfaces.clientcontrol.ActionProgress
import app.aaps.core.interfaces.configuration.Config
import app.aaps.core.interfaces.db.FoodFavorites
import app.aaps.core.interfaces.db.PersistenceLayer
import app.aaps.core.interfaces.db.observeChanges
import app.aaps.core.interfaces.concurrent.aapsIoDispatcher
import app.aaps.core.interfaces.logging.AAPSLogger
import app.aaps.core.interfaces.logging.LTag
import app.aaps.core.interfaces.resources.TextRefValueRegistry
import app.aaps.ui.compose.wizardDialog.WizardMealItem
import app.aaps.ui.compose.wizardDialog.clampMealPercentage
import app.aaps.ui.compose.wizardDialog.mealItemOf
import app.aaps.core.interfaces.resources.TextResolver
import app.aaps.core.interfaces.rx.bus.RxBus
import app.aaps.core.interfaces.sync.NsClient
import app.aaps.core.keys.interfaces.ClientRole
import app.aaps.core.keys.interfaces.Preferences
import app.aaps.core.ui.CoreUiStrings
import app.aaps.core.ui.clientcontrol.RecordRemoval
import app.aaps.core.ui.clientcontrol.showActionFailure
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
import kotlinx.coroutines.flow.combine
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
    private val batchExecutor: BatchExecutor,
    private val nsClient: NsClient,
    private val rh: TextResolver,
    private val rxBus: RxBus,
    private val config: Config,
    private val preferences: Preferences,
) : ViewModel() {


    private val _uiState = MutableStateFlow(FoodManagementUiState())
    val uiState: StateFlow<FoodManagementUiState> = _uiState.asStateFlow()

    /**
     * Removing a food: the master describes it, the user confirms it, the master removes it. Food is shared, and the
     * master is its only writer, as for every other record (see `RecordRemovalDialog`).
     */
    val removal = RecordRemoval(batchExecutor, rh, rxBus, config, viewModelScope, Sources.Food)

    /** Derived: foods filtered by current search query and category/subcategory filters */
    val filteredFoods: StateFlow<List<FD>> = uiState
        .distinctUntilChanged { a, b ->
            a.foods === b.foods && a.searchQuery == b.searchQuery &&
                a.filterCategory == b.filterCategory && a.filterSubCategory == b.filterSubCategory &&
                a.filterFavorites == b.filterFavorites
        }
        .map { s ->
            val filtered = s.foods.filter { food ->
                (s.searchQuery.isBlank() || food.name.contains(s.searchQuery, ignoreCase = true))
                    && (!s.filterFavorites || food.favorite)
                    && (s.filterCategory == null || food.category == s.filterCategory)
                    && (s.filterSubCategory == null || food.subCategory == s.filterSubCategory)
            }
            // In "All" (no category filter) starred favourites come first, then by name.
            if (s.filterCategory == null && !s.filterFavorites) {
                filtered.sortedWith(compareByDescending<FD> { it.favorite }.thenBy { it.name.lowercase() })
            } else {
                filtered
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
        observeAccess()
    }

    /**
     * Food can be changed where the change reaches the master and from there every phone: on the master, or on a
     * client that is paired, whose master is reachable and whose role allows it. Otherwise the list stays readable.
     */
    private fun observeAccess() {
        combine(nsClient.masterOrPairedClientFlow, nsClient.masterReachable, nsClient.clientRole) { paired, reachable, role ->
            readOnlyReason(paired, reachable, role)
        }
            .onEach { reason -> _uiState.update { it.copy(editAllowed = reason == null, readOnlyReason = reason) } }
            .launchIn(viewModelScope)
    }

    private fun readOnlyReason(paired: Boolean, reachable: Boolean, role: ClientRole): String? = when {
        !config.AAPSCLIENT                  -> null
        !paired                             -> rh.gs(CoreUiStrings.clientcontrol_fail_not_paired)
        !reachable                          -> rh.gs(CoreUiStrings.clientcontrol_fail_not_reachable)
        !role.allows(ClientRole.Caregiver) -> rh.gs(CoreUiStrings.clientcontrol_fail_not_allowed_for_role)
        else                                -> null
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
                // Stars live in preferences, not the database (see FoodFavorites): overlay them here.
                val foods = FoodFavorites.overlay(preferences, persistenceLayer.getFoods())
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
        _uiState.update { it.copy(filterCategory = category, filterSubCategory = null, filterFavorites = false) }
    }

    /** The "Favourites" chip, first in the category row: only starred foods. */
    fun setFilterFavorites(favorites: Boolean) {
        _uiState.update {
            it.copy(filterFavorites = favorites, filterCategory = null, filterSubCategory = null)
        }
    }

    /**
     * Star/unstar a food. Goes through the master like every food change, so the flag
     * syncs via Nightscout to the other phones. All other values are sent unchanged.
     */
    fun toggleFavorite(food: FD) {
        if (!uiState.value.editAllowed) return
        // This phone's star set changes at once; the FoodSave below syncs it through the
        // master and Nightscout to the other phones.
        FoodFavorites.setStarred(preferences, food, !food.favorite)
        _uiState.update { state ->
            state.copy(foods = state.foods.map { if (it.id == food.id) it.copy(favorite = !food.favorite) else it })
        }
        val action = BatchAction.FoodSave(
            food = BatchAction.Remove.Ref(nsId = food.ids.nightscoutId, localId = food.id),
            name = food.name,
            category = food.category,
            subCategory = food.subCategory,
            portion = food.portion,
            unit = food.unit,
            carbs = food.carbs,
            fat = food.fat,
            protein = food.protein,
            energy = food.energy,
            gi = food.gi,
            favorite = !food.favorite
        )
        val label = rh.gs(CoreUiStrings.edit_food)
        viewModelScope.launch {
            try {
                when (val prepared = batchExecutor.prepare(listOf(action), Sources.Food, label)) {
                    is ActionProgress.Prepared -> when (val committed = batchExecutor.commit(prepared.id, Sources.Food, label)) {
                        ActionProgress.Applied     -> loadData()
                        is ActionProgress.Rejected -> showActionFailure(committed, label, rh, rxBus, config)
                        else                       -> Unit // Unconfirmed: the round-trip modal tells the user
                    }
                    is ActionProgress.Rejected -> showActionFailure(prepared, label, rh, rxBus, config)
                    else                       -> Unit
                }
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to toggle food favourite", e)
            }
        }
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

    /**
     * Send the editor's food to the master, which stores it and shares it through Nightscout. On the master this runs
     * on the phone, on a client it is a round trip. The editor closes when the master stored the food: on a client the
     * food then comes back through Nightscout. Saving the editor is the confirmation, so no dialog asks again.
     */
    fun saveFood() {
        _uiState.update { it.copy(editorSaveAttempted = true) }
        val state = uiState.value
        val name = state.editorName.trim()
        if (name.isBlank() || !state.editAllowed || state.isSaving) return

        val edited = state.editorFood
        val action = BatchAction.FoodSave(
            food = edited?.let { BatchAction.Remove.Ref(nsId = it.ids.nightscoutId, localId = it.id) },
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
            // Preserve the starred favourite, like gi: the editor has no star field.
            favorite = edited?.favorite ?: false,
        )
        val label = rh.gs(if (edited != null) CoreUiStrings.edit_food else CoreUiStrings.add_food)
        _uiState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            try {
                when (val prepared = batchExecutor.prepare(listOf(action), Sources.Food, label)) {
                    is ActionProgress.Prepared -> when (val committed = batchExecutor.commit(prepared.id, Sources.Food, label)) {
                        ActionProgress.Applied     -> {
                            // A renamed/recategorised starred food keeps its star under the new name key.
                            if (edited != null && edited.favorite) {
                                FoodFavorites.setStarred(preferences, edited, false)
                                FoodFavorites.setStarred(preferences, edited.ids.nightscoutId, name, action.category, true)
                            }
                            _uiState.update {
                            if (it.editorMode == FoodSheetMode.ADD_TO_MEAL) {
                                // Saved from the preview: back to read-only, percentage kept (#5868).
                                val saved = (edited ?: FD(name = name, portion = action.portion, carbs = action.carbs)).copy(
                                    name = name, category = action.category, subCategory = action.subCategory,
                                    portion = action.portion, unit = action.unit, carbs = action.carbs,
                                    fat = action.fat, protein = action.protein, energy = action.energy, gi = action.gi, favorite = action.favorite
                                )
                                it.withEditorFood(saved, FoodSheetMode.ADD_TO_MEAL)
                                    .copy(mealPercentage = it.mealPercentage, mealPercentageText = it.mealPercentageText)
                            } else {
                                it.copy(showEditor = false)
                            }
                            }
                        }
                        is ActionProgress.Rejected -> showActionFailure(committed, label, rh, rxBus, config)
                        else                       -> Unit // Unconfirmed: the round-trip modal tells the user
                    }

                    is ActionProgress.Rejected -> showActionFailure(prepared, label, rh, rxBus, config)
                    else                       -> Unit
                }
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to save food", e)
            } finally {
                _uiState.update { it.copy(isSaving = false) }
            }
        }
    }

    /**
     * One-tap import of the bundled Swiss Food Composition Database (BLV V7.1, offline).
     * Foods go through the master in batches (the master is the only Nightscout writer), so
     * imported foods sync like manually added ones. Re-import skips foods
     * already present by name (see [blvImportPlan]) and never overwrites user edits.
     */
    fun importSwissDatabase() {
        if (uiState.value.blvImporting || !uiState.value.editAllowed) return
        _uiState.update { it.copy(blvImporting = true, blvImportProgress = 0, blvImportResult = null) }
        viewModelScope.launch {
            try {
                val language = blvLanguageFor(TextRefValueRegistry.locale ?: Locale.current.toLanguageTag())
                val (toImport, skipped) = withContext(aapsIoDispatcher) {
                    blvImportPlan(persistenceLayer.getFoods(), language)
                }
                var imported = 0
                // Chunked: one batch per 100 foods keeps the client round-trip and the
                // master's confirmation lines bounded for the 1,246-food import.
                for (chunk in toImport.chunked(100)) {
                    if (!saveFoodsViaMaster(chunk, rh.gs(CoreUiStrings.add_food))) break
                    imported += chunk.size
                    _uiState.update { it.copy(blvImportProgress = imported) }
                }
                if (imported < toImport.size) error("BLV import stopped after $imported of ${toImport.size} foods")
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

    /**
     * Explicit-submit online search (never per keystroke; see client rate notes).
     * Open Food Facts first; when it finds nothing or fails, Migros is searched as
     * fallback (unofficial guest endpoints, see [MigrosClient]) and its results are
     * shown labelled. A Migros failure never hides an Open Food Facts result.
     */
    fun searchOpenFoodFacts() {
        val query = uiState.value.offQuery.trim()
        if (query.isBlank() || uiState.value.offSearching) return
        _uiState.update {
            it.copy(
                offSearching = true, offSearchError = null, offSearchHttpStatus = null,
                migrosResults = emptyList(), migrosFailed = false
            )
        }
        viewModelScope.launch {
            val result = withContext(aapsIoDispatcher) { sharedOpenFoodFacts.search(query) }
            val offProducts = (result as? OpenFoodFactsClient.Result.Success)?.products.orEmpty()
            val migros = if (offProducts.isEmpty()) {
                val language = (TextRefValueRegistry.locale ?: Locale.current.toLanguageTag())
                    .lowercase().take(2).takeIf { it in setOf("de", "fr", "it") } ?: "en"
                withContext(aapsIoDispatcher) { sharedMigros.search(query, language) }
            } else {
                null
            }
            _uiState.update {
                it.copy(
                    offSearching = false,
                    offResults = offProducts,
                    offSearched = true,
                    // Migros found something: its results are the answer, no error shown.
                    offSearchError = (result as? OpenFoodFactsClient.Result.Error)?.kind
                        ?.takeIf { (migros as? MigrosClient.Result.Success)?.products.isNullOrEmpty() },
                    offSearchHttpStatus = (result as? OpenFoodFactsClient.Result.Error)?.httpStatus,
                    migrosResults = (migros as? MigrosClient.Result.Success)?.products.orEmpty(),
                    migrosFailed = migros is MigrosClient.Result.Error,
                )
            }
        }
    }

    /** Add an Open Food Facts product through the master; duplicates by barcode/name are skipped. */
    fun addOffProduct(product: OffProduct) {
        if (!uiState.value.editAllowed) return
        val fd = product.toFd() ?: return
        if (product.alreadyStored(uiState.value.foods)) {
            _uiState.update { it.copy(offAddedCodes = it.offAddedCodes + product.code) }
            return
        }
        viewModelScope.launch {
            try {
                if (saveFoodsViaMaster(listOf(fd), rh.gs(CoreUiStrings.add_food))) {
                    _uiState.update { it.copy(offAddedCodes = it.offAddedCodes + product.code) }
                    loadData()
                }
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to add Open Food Facts product", e)
            }
        }
    }


    /** Add a Migros product through the master; duplicates by marker/name are skipped. */
    fun addMigrosProduct(product: MigrosProduct) {
        if (!uiState.value.editAllowed) return
        val fd = product.toFd() ?: return
        if (product.alreadyStored(uiState.value.foods)) {
            _uiState.update { it.copy(migrosAddedMarkers = it.migrosAddedMarkers + product.marker) }
            return
        }
        viewModelScope.launch {
            try {
                if (saveFoodsViaMaster(listOf(fd), rh.gs(CoreUiStrings.add_food))) {
                    _uiState.update { it.copy(migrosAddedMarkers = it.migrosAddedMarkers + product.marker) }
                    loadData()
                }
            } catch (e: Exception) {
                aapsLogger.error(LTag.UI, "Failed to add Migros product", e)
            }
        }
    }

    /**
     * Store new foods through the master (sole Nightscout writer), as one batch. On the master
     * this is local; on a paired Caregiver client it is a round trip and the foods come back
     * through Nightscout. Returns true only when the master applied the batch.
     */
    private suspend fun saveFoodsViaMaster(foods: List<FD>, label: String): Boolean {
        if (foods.isEmpty()) return true
        val actions = foods.map { food ->
            BatchAction.FoodSave(
                food = null,
                name = food.name,
                category = food.category,
                subCategory = food.subCategory,
                portion = food.portion,
                unit = food.unit,
                carbs = food.carbs,
                fat = food.fat,
                protein = food.protein,
                energy = food.energy,
                gi = food.gi,
                favorite = food.favorite
            )
        }
        return when (val prepared = batchExecutor.prepare(actions, Sources.Food, label)) {
            is ActionProgress.Prepared -> when (val committed = batchExecutor.commit(prepared.id, Sources.Food, label)) {
                ActionProgress.Applied     -> true
                is ActionProgress.Rejected -> {
                    showActionFailure(committed, label, rh, rxBus, config); false
                }
                else                       -> false // Unconfirmed: the round-trip modal tells the user
            }
            is ActionProgress.Rejected -> {
                showActionFailure(prepared, label, rh, rxBus, config); false
            }
            else                       -> false
        }
    }

    /** Ask the master to remove the food in the editor. It describes the removal, and the user confirms it. */
    fun deleteAndCloseEditor() {
        val state = uiState.value
        val food = state.editorFood ?: return
        if (!state.editAllowed) return
        BatchAction.Remove.of(BatchAction.Remove.Kind.FOOD, listOf(food))?.let { removal.request(listOf(it)) }
        closeEditor()
    }

    companion object {

        /**
         * One client (and its last-query cache) for all food screens, created on first search
         * so constructing the ViewModel never starts an HTTP engine.
         */
        private val sharedHttp: HttpClient by lazy {
            HttpClient {
                install(HttpTimeout) {
                    connectTimeoutMillis = 10_000
                    requestTimeoutMillis = 20_000
                }
            }
        }

        private val sharedOpenFoodFacts: OpenFoodFactsClient by lazy { OpenFoodFactsClient(sharedHttp) }

        /** Migros fallback client; guest token cached in memory across sheet openings. */
        private val sharedMigros: MigrosClient by lazy { MigrosClient(sharedHttp) }
    }
}

@Immutable
data class FoodManagementUiState(
    val foods: List<FD> = emptyList(),
    val isLoading: Boolean = true,
    // Filters
    val searchQuery: String = "",
    val filterCategory: String? = null,
    val filterFavorites: Boolean = false,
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
    // Migros fallback (only searched when Open Food Facts finds nothing or fails)
    val migrosResults: List<MigrosProduct> = emptyList(),
    val migrosFailed: Boolean = false,
    val migrosAddedMarkers: Set<String> = emptySet(),
    val isSaving: Boolean = false,
    // Whether food can be changed here, and why not (null when it can). Closed until the state is known.
    val editAllowed: Boolean = false,
    val readOnlyReason: String? = null,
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
