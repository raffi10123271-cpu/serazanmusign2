package com.example.serazanmusign2.ui

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
import androidx.camera.core.CameraSelector
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import com.example.serazanmusign2.R
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions

@Composable
fun ScanObjectScreen(
    navController: NavController
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            hasCameraPermission = isGranted
        }
    )

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    val cameraController = remember {
        LifecycleCameraController(context).apply {
            bindToLifecycle(lifecycleOwner)
            cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
        }
    }

    var detectedObject by remember { mutableStateOf<String?>(null) }
    var isScanning by remember { mutableStateOf(false) }

    val orangeHeader = Color(0xFFF09537)
    val lightGreenBg = Color(0xFFE2F3EB)
    val darkTeal = Color(0xFF0D8A82)
    val purpleBtn = Color(0xFF8B64DC)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(orangeHeader)
    ) {
        // --- HEADER ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
                    .clickable { navController.popBackStack() },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.arrow),
                    contentDescription = "Kembali",
                    modifier = Modifier.size(24.dp)
                )
            }

            Text(
                text = "Pindai Objek",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        // --- KONTEN UTAMA ---
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                .background(Color.White)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Text(
                    text = "Arahkan kamera ke objek disekitar mu",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Preview Kamera
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                if (hasCameraPermission) {
                    AndroidView(
                        factory = { ctx ->
                            PreviewView(ctx).apply {
                                controller = cameraController
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text("Izin Kamera Dibutuhkan", fontWeight = FontWeight.Bold)
                }

                Box(
                    modifier = Modifier
                        .size(180.dp)
                        .border(3.dp, Color(0xFF1DE9B6), RoundedCornerShape(16.dp))
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tombol Kontrol
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        if (hasCameraPermission && !isScanning) {
                            isScanning = true
                            detectedObject = null
                            takePhotoAndClassify(
                                controller = cameraController,
                                context = context,
                                onResult = { result ->
                                    detectedObject = result
                                    isScanning = false
                                }
                            )
                        } else if (!hasCameraPermission) {
                            permissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = orangeHeader),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.icon_camera),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (isScanning) "MEMPROSES..." else "PINDAI", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = {
                        detectedObject = null
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.icon_reverse),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("COBA LAGI", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- HASIL DETEKSI ---
            detectedObject?.let { resultText ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = lightGreenBg)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White,
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black)
                        ) {
                            Text(
                                text = "yeay! objek dikenali ⭐",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.avatar_anak_kecil),
                                contentDescription = null,
                                modifier = Modifier.size(70.dp)
                            )

                            Text(
                                text = resultText,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = darkTeal
                            )

                            Image(
                                painter = painterResource(id = R.drawable.rumah_ceria),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFCDECE3)
                        ) {
                            Text(
                                text = "Isyarat BISINDO",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                fontSize = 11.sp,
                                color = darkTeal,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Deretan Huruf & Gambar Isyarat (Aman jika file belum ada)
                        val letters = resultText.filter { it.isLetter() }.toCharArray()
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            letters.forEach { char ->
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    // Cek apakah file gambar ada, jika ada ditampilkan, jika belum diskip otomatis
                                    val imageRes = getHandSignDrawable(context, char)
                                    if (imageRes != null) {
                                        Image(
                                            painter = painterResource(id = imageRes),
                                            contentDescription = "Isyarat $char",
                                            modifier = Modifier
                                                .size(38.dp)
                                                .clip(RoundedCornerShape(6.dp))
                                                .background(Color.White)
                                                .padding(2.dp),
                                            contentScale = ContentScale.Fit
                                        )
                                    }

                                    // Kotak Huruf Teks
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = Color.White,
                                        border = androidx.compose.foundation.BorderStroke(1.dp, darkTeal),
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = char.toString(),
                                                fontWeight = FontWeight.Bold,
                                                color = darkTeal,
                                                fontSize = 13.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = darkTeal),
                                shape = RoundedCornerShape(20.dp)
                            ) {
                                Text("▶ LIHAT GERAKAN", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }

                            Button(
                                onClick = { },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = purpleBtn),
                                shape = RoundedCornerShape(20.dp)
                            ) {
                                Text("🔄 PELAJARI LAGI", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalGetImage::class)
private fun takePhotoAndClassify(
    controller: LifecycleCameraController,
    context: android.content.Context,
    onResult: (String) -> Unit
) {
    controller.takePicture(
        ContextCompat.getMainExecutor(context),
        object : ImageCapture.OnImageCapturedCallback() {
            override fun onCaptureSuccess(image: ImageProxy) {
                val mediaImage = image.image
                if (mediaImage != null) {
                    val inputImage = InputImage.fromMediaImage(
                        mediaImage,
                        image.imageInfo.rotationDegrees
                    )

                    val labeler = ImageLabeling.getClient(ImageLabelerOptions.DEFAULT_OPTIONS)

                    labeler.process(inputImage)
                        .addOnSuccessListener { labels ->
                            if (labels.isNotEmpty()) {
                                val topLabel = labels.firstOrNull { it.confidence > 0.4f }?.text ?: labels[0].text
                                val result = translateToIndonesian(topLabel)
                                onResult(result)
                            } else {
                                onResult("OBJEK TIDAK DIKENAL")
                            }
                        }
                        .addOnFailureListener { exception ->
                            exception.printStackTrace()
                            onResult("GAGAL MEMINDAI")
                        }
                        .addOnCompleteListener {
                            image.close()
                        }
                } else {
                    image.close()
                    onResult("GAGAL AMBIL FOTO")
                }
            }

            override fun onError(exception: ImageCaptureException) {
                exception.printStackTrace()
                onResult("KAMERA ERROR")
            }
        }
    )
}

private fun translateToIndonesian(englishLabel: String): String {
    val cleanLabel = englishLabel.lowercase().trim()

    return when {
        cleanLabel.contains("chair") || cleanLabel.contains("seat") || cleanLabel.contains("couch") || cleanLabel.contains("sofa") -> "KURSI"
        cleanLabel.contains("table") || cleanLabel.contains("desk") -> "MEJA"
        cleanLabel.contains("bottle") -> "BOTOL"
        cleanLabel.contains("cup") || cleanLabel.contains("mug") || cleanLabel.contains("glass") -> "GELAS"
        cleanLabel.contains("book") -> "BUKU"
        cleanLabel.contains("door") -> "PINTU"
        cleanLabel.contains("window") -> "JENDELA"
        cleanLabel.contains("clock") || cleanLabel.contains("watch") -> "JAM"
        cleanLabel.contains("bed") -> "KASUR"
        cleanLabel.contains("television") || cleanLabel.contains("screen") -> "TV"
        cleanLabel.contains("shoe") -> "SEPATU"
        cleanLabel.contains("bag") -> "TAS"
        cleanLabel.contains("pen") || cleanLabel.contains("pencil") -> "PENA"
        cleanLabel.contains("plant") || cleanLabel.contains("flower") -> "BUNGA"
        cleanLabel.contains("computer") || cleanLabel.contains("laptop") -> "KOMPUTER"
        cleanLabel.contains("refrigerator") || cleanLabel.contains("fridge") -> "KULKAS"
        cleanLabel.contains("mirror") -> "CERMIN"
        cleanLabel.contains("pillow") -> "BANTAL"
        cleanLabel.contains("fan") -> "KIPAS"
        cleanLabel.contains("plate") || cleanLabel.contains("dish") -> "PIRING"
        cleanLabel.contains("spoon") -> "SENDOK"
        cleanLabel.contains("wall") -> "DINDING"
        cleanLabel.contains("floor") -> "LANTAI"
        else -> englishLabel.uppercase()
    }
}

/**
 * Fungsi pengecekan dinamis:
 * Mencari file drawable dengan format "huruf_a", "huruf_b", dst.
 * Jika file belum ada di folder res/drawable, fungsi mengembalikan null (tidak bikin error/crash).
 */
private fun getHandSignDrawable(context: Context, char: Char): Int? {
    val resourceName = "huruf_${char.lowercaseChar()}"
    val resId = context.resources.getIdentifier(resourceName, "drawable", context.packageName)
    return if (resId != 0) resId else null
}