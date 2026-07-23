package com.example.serazanmusign2.ui // Sesuaikan nama package kamu

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun AlphabetScreen(navController: NavController) {
    // Colors berdasarkan mockup
    val purpleHeader = Color(0xFF8B63D8)
    val lightBlueCircle = Color(0xFFE2F3F8)
    val lightPurpleSelected = Color(0xFFA582EC)

    var selectedLetter by remember { mutableStateOf("D") }
    val alphabetList = ('A'..'Z').map { it.toString() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(purpleHeader)
    ) {
        // ----------------------------------------------------
        // 1. HEADER (Ungu + Arrow Back + Title)
        // ----------------------------------------------------
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White,
                modifier = Modifier
                    .size(28.dp)
                    .clickable { navController.popBackStack() }
            )

            Text(
                text = "Belajar Alfabet Isyarat",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        // ----------------------------------------------------
        // 2. KONTEN UTAMA (Kartu Putih Besar)
        // ----------------------------------------------------
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            color = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Progress Counter (Pil: "4 dari 26 Huruf")
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, Color.Black),
                    color = Color.White
                ) {
                    Text(
                        text = "4 dari 26 Huruf",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Progress Bar dengan Bintang di Ujung Right
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(0.85f)
                ) {
                    LinearProgressIndicator(
                        progress = { 4f / 26f },
                        modifier = Modifier
                            .weight(1f)
                            .height(10.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, Color.Black, RoundedCornerShape(10.dp)),
                        color = purpleHeader,
                        trackColor = Color.White
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("⭐", fontSize = 18.sp)
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Judul Huruf
                Text(
                    text = "Huruf $selectedLetter",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = purpleHeader
                )

                Spacer(modifier = Modifier.height(8.dp))

                // ----------------------------------------------------
                // 3. AREA GAMBAR ISYARAT & AVATAR (MIDDLE)
                // ----------------------------------------------------
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    // Lingkaran Biru Muda (Tempat Ilustrasi Tangan)
                    Box(
                        modifier = Modifier
                            .size(230.dp)
                            .background(lightBlueCircle, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        // Placeholder Tempat Foto Isyarat Tangan
                        Text(
                            text = "🖐️\n[Foto Isyarat $selectedLetter]",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray,
                            textAlign = TextAlign.Center
                        )
                    }

                    // Avatar Anak (Pojok Kiri Bawah)
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .size(90.dp)
                            .background(Color(0xFFE2F7EE), CircleShape) // Placeholder Avatar
                            .border(1.dp, Color.Black, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👧", fontSize = 40.sp)
                    }

                    // Bubble Chat + Bintang Kecil
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(start = 40.dp, bottom = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, Color.Black),
                            color = Color.White
                        ) {
                            Text(
                                text = "Ayo Belajar\nhuruf baru!",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("⭐", fontSize = 16.sp)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // ----------------------------------------------------
                // 4. TOMBOL NAVIGASI (SEBELUMNYA & SELANJUTNYA)
                // ----------------------------------------------------
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    // Tombol Sebelumnya
                    OutlinedButton(
                        onClick = { },
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, Color.Black),
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                tint = Color.Black,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                "sebelumnya",
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Tombol Selanjutnya
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = purpleHeader),
                        border = BorderStroke(1.dp, Color.Black),
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "selanjutnya",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // ----------------------------------------------------
                // 5. KEYBOARD ALFABET A-Z (Menyesuaikan Ukuran Layar HP)
                // ----------------------------------------------------
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(), // Membuat tinggi otomatis menyesuaikan konten & layar HP
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, Color.Black),
                    color = Color(0xFFF8F9FA)
                ) {
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 34.dp), // Otomatis menyesuaikan jumlah kolom sesuai lebar layar HP
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        userScrollEnabled = false // Matikan scroll internal agar menyatu mulus
                    ) {
                        items(alphabetList) { letter ->
                            val isSelected = letter == selectedLetter

                            Box(
                                modifier = Modifier
                                    .aspectRatio(1f) // Menjaga tombol tetap berbentuk persegi presisi
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSelected) lightPurpleSelected else Color.White)
                                    .border(
                                        1.dp,
                                        if (isSelected) Color.Black else Color.LightGray,
                                        RoundedCornerShape(8.dp)
                                    )
                                    .clickable { selectedLetter = letter },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = letter,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (isSelected) Color.White else Color.Black
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}