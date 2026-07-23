package com.example.serazanmusign2.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.serazanmusign2.R

@Composable
fun MapScreen(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // 1. Background Peta Penuh
        Image(
            painter = painterResource(id = R.drawable.bg_kota_isyarat),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Konten dibuat Scrollable agar muat di semua ukuran layar Pixel
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // 2. Header (Tombol Back, Title, & Avatar Anak)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(top = 16.dp, start = 16.dp, end = 16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .size(48.dp) // 1. MEMPERBESAR area klik & ikon (default biasanya 24.dp - 32.dp)
                            .offset(x = 8.dp, y = -20.dp) // 2. MEMINDAHKAN posisi (x = kanan/kiri, y = bawah/atas)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black,
                            modifier = Modifier.size(36.dp) // Ukuran visual gambarnya saja
                        )
                    }

                    Text(
                        text = "peta kota isyarat",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        modifier = Modifier
                            .weight(1f)
                            .offset(x = 0.dp, y = -20.dp),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.size(48.dp)) // Penyeimbang alignment
                }

                // Avatar Karakter Anak Perempuan (Sesuai Mockup)
                Image(
                    painter = painterResource(id = R.drawable.avatar_anak_kecil),
                    contentDescription = "Avatar",
                    modifier = Modifier
                        .padding(start = 8.dp, top = 4.dp)
                        .size(64.dp)
                )
            }

            // 3. Posisi Kartu Zig-Zag Mengikuti Jalan
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(720.dp) // Ruang untuk penempatan kartu secara vertikal
            ) {
                // --- Kartu 1: Rumah Ceria (Kanan Atas) ---
                MapCardItem(
                    imageRes = R.drawable.rumah_ceria,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 10.dp, end = 24.dp)
                        .width(145.dp),
                    onClick = { /* Navigasi ke Rumah Ceria */ }
                )

                // --- Kartu 2: Sekolah Seru (Kiri Tengah) ---
                MapCardItem(
                    imageRes = R.drawable.sekolah_seru,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(top = 130.dp, start = 24.dp)
                        .width(145.dp),
                    onClick = { /* Navigasi ke Sekolah Seru */ }
                )

                // --- Kartu 3: Taman Bermain (Kanan Tengah) ---
                MapCardItem(
                    imageRes = R.drawable.taman_bermain,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 260.dp, end = 24.dp)
                        .width(145.dp),
                    onClick = { /* Navigasi ke Taman Bermain */ }
                )

                // --- Kartu 4: Dunia Buah (Kiri Bawah - Lock) ---
                MapCardItem(
                    imageRes = R.drawable.dunia_buah,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(top = 390.dp, start = 24.dp)
                        .width(145.dp),
                    onClick = { /* Terkunci */ }
                )

                // --- Kartu 5: Dunia Hewan (Kanan Bawah - Lock) ---
                MapCardItem(
                    imageRes = R.drawable.dunia_hewan,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 450.dp, end = 24.dp)
                        .width(145.dp),
                    onClick = { /* Terkunci */ }
                )
            }
        }
    }
}

@Composable
fun MapCardItem(
    imageRes: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = modifier.clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxWidth()
        )
    }
}