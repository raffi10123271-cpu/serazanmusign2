package com.example.serazanmusign2.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.serazanmusign2.R
import com.example.serazanmusign2.navigation.Screen
import kotlin.math.roundToInt

@Composable
fun MapScreen(
    navController: NavController
) {
    // 1. CONTAINER UTAMA
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // 2. GAMBAR BACKGROUND
        Image(
            painter = painterResource(id = R.drawable.bg_kota_isyarat),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // 3. SCAFFOLD TRANSPARAN
        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                AppBottomNavigationBar(navController = navController, currentRoute = Screen.Map.route)
            }
        ) { paddingValues ->
            // 4. AREA PETA (BOX ABSOLUT UNTUK POSISI BEBAS)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = paddingValues.calculateBottomPadding())
            ) {

                // --- HEADER ATAS (Tombol Back & Judul) ---
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 40.dp, start = 16.dp, end = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .size(48.dp)
                            .clip(CircleShape)
                            .clickable {
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Home.route) { inclusive = true }
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.arrow),
                            contentDescription = "Kembali ke Beranda",
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    Text(
                        text = "peta kota isyarat",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                // --- ITEM-ITEM PETA DENGAN POSISI AWAL ABSOLUT (DAPAT DIGESER) ---

                // Avatar Anak Kecil
                DraggableItem(initialX = 30f, initialY = 120f) {
                    Image(
                        painter = painterResource(id = R.drawable.avatar_anak_kecil),
                        contentDescription = null,
                        modifier = Modifier.size(90.dp)
                    )
                }

                // 1. Rumah Ceria
                DraggableItem(initialX = 230f, initialY = 200f) {
                    MapLocationItem(imageRes = R.drawable.rumah_ceria) {
                        navController.navigate(Screen.Quiz.route)
                    }
                }

                // 2. Sekolah Seru
                DraggableItem(initialX = 40f, initialY = 320f) {
                    MapLocationItem(imageRes = R.drawable.sekolah_seru) {
                        navController.navigate(Screen.Quiz.route)
                    }
                }

                // 3. Taman Bermain
                DraggableItem(initialX = 230f, initialY = 440f) {
                    MapLocationItem(imageRes = R.drawable.taman_bermain) {
                        navController.navigate(Screen.Quiz.route)
                    }
                }

                // 4. Dunia Buah
                DraggableItem(initialX = 40f, initialY = 550f) {
                    MapLocationItem(imageRes = R.drawable.dunia_buah) { }
                }

                // 5. Dunia Hewan (Langsung Kelihatan di Kanan Bawah!)
                DraggableItem(initialX = 230f, initialY = 570f) {
                    MapLocationItem(imageRes = R.drawable.dunia_hewan) { }
                }
            }
        }
    }
}

// Sub-component untuk membuat elemen bisa digeser-geser secara bebas
@Composable
fun DraggableItem(
    initialX: Float,
    initialY: Float,
    content: @Composable () -> Unit
) {
    var offsetX by remember { mutableFloatStateOf(initialX) }
    var offsetY by remember { mutableFloatStateOf(initialY) }

    Box(
        modifier = Modifier
            .offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    offsetX += dragAmount.x
                    offsetY += dragAmount.y
                }
            }
    ) {
        content()
    }
}

// Sub-component Item Gambar Lokasi
@Composable
fun MapLocationItem(
    imageRes: Int,
    onClick: () -> Unit
) {
    Image(
        painter = painterResource(id = imageRes),
        contentDescription = null,
        modifier = Modifier
            .width(110.dp)
            .aspectRatio(0.75f)
            .clickable { onClick() },
        contentScale = ContentScale.Fit
    )
}