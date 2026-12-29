package app.aaps.ui.compose.foodManagement

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Camera barcode scanner for Open Food Facts product codes (EAN/UPC).
 *
 * Android implementation reuses the CameraX + ZXing stack already in the project for the
 * client QR scanner (`:plugins:sync`), so no new dependency and no Play services. The
 * button that opens this is gated on `qrScannerAvailable` from `:core:ui`; platforms
 * without a camera scanner show an explanation and the typed-barcode path stays.
 *
 * [onScanned] fires at most once per scanner instance, with a validated GTIN
 * (see [normalizeScannedBarcode]). [onCancel] returns to the sheet, query preserved.
 */
@Composable
internal expect fun FoodBarcodeScanner(
    onScanned: (String) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier,
)

/**
 * Validates a scanned/typed product code: digits only, GTIN length 8/12/13/14, and the
 * GS1 check digit must match. Returns the code unchanged, or null when it cannot be a
 * product barcode (a misread frame, a QR payload, an internal code). UPC-E (8 digits
 * with a compressed number system) is accepted by length only when its expanded check
 * digit cannot be verified here; ZXing already verifies UPC-E while decoding.
 */
internal fun normalizeScannedBarcode(raw: String): String? {
    val code = raw.trim()
    if (code.length !in intArrayOf(8, 12, 13, 14)) return null
    if (!code.all { it.isDigit() }) return null
    return if (hasValidGtinCheckDigit(code)) code else null
}

/** GS1 check digit: from the rightmost data digit, weights alternate 3,1,3,1… */
internal fun hasValidGtinCheckDigit(code: String): Boolean {
    if (code.length < 2 || !code.all { it.isDigit() }) return false
    var sum = 0
    var weight = 3
    for (i in code.length - 2 downTo 0) {
        sum += (code[i] - '0') * weight
        weight = if (weight == 3) 1 else 3
    }
    val check = (10 - sum % 10) % 10
    return check == code.last() - '0'
}
