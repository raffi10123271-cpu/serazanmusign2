package com.example.serazanmusign2.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.serazanmusign2.R
import com.example.serazanmusign2.navigation.Screen

@Composable
fun MapScreen(
    navController: NavController
) {
    val scrollState = rememberScrollState()

    // 1. BOX UTAMA PALING LUAR
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // 2. GAMBAR BACKGROUND DITAROH DI LUAR SCAFFOLD
        Image(
            painter = painterResource(id = R.drawable.bg_kota_isyarat),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .offset(y = (-50).dp),
            contentScale = ContentScale.Crop
        )

        // 3. SCAFFOLD TRANSPARAN
        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                AppBottomNavigationBar(navController = navController, currentRoute = Screen.Map.route)
            }
        ) { paddingValues ->
            // 4. KONTEN SCROLLABLE
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = paddingValues.calculateBottomPadding())
                    .verticalScroll(scrollState)
            ) {
                // Memberi ruang atas untuk Status Bar
                Spacer(modifier = Modifier.height(36.dp))

                // HEADER ATAS (Tombol Back di Kiri & Judul Presisi di Tengah)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // 🛠️ TOMBOL ARROW DIKUNCI DI KIRI DENGAN AREA SENTUH LUAS (RESPONSIF)
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .size(48.dp) // Area klik ideal 48.dp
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

                    // TEKS JUDUL DI TENGAH LAYAR
                    Text(
                        text = "peta kota isyarat",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // AVATAR KARAKTER
                Image(
                    painter = painterResource(id = R.drawable.avatar_anak_kecil),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 24.dp)
                        .size(100.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // KARTU LOKASI PETA
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Item 1: Rumah Ceria (Kanan)
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                        MapLocationItem(imageRes = R.drawable.rumah_ceria) {
                            navController.navigate(Screen.Quiz.route)
                        }
                    }

                    // Item 2: Sekolah Seru (Kiri)
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                        MapLocationItem(imageRes = R.drawable.sekolah_seru) {
                            navController.navigate(Screen.Quiz.route)
                        }
                    }

                    // Item 3: Taman Bermain (Kanan)
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                        MapLocationItem(imageRes = R.drawable.taman_bermain) {
                            navController.navigate(Screen.Quiz.route)
                        }
                    }

                    // Item 4: Dunia Buah (Kiri)
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                        MapLocationItem(imageRes = R.drawable.dunia_buah) { }
                    }

                    // Item 5: Dunia Hewan (Kanan)
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                        MapLocationItem(imageRes = R.drawable.dunia_hewan) { }
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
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
            .width(120.dp)
            .aspectRatio(0.75f)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        contentScale = ContentScale.Fit
    )
}