# Food-POC v1 (4.0.2)

Upstream food database POC (#5628, Philoul `poc/food-openfoodfacts` @ 4a7ec6f)
merged onto AAPS 4.0.2 master (33dfeba). Branch `food-poc-favourites-v1`.

## Includes
- Favourites: star via card menu, star before name, favourites filter in top bar
  for foods/dishes/meals.
- Open Food Facts import by barcode/name, dishes + standard meals, history,
  photos/notes, category filters, CSV export, backup/restore.

## Limits
- Favourites/dishes/meals/history are phone-only (separate food-book file),
  NOT Nightscout-synced. Not sorted first, no star in bolus wizard.
- No BLV offline import, no Migros fallback, no multi-meal %/GI chips
  (those are in FD-NS-Sync v1, not here).
- New POC strings are English only.
- Make a food-book backup before leaving the POC, or that data stays behind.

## Switch-back
DATABASE_VERSION = 36 (same as stock 4.0.2), applicationId and
versionCode 1500 unchanged: update-install over stock and back should
preserve database, history and active pod. POC food-book data is not
visible in stock.

## Reapply
`food-poc-favourites-v1.patch` is the diff against 4.0.2 master.
Build: Branch CI, fullRelease + aapsclientRelease, label `Food-POC v1`.
Drive: `AAPS/Food-POC v1 - 4.0.2`.
Not device-tested.
