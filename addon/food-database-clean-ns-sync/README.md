# food-database-clean-ns-sync addon

Branch `food-database-clean-ns-sync` = master (4.0.1, `9c8787b`)
+ `food-database-clean` addon (Swiss BLV offline import, Open Food Facts online
search + camera barcode, multi-meal %/GI)
+ Nightscout food sync backported from upstream dev (4.0.2)
+ food download cap 2,000
+ Migros fallback search (unofficial guest endpoints)
+ starred food favourites, synced via Nightscout.

**Requires Nightscout >= 15.0.9.** Older Nightscout gets a notice naming both
versions; sync continues, but food changes made in the Nightscout food editor
may not be seen and removed foods may still show there (#5675).

## What the sync part does

Upstream commits cherry-picked (dev head `5e1f84c` verified):

- `d9934566` NSClient: a food change in Nightscout comes to the phone without
  a full sync (#5675) — correct `food` collection name on socket/lastModified,
  whole-list read on first load / Full sync / newer `/lastModified`, client
  removes foods missing from a whole list, socket delete removes on phone.
- `7278837c` Food: the master is the only phone that writes food to
  Nightscout, a client changes food through the master — master uploads food
  create/PATCH/DELETE, Caregiver client sends `BatchAction.FoodSave` /
  `Remove(FOOD)` to the master, food screen read-only with reason when not
  paired / master unreachable / role too low, echo matched by values,
  Nightscout 15.0.9 minimum + old-version notice, food undo removed.
- Cap: `LoadFoodsRunner.LIMIT` 1,000 -> **2,000** (BLV import alone is 1,246
  foods; upstream's 1,000 would silently cut the shared list on followers).
- Addon adaptation: BLV import and Open Food Facts Add go through the master
  (`FoodSave` batches, BLV chunked 100/batch), buttons disabled when food is
  read-only on that phone, GI category carried in `FoodSave`/DTO/mapping and
  stored by the master. German strings for the new texts.

## Migros fallback

Online search order: Open Food Facts first; only when it finds nothing or
fails, migros.ch is searched (name or barcode) and results are shown under a
"Migros" header. No official Migros API exists; this uses the website's guest
endpoints (guest token header `leshopch`, onesearch v5 search -> productIds,
product-display v2 product-detail nutrition table), shapes per the community
migros-api-wrapper. It can break at any time — failures only show a note,
Open Food Facts is unaffected. Barcode results are kept only on exact GTIN
match. Added foods: portion 100 g/ml, whole grams, Migros category,
subCategory marker `Migros:<gtin>` for dedupe, GI empty, added through the
master (`FoodSave`) like OFF products, so they sync to followers. Only the
typed query/barcode leaves the phone. Verified: guest endpoint answers from
the user's phone (datacenter IPs get Cloudflare 403); live search/detail
parsing still needs the on-device test.

## Favourites

Star (★/☆) on each food row in the food list and the bolus-wizard food
selector (same screen). "★ Favourites"/"★ Favoriten" chip first in the
category row filters to starred foods; in "All" starred foods sort to the
top. The flag syncs exactly like the GI category: master uploads it to
Nightscout (`favorite` field on the
food document, missing = unstarred), followers download it, a client stars
through the master (`BatchAction.FoodSave.favorite`). Editor saves preserve
the star; BLV/OFF/Migros imports start unstarred and dedupe never overwrites
an existing (starred) food.

**No database change, reverse-install safe:** the star is deliberately NOT
a database column. The food table and database version (v36) are identical
to stock master, and applicationId/versionCode (1500) are unchanged, so
this build and a stock AAPS build (same signing key) can be installed over
each other as an app update without losing the database, history or an
active pod. Each phone keeps its copy of the stars in preferences
(`StringNonKey.FoodFavorites`, a JSON set of food keys — Nightscout id
and/or name+category, see `FoodFavorites`); `FD.favorite` exists only in
memory, overlaid from that set for the UI and the Nightscout upload, and
written back into it on download/toggle. Going back to stock leaves the
stars in Nightscout and in preferences, so they reappear on return.

## Excluded (deliberately not imported)

The rest of the 4.0.2 sync model: main-phone-upload-only for
treatments/targets/profiles/running mode, removal of upload/receive/websocket
settings, mandatory websockets, Full-sync source filtering. Food sync did not
depend on them; the two upstream food commits cherry-picked with only
food-UI/docs conflicts. No algorithm/dosing/bolus-calculation changes.
Objective gating untouched. (Food *values* now reach every phone, so a wrong
food entry is shared — that is the point, and the master confirmation for
client removals still applies.)

## Warning: first sync uploads the BLV list

On first upload after installing this build, the master will upload every
local food without a Nightscout id — up to ~1,246 BLV foods plus OFF/manual
foods, one POST each. Followers then download the whole list (cap 2,000).
Expect a long first sync and a large Nightscout `food` collection. Foods
already in Nightscout from elsewhere are matched by Nightscout id / echo
values; a same-name food without an id can duplicate — check after first sync.

## Apply to a new master

```bash
git fetch origin
git checkout -b food-database-clean-ns-sync-new origin/master   # new master
git cherry-pick master..food-database-clean-ns-sync             # or rebase --onto
# or with the patch:
git am food-database-ns-sync.patch
git push origin food-database-clean-ns-sync-new
```

If upstream master already contains the 4.0.2 food sync, drop the two
upstream cherry-picks and keep: addon commits, cap 2,000, BLV/OFF-through-
master adaptation, GI in FoodSave, German strings.

Browser build: GitHub Actions -> Branch CI -> branch -> buildLabel
`Food-Database-Clean-NS-Sync v1`, variant fullRelease. Naming rule: always
v1 until a major change; AAPS version stays in folder/APK name, e.g.
`AAPS/Food-Database-Clean-NS-Sync v1 - 4.0.1` /
`aaps-Food-Database-Clean-NS-Sync-v1-4.0.1.apk`.

## Touchpoints (future conflict points)

Addon: FoodManagementScreen/ViewModel, OpenFoodFactsClient, MigrosClient, WizardDialog*, AppNavGraph/AppRoute,
EN+DE strings, AndroidManifest, ui/build.gradle.kts, branch-ci.yml.
Sync: DataSyncSelectorV3, NSClientV3Plugin, StoreDataForDbImpl,
LoadFoodsRunner/LoadStatusRunner, NsFrameHandler/NsConnectHandler,
NightscoutApi/NSAndroidClient(Impl), FoodMapper, SyncNsFoodTransaction,
BatchAction/BatchActionMapping/ClientControlMessage, MasterActionExecutorImpl,
MasterRecordWriter, RecordRemoval/ActionFailure, Config SUPPORTED_NS_VERSION
(app/desktop/iOS), _docs/CLIENT_CONTROL.md.

## Unverified

No Java/emulator locally: compile and tests (included, not executed) need
Branch CI. Real sync needs Nightscout >= 15.0.9 with master + paired
Caregiver follower: first BLV upload volume/time, follower download of
1,246 foods under the 2,000 cap, client add/edit/remove through master,
socket echo de-duplication, old-Nightscout notice. Migros live calls only
work from the phone (guest token, search, detail nutrition parsing).
