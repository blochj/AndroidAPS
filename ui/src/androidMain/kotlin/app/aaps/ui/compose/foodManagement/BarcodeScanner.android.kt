package app.aaps.ui.compose.foodManagement

import android.Manifest
import android.content.pm.PackageManager
import android.util.Size
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashlightOff
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import app.aaps.core.ui.CoreUiStrings
import app.aaps.core.ui.compose.AapsSpacing
import app.aaps.core.ui.compose.stringResource
import app.aaps.ui.UiStrings
import com.google.zxing.BarcodeFormat
import com.google.zxing.BinaryBitmap
import com.google.zxing.DecodeHintType
import com.google.zxing.MultiFormatReader
import com.google.zxing.NotFoundException
import com.google.zxing.PlanarYUVLuminanceSource
import com.google.zxing.common.HybridBinarizer
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Android food barcode scanner: CameraX preview/analysis + ZXing, the same stack as the
 * client QR scanner in `:plugins:sync` (no Play services, no new dependency). Camera
 * permission is asked only when the scanner opens; denial leaves the typed-barcode
 * search in the sheet fully usable.
 */
@Composable
internal actual fun FoodBarcodeScanner(onScanned: (String) -> Unit, onCancel: () -> Unit, modifier: Modifier) {
    val context = LocalContext.current
    var granted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var refused by remember { mutableStateOf(false) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { allowed ->
        granted = allowed
        refused = !allowed
    }
    LaunchedEffect(Unit) { if (!granted) launcher.launch(Manifest.permission.CAMERA) }

    Column(modifier = modifier) {
        if (granted) {
            BarcodeCameraPreview(onScanned = onScanned, modifier = Modifier.fillMaxWidth().weight(1f))
            Text(
                text = stringResource(UiStrings.food_off_scan_hint),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = AapsSpacing.small)
            )
        } else {
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f).padding(AapsSpacing.xxLarge),
                contentAlignment = Alignment.Center
            ) {
                if (refused) Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(AapsSpacing.large)
                ) {
                    Text(
                        text = stringResource(UiStrings.food_off_scan_camera_refused),
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                    Button(onClick = { launcher.launch(Manifest.permission.CAMERA) }) {
                        Text(stringResource(CoreUiStrings.retry))
                    }
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onCancel) { Text(stringResource(CoreUiStrings.cancel)) }
        }
    }
}

@Composable
private fun BarcodeCameraPreview(onScanned: (String) -> Unit, modifier: Modifier) {
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnScanned by rememberUpdatedState(onScanned)
    val analysisExecutor: ExecutorService = remember { Executors.newSingleThreadExecutor() }
    var cameraProvider by remember { mutableStateOf<ProcessCameraProvider?>(null) }
    var camera by remember { mutableStateOf<Camera?>(null) }
    var torchOn by remember { mutableStateOf(false) }
    DisposableEffect(Unit) {
        onDispose {
            cameraProvider?.unbindAll()
            analysisExecutor.shutdown()
        }
    }
    Box(modifier = modifier) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { viewContext ->
                val previewView = PreviewView(viewContext).apply { scaleType = PreviewView.ScaleType.FILL_CENTER }
                val mainExecutor = ContextCompat.getMainExecutor(viewContext)
                val providerFuture = ProcessCameraProvider.getInstance(viewContext)
                providerFuture.addListener({
                    val provider = providerFuture.get()
                    cameraProvider = provider
                    val preview = Preview.Builder().build().also { it.surfaceProvider = previewView.surfaceProvider }
                    val analysis = ImageAnalysis.Builder()
                        .setResolutionSelector(
                            ResolutionSelector.Builder()
                                .setResolutionStrategy(
                                    ResolutionStrategy(
                                        Size(1280, 720),
                                        ResolutionStrategy.FALLBACK_RULE_CLOSEST_HIGHER_THEN_LOWER
                                    )
                                )
                                .build()
                        )
                        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                        .build()
                        .also {
                            it.setAnalyzer(
                                analysisExecutor,
                                BarcodeAnalyzer { code -> mainExecutor.execute { currentOnScanned(code) } }
                            )
                        }
                    provider.unbindAll()
                    camera = provider.bindToLifecycle(
                        lifecycleOwner, CameraSelector.DEFAULT_BACK_CAMERA, preview, analysis
                    )
                }, mainExecutor)
                previewView
            }
        )
        if (camera?.cameraInfo?.hasFlashUnit() == true) {
            IconButton(
                onClick = {
                    torchOn = !torchOn
                    camera?.cameraControl?.enableTorch(torchOn)
                },
                modifier = Modifier.align(Alignment.BottomEnd).padding(AapsSpacing.medium)
            ) {
                Icon(
                    imageVector = if (torchOn) Icons.Filled.FlashlightOn else Icons.Filled.FlashlightOff,
                    contentDescription = stringResource(UiStrings.food_off_scan_torch)
                )
            }
        }
    }
}

