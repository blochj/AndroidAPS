package app.aaps.ui.compose.foodManagement

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.aaps.core.data.model.FD
import app.aaps.core.interfaces.InterfacesStrings
import app.aaps.core.ui.CoreUiStrings
import app.aaps.core.ui.compose.AapsSearchField
import app.aaps.core.ui.compose.AapsSpacing
import app.aaps.core.ui.compose.AapsTopAppBar
import app.aaps.core.ui.compose.LocalSnackbarHostState
import app.aaps.core.ui.compose.consumeOverscroll
import app.aaps.core.ui.compose.dialogs.RecordRemovalDialog
import app.aaps.core.ui.compose.qrScannerAvailable
import app.aaps.core.ui.compose.icons.IcCalculator
import app.aaps.core.ui.compose.stringResource
import app.aaps.ui.UiStrings
import app.aaps.ui.compose.wizardDialog.WizardMealItem

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FoodManagementScreen(
    viewModel: FoodManagementViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToWizard: (WizardMealItem) -> Unit = {},
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val filteredFoods by viewModel.filteredFoods.collectAsStateWithLifecycle()
    val filteredSubCategories by viewModel.filteredSubCategories.collectAsStateWithLifecycle()
    val snackbarHostState = LocalSnackbarHostState.current
    var showBlvDialog by remember { mutableStateOf(false) }
    var showOffSheet by remember { mutableStateOf(false) }

    // The master describes a removal and the user confirms it, as on the other record lists
    RecordRemovalDialog(removal = viewModel.removal, onApplied = {})

    // BLV import result
    val blvResult = state.blvImportResult
    val blvResultText = when {
        blvResult == null -> null
        blvResult.first < 0 -> stringResource(UiStrings.food_import_failed)
        else -> stringResource(UiStrings.food_import_result, blvResult.first, blvResult.second)
    }
    LaunchedEffect(blvResultText) {
        if (blvResultText != null) {
            snackbarHostState.showSnackbar(blvResultText, duration = SnackbarDuration.Long)
            viewModel.clearBlvImportResult()
        }
    }

    Scaffold(
        topBar = {
            AapsTopAppBar(
                title = {
                    AapsSearchField(
                        query = state.searchQuery,
                        onQueryChange = { viewModel.setSearchQuery(it) },
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(CoreUiStrings.back))
                    }
                }
            )
        },
        floatingActionButton = {
            if (state.editAllowed) {
                FloatingActionButton(onClick = { viewModel.openEditor() }) {
                    Icon(Icons.Filled.Add, contentDescription = stringResource(CoreUiStrings.add))
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Why the food cannot be changed here. The list stays readable and usable for the calculator.
            state.readOnlyReason?.let { reason ->
                Text(
                    text = reason,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AapsSpacing.extraLarge, vertical = AapsSpacing.medium)
                )
            }
            // Food databases: bundled Swiss BLV import + Open Food Facts online search
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AapsSpacing.extraLarge, vertical = AapsSpacing.small),
                horizontalArrangement = Arrangement.spacedBy(AapsSpacing.medium)
            ) {
                OutlinedButton(
                    onClick = { showBlvDialog = true },
                    enabled = state.editAllowed && !state.blvImporting,
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = AapsSpacing.large, vertical = AapsSpacing.small)
                ) {
                    Text(
                        text = if (state.blvImporting) {
                            stringResource(UiStrings.food_import_running, state.blvImportProgress)
                        } else {
                            stringResource(UiStrings.food_import_blv)
                        },
                        maxLines = 1
                    )
                }
                OutlinedButton(
                    onClick = { showOffSheet = true },
                    enabled = state.editAllowed,
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = AapsSpacing.large, vertical = AapsSpacing.small)
                ) {
                    Text(stringResource(UiStrings.food_search_off_short), maxLines = 1)
                }
            }

            // Filter chips: one horizontally scrollable row each, fixed height, so the
            // 19 long BLV category names can never push the food list off screen (v2 bug).
            if (state.foods.isNotEmpty()) {
                val categoryListState = rememberLazyListState()
                LaunchedEffect(state.filterCategory, state.allCategories) {
                    val index = state.allCategories.indexOf(state.filterCategory)
                    if (index >= 0) categoryListState.animateScrollToItem(index)
                }
                LazyRow(
                    state = categoryListState,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = AapsSpacing.extraLarge),
                    horizontalArrangement = Arrangement.spacedBy(AapsSpacing.medium)
                ) {
                    // Favourites first, before the categories.
                    item(key = "__favorites__") {
                        FilterChip(
                            selected = state.filterFavorites,
                            onClick = { viewModel.setFilterFavorites(!state.filterFavorites) },
                            label = { Text("★ " + stringResource(UiStrings.food_favourites), maxLines = 1) }
                        )
                    }
                    items(state.allCategories, key = { it }) { cat ->
                        FilterChip(
                            selected = state.filterCategory == cat,
                            onClick = {
                                viewModel.setFilterCategory(if (state.filterCategory == cat) null else cat)
                            },
                            label = { Text(cat, maxLines = 1) }
                        )
                    }
                }
                if (filteredSubCategories.isNotEmpty() && state.filterCategory != null) {
                    val subCategoryListState = rememberLazyListState()
                    LaunchedEffect(state.filterSubCategory, filteredSubCategories) {
                        val index = filteredSubCategories.indexOf(state.filterSubCategory)
                        if (index >= 0) subCategoryListState.animateScrollToItem(index)
                    }
                    LazyRow(
                        state = subCategoryListState,
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = AapsSpacing.extraLarge),
                        horizontalArrangement = Arrangement.spacedBy(AapsSpacing.medium)
                    ) {
                        items(filteredSubCategories, key = { it }) { sub ->
                            FilterChip(
                                selected = state.filterSubCategory == sub,
                                onClick = {
                                    viewModel.setFilterSubCategory(if (state.filterSubCategory == sub) null else sub)
                                },
                                label = { Text(sub, maxLines = 1) }
                            )
                        }
                    }
                }
            }

            // Food list
            if (state.isLoading) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (filteredFoods.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        text = stringResource(CoreUiStrings.no_data),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = PaddingValues(bottom = AapsSpacing.fabClearance),
                    verticalArrangement = Arrangement.spacedBy(AapsSpacing.small)
                ) {
                    items(filteredFoods, key = { it.id }) { food ->
                        FoodItem(
                            food = food,
                            onEdit = if (state.editAllowed) {
                                { viewModel.openEditor(food) }
                            } else null,
                            onCalculate = { viewModel.openAddToMeal(food) },
                            onToggleFavorite = if (state.editAllowed) {
                                { viewModel.toggleFavorite(food) }
                            } else null
                        )
                    }
                }
            }
        }

        if (showBlvDialog) {
            AlertDialog(
                onDismissRequest = { showBlvDialog = false },
                title = { Text(stringResource(UiStrings.food_import_blv_title)) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(AapsSpacing.medium)) {
                        Text(stringResource(UiStrings.food_import_blv_text, blvFoods.size))
                        Text(
                            text = stringResource(UiStrings.food_import_blv_source),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        showBlvDialog = false
                        viewModel.importSwissDatabase()
                    }) { Text(stringResource(CoreUiStrings.import_btn)) }
                },
                dismissButton = {
                    TextButton(onClick = { showBlvDialog = false }) {
                        Text(stringResource(CoreUiStrings.cancel))
                    }
                }
            )
        }

        if (showOffSheet) {
            val offSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { showOffSheet = false },
                sheetState = offSheetState,
            ) {
                OpenFoodFactsContent(
                    state = state,
                    onQueryChange = viewModel::setOffQuery,
                    onSearch = viewModel::searchOpenFoodFacts,
                    onBarcodeScanned = viewModel::searchOffBarcode,
                    onAdd = viewModel::addOffProduct,
                    onAddMigros = viewModel::addMigrosProduct
                )
            }
        }

        // Editor bottom sheet
        if (state.showEditor) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            val focusManager = LocalFocusManager.current
            ModalBottomSheet(
                onDismissRequest = { focusManager.clearFocus(); viewModel.closeEditor() },
                sheetState = sheetState,
            ) {
                FoodEditorContent(
                    state = state,
                    onNameChange = viewModel::updateEditorName,
                    onCategoryChange = viewModel::updateEditorCategory,
                    onSubCategoryChange = viewModel::updateEditorSubCategory,
                    onPortionChange = viewModel::updateEditorPortion,
                    onUnitChange = viewModel::updateEditorUnit,
                    onCarbsChange = viewModel::updateEditorCarbs,
                    onFatChange = viewModel::updateEditorFat,
                    onProteinChange = viewModel::updateEditorProtein,
                    onEnergyChange = viewModel::updateEditorEnergy,
                    onGiChange = viewModel::updateEditorGi,
                    onMealPercentageStep = viewModel::stepMealPercentage,
                    onMealPercentageTextChange = viewModel::updateMealPercentageText,
                    onEditFromPreview = viewModel::startEditingFromPreview,
                    onAddToMeal = {
                        focusManager.clearFocus()
                        viewModel.mealItemForAdd()?.let { item ->
                            viewModel.closeEditor()
                            onNavigateToWizard(item)
                        }
                    },
                    onSave = { focusManager.clearFocus(); viewModel.saveFood() },
                    onCancel = { focusManager.clearFocus(); viewModel.cancelEditor() },
                    onDelete = if (state.editAllowed && state.editorFood != null && state.editorMode == FoodSheetMode.EDIT) {
                        { focusManager.clearFocus(); viewModel.deleteAndCloseEditor() }
                    } else null,
                    isEditing = state.editorFood != null
                )
            }
        }
    }
}

