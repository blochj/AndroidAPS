# Objectives Advance addon (v1)

Small addon branch `objectives-advance` on top of AAPS master (`9c8787b`, 4.0.1).
Stackable with `food-database-clean`; contains nothing else.

## Contains
- One-click **Advance** button (German: **Überspringen**) on the current objective.
  Completes it in one click regardless of tasks, exam questions or waiting time,
  starts the next objective, and lifts gates exactly as normal completion does
  (same started/accomplished timestamps as Start + Verify).
- Advance skips the NTP true-time check (that check proves the wait elapsed;
  Advance waives the wait, so timestamps use device time and it works offline).
- Normal Start/Verify unchanged. Sequential only: locked or already-accomplished
  objectives do not advance. Logged as `OBJECTIVES_SKIPPED`.
- EN + DE strings (`objectives_button_advance`: "Advance" / "Überspringen").
- Optional Branch CI `buildLabel` workflow change (droppable if upstream adds it).

## Excludes
Food databases, multi-meal, UI-Jona redesign, algorithm/dosing changes
(beyond objective gating as designed above).

## Apply to a new master
Option A (local git, preferred):
```bash
git fetch origin
git checkout -b objectives-advance-new origin/master
git cherry-pick 9c8787b..objectives-advance
# or rebase: git rebase --onto origin/master 9c8787b objectives-advance
git push origin objectives-advance-new
```
Option B (patch): on the new master, `git am objectives-advance.patch`.
Option C (GitHub web): create branch from new master, merge `objectives-advance`
into it, resolve conflicts in the touchpoints below.

## Shared-file touchpoints (future conflict points)
- `plugins/constraints/.../objectives/ObjectivesPlugin.kt`
- `plugins/constraints/.../objectives/compose/ObjectivesScreen.kt`
- `.../ObjectivesViewModel.kt`, `ObjectivesUiState.kt`, `ObjectivesComposeContent.kt`
- `plugins/constraints/src/androidMain/res/values/objectives.xml` (+ `values-de-rDE`)
- `.github/workflows/branch-ci.yml` (droppable)
- Tests: `ObjectivesPluginTest.kt`, `ObjectivesScreenTest.kt`

## Browser build + naming
Actions → Branch CI → Run workflow → branch `objectives-advance`,
buildLabel e.g. `Objectives-Advance v1`.
Naming rule: always **v1** until a major change; AAPS version always in
APK/folder name, e.g. `aaps-Objectives-Advance-v1-4.0.1.apk` in
`AAPS/Objectives-Advance v1 - 4.0.1` (version part updates automatically).

## Verified / unverified
Patch verified: `git am` onto `9c8787b` in a clean worktree reproduces the
branch tree exactly. Not compiled/run locally (no Java); tests included but
not executed. Needs Branch CI build + on-device check (click through
objectives 1→10, gates lift, German label fits).
