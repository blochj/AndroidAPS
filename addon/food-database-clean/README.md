# Food database addon for AndroidAPS (branch `food-database-clean`)

A self-contained addon branch on top of **default master** (base: `9c8787b`,
merge of v4.0.1). Everything else is stock master — including the objectives
exactly as upstream ships them. No UI-Jona redesign, no objective Advance,
no algorithm/dosing/bolus-calculation changes. Includes the multi-food meal
(#5868) so more than one food item can be added with an automatic CHO total.

## Contains

1. **Swiss BLV offline import** — 1,246 foods from the Swiss Food Composition
   Database V7.1 (FSVO/BLV, naehrwertdaten.ch), bundled in the app
   (`BlvFoodData.kt`, names/categories DE/EN/FR/IT). "Schweiz importieren
   (BLV)" button in the food list, confirm dialog with attribution, dedupe by
   name in any language, never overwrites user edits. Portion 100 g, GI empty
   (BLV has none). Note: imported foods sync to Nightscout like manually added
   foods.
2. **Open Food Facts online search** — Search-a-licious endpoint
   (`search.openfoodfacts.org`), Swiss products first, world results fill in,
   typed barcode lookup, German product names preferred, dedupe by barcode,
   search on submit only (rate limits), ODbL attribution. Add puts the product
   in the local food list.
3. **Camera barcode scan** — "Scannen" button in the Open Food Facts sheet,
   EAN-13/EAN-8/UPC-A/UPC-E with GS1 check-digit validation, torch toggle.
   Permission requested only at scan time; denial falls back to typed barcode.
   Scanning never adds by itself — product name + carbs are shown first.
4. **Food selector layout/scrolling fixes** — category/subcategory chips are
   single horizontally scrollable rows, slim one-line database buttons, food
   list gets the remaining height and scrolls (works with 1,246 foods),
   live search, + button clearance padding.
5. **Multi-food meal with percentage + GI (#5868)** — in the bolus wizard,
   add more than one item from the food list: read-only "Add to meal" preview
   with percentage 1–500% (5% steppers or typed), meal list under CHO with
   exact total, manual CHO edits kept as a flagged delta, automatic note
   (never overwritten once edited), GI category chips shown in the list and
   preserved on save, CHO-weighted absorption suggestion (fast → Bread,
   medium → Cake, slow → Pizza) applied only on tap. Confirm/deliver code is
   master-identical; the wizard only receives the CHO total + note.
6. **German strings** for all of the above (51 new keys, EN + DE).
7. **Branch CI `buildLabel`** (optional, workflow only) — labelled Drive
   folder/APK names, see "Build" below. Drop this commit if upstream's
   workflow should stay untouched.

## Excludes (deliberately)

- Objective Advance / skip-waiting — objectives are 100 % stock master.
- UI-Jona Home redesign — stays on branch `overview-redesign`.
- Any algorithm, dosing, constraint or bolus-calculation code.

## Commits (logical units, oldest first)

```
b365a51 Food database: Swiss BLV offline import + Open Food Facts search
8cb7fca Food database: selector layout/scrolling fixes + Open Food Facts search endpoint
51818df Food database: camera barcode scan for Open Food Facts
ff6f39a CI: optional buildLabel for Branch CI (Drive folder/APK naming)
09817ae Food database: German strings for BLV import + Open Food Facts
fbe5a34 Food: multi-food meal with percentage in bolus wizard + GI category (#5868)
4f76fa4 Tests: meal CHO total and note reach BolusWizard.doCalc (BLV + OFF example)
37a4725 Food: German strings for multi-food meal + GI
```

## Apply to a new master

Preferred — rebase the branch onto the new master (keeps the 8 logical
commits, conflicts only in the shared files listed below):

```bash
git fetch origin
git checkout food-database-clean
git rebase origin/master
```

Alternative — cherry-pick onto a fresh branch off the new master:

```bash
git checkout -b food-database-clean-new origin/master
git cherry-pick b365a51 8cb7fca 51818df ff6f39a 09817ae fbe5a34 4f76fa4 37a4725
# (hashes from the old branch; use `git log --reverse master..food-database-clean`
#  to list current ones)
```

Alternative — apply the patch file (single squashed change, no commit split):

```bash
git checkout -b food-database-clean-new origin/master
git am food-database-clean.patch      # preserves the 8 commits + messages
# or, without commit metadata:
git apply food-database-clean.patch && git commit -am "Food database addon"
```

## Shared-file touchpoints (future merge-conflict points)

New files (13, conflict-free unless upstream adds the same names):
`BlvFoodData.kt`, `SwissFoodDatabase.kt`, `OpenFoodFactsClient.kt`,
`BarcodeScanner.kt` (+ `.android.kt` / `.ios.kt` / `.jvm.kt`),
`FoodDatabasesTest.kt`, `BarcodeScannerTest.kt` under
`ui/src/*/kotlin/app/aaps/ui/compose/foodManagement/`, plus
`WizardMeal.kt` + `WizardMealTest.kt` under `.../wizardDialog/`.

Modified master files (12) — these are where a future rebase can conflict:

| File | What changed |
|---|---|
| `ui/.../foodManagement/FoodManagementScreen.kt` | Database buttons, BLV dialog, OFF sheet + scanner UI, chip-row layout, add-to-meal preview + GI chips. |
| `ui/.../foodManagement/FoodManagementViewModel.kt` | BLV import, OFF search/add/scan, meal percentage/GI editor state. |
| `ui/.../wizardDialog/WizardDialogScreen.kt` | Meal list under CHO, absorption suggestion + Apply. |
| `ui/.../wizardDialog/WizardDialogViewModel.kt` / `WizardDialogUiState.kt` | Meal items/manual delta/note state; CHO total feeds the unchanged calculation. |
| `appshell/.../navigation/AppNavGraph.kt` / `AppRoute.kt` | Hand the first meal item to the wizard route. |
| `ui/src/androidMain/res/values/strings.xml` | +51 keys (database + meal/GI) |
| `ui/src/androidMain/res/values-de-rDE/strings.xml` | Same 51 keys in German |
| `ui/src/androidMain/AndroidManifest.xml` | `CAMERA` permission + `camera.any` uses-feature `required=false` |
| `ui/build.gradle.kts` | CameraX + ZXing entries in `:ui` androidMain (see Dependencies) |
| `.github/workflows/branch-ci.yml` | Optional `buildLabel` input (drop if unwanted) |

## Dependencies

**None new.** CameraX 1.7.0 + ZXing core 3.5.4 already ship in the app for
the client QR scanner (`:plugins:sync`, Apache-2.0 both, no Play services /
ML Kit); `:ui` androidMain just declares the same catalog entries. APK size
impact ≈ 0. BLV data is bundled source (`BlvFoodData.kt`, ~210 KB), no
runtime download. Open Food Facts needs internet; BLV import works offline.

## Build

Push branch `food-database-clean`, then GitHub → Actions → **Branch CI** →
Run workflow → branch `food-database-clean`, `buildLabel` e.g. `Food-Database v1`.
Result on Google Drive: `AAPS/Food-Database v1 - 4.0.1/` with
`aaps-Food-Database-v1-4.0.1.apk` (+ wear). Empty label = old naming.

## Verification status

Static check only (no Java/emulator on the build machine; Branch CI builds
APKs, does not run tests): expect/actual scanner pairs present for
android/ios/jvm, manifest + gradle entries checked, all 51 string keys exist
in EN and DE and are referenced, no references to objective Advance code (objectives diff vs master is
empty). Unit tests included (`FoodDatabasesTest`, `BarcodeScannerTest`,
`WizardMealTest`, wizard/food ViewModel tests) but not executed. Camera decode,
permission flow and German layout still need an on-device check after the
first build.

Build naming: APKs and Drive folder always include the AAPS version, e.g. aaps-Food-Database-Clean-v2-4.0.1.apk in AAPS/Food-Database-Clean v2 - 4.0.1. Keep this when applying to a new master (version part updates automatically from the app version).

Versioning rule (Jona, 2026-12-28): always call it v1 as long as no major changes; current version is v1. Only bump to v2 on a major change. AAPS version stays in APK/folder name.
