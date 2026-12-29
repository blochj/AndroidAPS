package app.aaps.ui.compose.foodManagement

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Scanned-code validation: a misread frame must never trigger an Open Food Facts lookup
 * for a code that cannot be a product barcode. (Camera/ZXing decoding itself needs a
 * device and is not covered here.)
 */
class BarcodeScannerTest {

    @Test
    fun `valid EAN-13 EAN-8 and UPC-A codes pass`() {
        assertEquals("7613034626844", normalizeScannedBarcode("7613034626844")) // EAN-13
        assertEquals("4006381333931", normalizeScannedBarcode(" 4006381333931 ")) // trimmed
        assertEquals("96385074", normalizeScannedBarcode("96385074")) // EAN-8
        assertEquals("036000291452", normalizeScannedBarcode("036000291452")) // UPC-A
    }

    @Test
    fun `wrong check digit is rejected`() {
        assertNull(normalizeScannedBarcode("7613034626845"))
        assertFalse(hasValidGtinCheckDigit("7613034626845"))
        assertTrue(hasValidGtinCheckDigit("7613034626844"))
    }

    @Test
    fun `non barcodes are rejected`() {
        assertNull(normalizeScannedBarcode(""))
        assertNull(normalizeScannedBarcode("Rivella"))
        assertNull(normalizeScannedBarcode("12345")) // too short
        assertNull(normalizeScannedBarcode("76130346268441")) // 14 digits, bad check digit
        assertNull(normalizeScannedBarcode("https://example.org/7613034626844")) // QR payload
    }
}