/** [onEdit] is null where food cannot be changed: the card then only shows the food, in the same colors. */
@Composable
private fun OpenFoodFactsContent(
    state: FoodManagementUiState,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    onBarcodeScanned: (String) -> Unit,
    onAdd: (OffProduct) -> Unit,
    onAddMigros: (MigrosProduct) -> Unit,
) {
    var showScanner by remember { mutableStateOf(false) }
    if (showScanner) {
        // Scanner replaces the sheet content; the query/results stay in the ViewModel,
        // so cancel/back returns to exactly what was there before.
        FoodBarcodeScanner(
            onScanned = { code ->
                showScanner = false
                onBarcodeScanned(code)
            },
            onCancel = { showScanner = false },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 420.dp)
                .navigationBarsPadding()
                .padding(horizontal = AapsSpacing.xxLarge)
                .padding(bottom = AapsSpacing.xxLarge)
        )
        return
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = AapsSpacing.xxLarge)
            .padding(bottom = AapsSpacing.xxLarge),
        verticalArrangement = Arrangement.spacedBy(AapsSpacing.large)
    ) {
        Text(
            text = stringResource(UiStrings.food_search_off),
            style = MaterialTheme.typography.titleLarge
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AapsSpacing.medium),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = state.offQuery,
                onValueChange = onQueryChange,
                label = { Text(stringResource(UiStrings.food_search_off_hint)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSearch() })
            )
            Button(onClick = onSearch, enabled = !state.offSearching && state.offQuery.isNotBlank()) {
                Icon(Icons.Filled.Search, contentDescription = stringResource(CoreUiStrings.search))
            }
            if (qrScannerAvailable) {
                OutlinedButton(onClick = { showScanner = true }, enabled = !state.offSearching) {
                    Icon(
                        Icons.Filled.QrCodeScanner,
                        contentDescription = stringResource(UiStrings.food_off_scan)
                    )
                    Spacer(Modifier.width(AapsSpacing.small))
                    Text(stringResource(UiStrings.food_off_scan), maxLines = 1)
                }
            }
        }
        Text(
            text = stringResource(UiStrings.food_search_off_source),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        when {
            state.offSearching -> Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            state.offSearchError != null && state.migrosResults.isEmpty() -> Column(
                verticalArrangement = Arrangement.spacedBy(AapsSpacing.small)
            ) {
                Text(
                    text = when (state.offSearchError) {
                        OffSearchError.NETWORK -> stringResource(UiStrings.food_search_off_failed_network)
                        OffSearchError.HTTP -> stringResource(
                            UiStrings.food_search_off_failed_http, state.offSearchHttpStatus ?: 0
                        )
                        OffSearchError.BAD_RESPONSE -> stringResource(UiStrings.food_search_off_failed_bad)
                    },
                    color = MaterialTheme.colorScheme.error
                )
                if (state.migrosFailed) {
                    Text(
                        text = stringResource(UiStrings.food_migros_failed),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            state.offSearched && state.offResults.isEmpty() && state.migrosResults.isEmpty() -> Column(
                verticalArrangement = Arrangement.spacedBy(AapsSpacing.small)
            ) {
                Text(text = stringResource(UiStrings.food_search_off_empty))
                if (state.migrosFailed) {
                    Text(
                        text = stringResource(UiStrings.food_migros_failed),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            else -> LazyColumn(
                modifier = Modifier.fillMaxWidth().heightIn(max = 420.dp),
                verticalArrangement = Arrangement.spacedBy(AapsSpacing.small)
            ) {
                items(state.offResults, key = { "off:" + it.code + it.name }) { product ->
                    OnlineProductRow(
                        displayName = product.displayName,
                        carbs100 = product.carbs100,
                        unit = product.unit,
                        added = product.code in state.offAddedCodes || product.alreadyStored(state.foods),
                        onAdd = { onAdd(product) }
                    )
                }
                if (state.migrosResults.isNotEmpty()) {
                    item(key = "migros-header") {
                        Text(
                            text = stringResource(UiStrings.food_migros_results),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    items(state.migrosResults, key = { "migros:" + it.marker + it.name }) { product ->
                        OnlineProductRow(
                            displayName = product.displayName,
                            carbs100 = product.carbs100,
                            unit = product.unit,
                            added = product.marker in state.migrosAddedMarkers ||
                                product.alreadyStored(state.foods),
                            onAdd = { onAddMigros(product) }
                        )
                    }
                }
            }
        }
    }
}

/** One online search result (Open Food Facts or Migros): name, carbs per 100, Add/Added. */
@Composable
private fun OnlineProductRow(
    displayName: String,
    carbs100: Double?,
    unit: String,
    added: Boolean,
    onAdd: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AapsSpacing.medium)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(displayName, style = MaterialTheme.typography.titleSmall)
            Text(
                text = carbs100?.let {
                    stringResource(UiStrings.food_off_per_100, formatScaled(it), unit)
                } ?: stringResource(UiStrings.food_off_no_carbs),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        TextButton(onClick = onAdd, enabled = !added && carbs100 != null) {
            Text(stringResource(if (added) UiStrings.food_off_added else UiStrings.food_off_add))
        }
    }
}

@Composable
private fun FoodItem(
    food: FD,
    onEdit: (() -> Unit)?,
    onCalculate: () -> Unit,
    onToggleFavorite: (() -> Unit)? = null,
) {
    ElevatedCard(
        onClick = onEdit ?: {},
        enabled = onEdit != null,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AapsSpacing.extraLarge)
            .animateContentSize(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceContainer,
            disabledContentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = AapsSpacing.extraLarge, top = AapsSpacing.large, bottom = AapsSpacing.large, end = AapsSpacing.small),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = food.name,
                    style = MaterialTheme.typography.titleSmall
                )
                val details = buildString {
                    if (food.portion > 0) append(stringResource(CoreUiStrings.value_with_unit, food.portion.toString(), food.unit))
                    if (food.category != null) {
                        if (isNotEmpty()) append(" · ")
                        append(food.category)
                        if (food.subCategory != null) append(" / ${food.subCategory}")
                    }
                    giLabel(food.gi)?.let {
                        if (isNotEmpty()) append(" · ")
                        append(it)
                    }
                }
                if (details.isNotEmpty()) {
                    Text(
                        text = details,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = stringResource(InterfacesStrings.format_carbs, food.carbs),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                val extras = buildList {
                    // F and P were never translated; only the separator and the unit are.
                    val grams = stringResource(CoreUiStrings.units_grams)
                    food.fat?.let { if (it > 0) add(stringResource(InterfacesStrings.confirmation_line, "F", stringResource(CoreUiStrings.value_with_unit, it.toString(), grams))) }
                    food.protein?.let { if (it > 0) add(stringResource(InterfacesStrings.confirmation_line, "P", stringResource(CoreUiStrings.value_with_unit, it.toString(), grams))) }
                    food.energy?.let { if (it > 0) add(stringResource(CoreUiStrings.value_with_unit, it.toString(), "kJ")) }
                }
                if (extras.isNotEmpty()) {
                    Text(
                        text = extras.joinToString(" "),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            // Name the food, because every row has this same button. Without it a screen reader
            // says "Bolus wizard" once per row with nothing to tell them apart, and picking the
            // wrong one opens the calculator already filled with the wrong carbs.
            //
            // The food name goes on the IconButton and the verb stays on the Icon: a
            // contentDescription on a merging node is inserted BEFORE its children rather than
            // replacing them, so this reads "Chicken salad, Bolus wizard".
            val favoriteDescription = stringResource(
                if (food.favorite) UiStrings.food_favourite_remove else UiStrings.food_favourite_add
            )
            IconButton(
                onClick = { onToggleFavorite?.invoke() },
                enabled = onToggleFavorite != null,
                modifier = Modifier.semantics { contentDescription = "${food.name}, $favoriteDescription" }
            ) {
                Text(
                    text = if (food.favorite) "★" else "☆",
                    style = MaterialTheme.typography.titleLarge,
                    color = if (food.favorite) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(
                onClick = onCalculate,
                modifier = Modifier.semantics { contentDescription = food.name }
            ) {
                Icon(
                    imageVector = IcCalculator,
                    contentDescription = stringResource(CoreUiStrings.boluswizard),
                    modifier = Modifier.size(AapsSpacing.chipIconSize),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun FoodEditorContent(
    state: FoodManagementUiState,
    onNameChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onSubCategoryChange: (String) -> Unit,
    onPortionChange: (String) -> Unit,
    onUnitChange: (String) -> Unit,
    onCarbsChange: (String) -> Unit,
    onFatChange: (String) -> Unit,
    onProteinChange: (String) -> Unit,
    onEnergyChange: (String) -> Unit,
    onSave: () -> Unit,
    onGiChange: (Int?) -> Unit = {},
    onMealPercentageStep: (Int) -> Unit = {},
    onMealPercentageTextChange: (String) -> Unit = {},
    onEditFromPreview: () -> Unit = {},
    onAddToMeal: () -> Unit = {},
    onCancel: () -> Unit,
    onDelete: (() -> Unit)?,
    isEditing: Boolean,
) {
    val readOnly = state.editorReadOnly
    val addToMeal = state.editorMode == FoodSheetMode.ADD_TO_MEAL
    // In the preview the fields show the scaled values, greyed out; the stored values behind
    // them are untouched, and Edit shows those again (#5868).
    fun scaled(text: String): String {
        if (!readOnly) return text
        val value = text.toDoubleOrNull() ?: return text
        return formatScaled(value * state.mealPercentage / 100.0)
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .imePadding()
            .consumeOverscroll()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = AapsSpacing.xxLarge)
            .padding(bottom = AapsSpacing.xxLarge),
        verticalArrangement = Arrangement.spacedBy(AapsSpacing.large)
    ) {
        Text(
            text = stringResource(
                when {
                    readOnly  -> UiStrings.add_to_meal
                    isEditing -> CoreUiStrings.edit_food
                    else      -> CoreUiStrings.add_food
                }
            ),
            style = MaterialTheme.typography.titleLarge
        )

        if (addToMeal) {
            // Percentage preview: -/+ steppers of 5, or a typed value, 1-500% (#5868).
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AapsSpacing.medium)
            ) {
                IconButton(onClick = { onMealPercentageStep(-5) }, enabled = readOnly) {
                    Icon(Icons.Filled.Remove, contentDescription = stringResource(UiStrings.food_percentage_decrease))
                }
                OutlinedTextField(
                    value = state.mealPercentageText,
                    onValueChange = onMealPercentageTextChange,
                    label = { Text(stringResource(UiStrings.food_percentage)) },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    enabled = readOnly,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    suffix = { Text("%") }
                )
                IconButton(onClick = { onMealPercentageStep(5) }, enabled = readOnly) {
                    Icon(Icons.Filled.Add, contentDescription = stringResource(UiStrings.food_percentage_increase))
                }
            }
        }

        OutlinedTextField(
            value = state.editorName,
            onValueChange = onNameChange,
            label = { Text(stringResource(CoreUiStrings.name)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = !readOnly,
            isError = state.editorSaveAttempted && state.editorName.isBlank()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(AapsSpacing.large)) {
            OutlinedTextField(
                value = state.editorCategory,
                onValueChange = onCategoryChange,
                label = { Text(stringResource(CoreUiStrings.category)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                enabled = !readOnly
            )
            OutlinedTextField(
                value = state.editorSubCategory,
                onValueChange = onSubCategoryChange,
                label = { Text(stringResource(CoreUiStrings.subcategory)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                enabled = !readOnly
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(AapsSpacing.large)) {
            OutlinedTextField(
                value = scaled(state.editorPortion),
                onValueChange = onPortionChange,
                label = { Text(stringResource(CoreUiStrings.portion)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                enabled = !readOnly,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            OutlinedTextField(
                value = state.editorUnit,
                onValueChange = onUnitChange,
                label = { Text(stringResource(CoreUiStrings.unit_label)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                enabled = !readOnly
            )
        }

        OutlinedTextField(
            value = scaled(state.editorCarbs),
            onValueChange = onCarbsChange,
            label = { Text(stringResource(CoreUiStrings.label_carbs_g)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = !readOnly,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Row(horizontalArrangement = Arrangement.spacedBy(AapsSpacing.large)) {
            OutlinedTextField(
                value = scaled(state.editorFat),
                onValueChange = onFatChange,
                label = { Text(stringResource(CoreUiStrings.label_fat_g)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                enabled = !readOnly,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(
                value = scaled(state.editorProtein),
                onValueChange = onProteinChange,
                label = { Text(stringResource(CoreUiStrings.label_protein_g)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                enabled = !readOnly,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(
                value = scaled(state.editorEnergy),
                onValueChange = onEnergyChange,
                label = { Text(stringResource(CoreUiStrings.label_energy_kj)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                enabled = !readOnly,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }

        // GI category (#5868): read-only in the preview, editable when editing.
        Column(verticalArrangement = Arrangement.spacedBy(AapsSpacing.small)) {
            Text(
                text = stringResource(UiStrings.gi_category),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(AapsSpacing.medium)) {
                listOf(
                    null to UiStrings.gi_none,
                    1 to UiStrings.gi_low,
                    2 to UiStrings.gi_medium,
                    3 to UiStrings.gi_high
                ).forEach { (value, label) ->
                    FilterChip(
                        selected = state.editorGi == value,
                        onClick = { onGiChange(value) },
                        enabled = !readOnly,
                        label = { Text(stringResource(label)) }
                    )
                }
            }
        }

        Spacer(Modifier.height(AapsSpacing.medium))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onDelete != null) {
                TextButton(onClick = onDelete) {
                    Text(
                        stringResource(CoreUiStrings.delete),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            } else {
                Spacer(Modifier.width(AapsSpacing.extraSmall))
            }
            Row {
                TextButton(onClick = onCancel) {
                    Text(stringResource(CoreUiStrings.cancel))
                }
                Spacer(Modifier.width(AapsSpacing.medium))
                if (readOnly) {
                    if (state.editAllowed) {
                        TextButton(onClick = onEditFromPreview) {
                            Text(stringResource(UiStrings.edit))
                        }
                        Spacer(Modifier.width(AapsSpacing.medium))
                    }
                    TextButton(onClick = onAddToMeal) {
                        Text(stringResource(UiStrings.add_to_meal_action))
                    }
                } else {
                    TextButton(
                        onClick = onSave,
                        enabled = !state.isSaving && (!state.editorSaveAttempted || state.editorName.isNotBlank())
                    ) {
                        Text(stringResource(CoreUiStrings.save))
                    }
                }
            }
        }
    }
}

/** "GI low/medium/high" for a category, "GI <value>" for a stored value that is no category. */
@Composable
private fun giLabel(gi: Int?): String? = when (gi) {
    null    -> null
    1       -> stringResource(UiStrings.gi_low_label)
    2       -> stringResource(UiStrings.gi_medium_label)
    3       -> stringResource(UiStrings.gi_high_label)
    else    -> stringResource(UiStrings.gi_value_label, gi)
}

/** Scaled preview amount with one decimal, e.g. 19.0; whole amounts keep the decimal too. */
private fun formatScaled(value: Double): String {
    val rounded = kotlin.math.floor(value * 10 + 0.5) / 10
    val whole = rounded.toLong()
    val tenth = kotlin.math.floor((rounded - whole) * 10 + 0.5).toInt()
    return if (tenth == 10) "${whole + 1}.0" else "$whole.$tenth"
}