/**
 * Decodes EAN/UPC product barcodes from the brightness plane of each frame.
 * Runs on the analysis thread; delivers at most one validated code (debounce:
 * the same barcode stays in view for many frames, lookup must run once).
 */
private class BarcodeAnalyzer(private val onDecoded: (String) -> Unit) : ImageAnalysis.Analyzer {

    private val reader = MultiFormatReader().apply {
        setHints(
            mapOf(
                DecodeHintType.POSSIBLE_FORMATS to listOf(
                    BarcodeFormat.EAN_13, BarcodeFormat.EAN_8,
                    BarcodeFormat.UPC_A, BarcodeFormat.UPC_E
                ),
                DecodeHintType.TRY_HARDER to true
            )
        )
    }
    private val delivered = AtomicBoolean(false)

    override fun analyze(image: ImageProxy) {
        try {
            if (delivered.get()) return
            val plane = image.planes.firstOrNull() ?: return
            val rowStride = plane.rowStride
            val bytes = ByteArray(plane.buffer.remaining()).also { plane.buffer.get(it) }
            // 1D barcodes are not rotation-invariant like QR codes: in portrait the sensor
            // frame is rotated 90/270 degrees, so rotate the luminance plane upright first.
            // (data, dataWidth, dataHeight, cropWidth): unrotated frames keep their row
            // stride as dataWidth and crop to the image width; rotated frames are packed.
            val frame = when (image.imageInfo.rotationDegrees) {
                90 -> Frame(rotate90(bytes, rowStride, image.width, image.height), image.height, image.width)
                270 -> Frame(rotate270(bytes, rowStride, image.width, image.height), image.height, image.width)
                else -> Frame(bytes, rowStride, image.height, image.width)
            }
            val source = PlanarYUVLuminanceSource(
                frame.data, frame.dataWidth, frame.dataHeight, 0, 0, frame.cropWidth, frame.dataHeight, false
            )
            val result = try {
                reader.decodeWithState(BinaryBitmap(HybridBinarizer(source)))
            } catch (_: NotFoundException) {
                null
            } finally {
                reader.reset()
            } ?: return
            // UPC-E check digit is computed on the expanded UPC-A form, so the plain GTIN
            // check in normalizeScannedBarcode would reject valid UPC-E codes; ZXing has
            // already verified it during decoding.
            val code = normalizeScannedBarcode(result.text)
                ?: result.text.takeIf {
                    result.barcodeFormat == BarcodeFormat.UPC_E && it.length == 8 && it.all { c -> c.isDigit() }
                }
                ?: return
            if (delivered.compareAndSet(false, true)) onDecoded(code)
        } catch (_: Exception) {
            // A frame that cannot be read (glare, damaged code): the next frame is tried.
        } finally {
            image.close()
        }
    }

    private class Frame(
        val data: ByteArray,
        val dataWidth: Int,
        val dataHeight: Int,
        val cropWidth: Int = dataWidth,
    )

    /** Rotates the Y plane (rowStride may exceed width) 90 degrees clockwise. */
    private fun rotate90(bytes: ByteArray, rowStride: Int, width: Int, height: Int): ByteArray {
        val out = ByteArray(width * height)
        for (y in 0 until height) for (x in 0 until width) {
            out[x * height + (height - 1 - y)] = bytes[y * rowStride + x]
        }
        return out
    }

    /** Rotates the Y plane 270 degrees clockwise (90 counter-clockwise). */
    private fun rotate270(bytes: ByteArray, rowStride: Int, width: Int, height: Int): ByteArray {
        val out = ByteArray(width * height)
        for (y in 0 until height) for (x in 0 until width) {
            out[(width - 1 - x) * height + y] = bytes[y * rowStride + x]
        }
        return out
    }
}
