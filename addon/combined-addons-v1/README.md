# combined-addons-v1 addon

Combined branch: `food-database-clean` + `objectives-advance`, based on master 4.0.1.
One APK with both addons (installing separate addon APKs replaces the other).

## Contains
- Swiss BLV offline food import (1,246 foods), Open Food Facts online search, camera barcode scan
- Multi-meal: percentage per food, meal list with CHO total + note, GI chips, absorption suggestion on tap
- Objective Advance („Überspringen“): one-click advance, no mandatory tasks/exam/wait
- Branch CI buildLabel support (droppable)

## Apply to a new master
Option A (git): `git checkout -b combined-new origin/master && git cherry-pick master..combined-addons-v1`
Option B (patch): on new master, `git am combined-addons.patch`
Option C (web): create branch from new master, merge `combined-addons-v1`, resolve conflicts in shared files
(FoodManagement/WizardDialog screens+ViewModels, AppNavGraph/AppRoute, objectives files, EN+DE strings, AndroidManifest, ui/build.gradle.kts, branch-ci.yml).

## Browser build
Actions → Branch CI → branch → buildLabel `Combined-Addons v1`, variant fullRelease.
Naming rule: always v1 until a major change; AAPS version stays in APK/folder name,
e.g. `aaps-Combined-Addons-v1-4.0.1.apk` in `AAPS/Combined-Addons v1 - 4.0.1`.

Separate addon branches: `food-database-clean` (addon/food-database-clean/README.md),
`objectives-advance` (addon/objectives-advance/README.md).
