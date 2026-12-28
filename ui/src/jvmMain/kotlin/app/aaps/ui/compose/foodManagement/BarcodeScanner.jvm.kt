package app.aaps.ui.compose.foodManagement

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import app.aaps.core.ui.CoreUiStrings
import app.aaps.core.ui.compose.AapsSpacing
import app.aaps.core.ui.compose.stringResource
import app.aaps.ui.UiStrings

/**
 * No desktop camera scanner (same reasoning as the JVM QR scanner in `:plugins:sync`:
 * Java has no camera API). The scan button is gated off on JVM via `qrScannerAvailable`,
 * so this is only a safety net that explains itself; typed barcode search still works.
 */
@Composable
internal actual fun FoodBarcodeScanner(onScanned: (String) -> Unit, onCancel: () -> Unit, modifier: Modifier) {
    Column(modifier = modifier) {
        Box(
            modifier = Modifier.fillMaxWidth().weight(1f).padding(AapsSpacing.xxLarge),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(UiStrings.food_off_scan_unavailable),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
            TextButton(onClick = onCancel) { Text(stringResource(CoreUiStrings.cancel)) }
        }
    }
}
