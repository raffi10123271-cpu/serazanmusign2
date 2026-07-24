package com.example.serazanmusign2.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer // 👈 PENTING: Import untuk membalik (flip) gambar
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.serazanmusign2.R

@Composable
fun AlphabetScreen(navController: NavController) {
    var selectedLetter by remember { mutableStateOf("D") }
    val alphabetList = ('A'..'Z').map { it.toString() }

    val primaryPurple = Color(0xFF8C62FF)
    val lightPurpleSelected = Color(0xFFA582FF)
    val lightBlueCircle = Color(0xFFE8F6FA)

    Scaffold(
        topBar = {
            Surface(color = primaryPurple) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Belajar Alfabet Isyarat",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // 1. HEADER INDIKATOR PROGRESS
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, Color.Black),
                    color = Color.White
                ) {
                    Text(
                        text = "${alphabetList.indexOf(selectedLetter) + 1} dari 26 Huruf",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(0.9f)
                ) {
                    val progressVal = (alphabetList.indexOf(selectedLetter) + 1) / 26f
                    LinearProgressIndicator(
                        progress = { progressVal },
                        modifier = Modifier
                            .weight(1f)
                            .height(10.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, Color.Black, RoundedCornerShape(10.dp)),
                        color = primaryPurple,
                        trackColor = Color.White
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Star",
                        tint = Color(0xFFFFC107),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // 2. JUDUL HURUF
            Text(
                text = "Huruf $selectedLetter",
                fontSize = 32.sp,
                fontWeight = FontWeight.Black,
                color = primaryPurple
            )

            // 3. AREA GAMBAR ISYARAT & BUBBLE CHAT
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f), // Valid dipanggil di sini karena berada langsung di dalam Column
                contentAlignment = Alignment.Center
            ) {
                // Lingkaran Biru Utama
                Box(
                    modifier = Modifier
                        .size(220.dp)
                        .background(lightBlueCircle, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🖐️\n[Foto Isyarat $selectedLetter]",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }

                // Row Gabungan Avatar + Bubble Chat
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .offset(x = (-10).dp, y = 15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // 1. Gambar Avatar
                    Image(
                        painter = painterResource(id = R.drawable.avatar_anak_kecil),
                        contentDescription = "Avatar",
                        modifier = Modifier.size(110.dp)
                    )

                    // 2. Bubble Chat Awan (Dibalik Horizontal)
                    Box(
                        modifier = Modifier
                            .offset(x = (-15).dp, y = (-15).dp)
                            .size(width = 140.dp, height = 85.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.teks_box_awan_kosong),
                            contentDescription = "Bubble Awan",
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer(scaleX = -1f) // 👈 Membalik ekor awan ke kiri
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(bottom = 8.dp, start = 8.dp)
                        ) {
                            Text(
                                text = "Ayo Belajar\nhuruf baru!",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                textAlign = TextAlign.Center,
                                lineHeight = 13.sp
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "⭐",
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            // 4. TOMBOL NAVIGASI
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val currentIndex = alphabetList.indexOf(selectedLetter)

                Button(
                    onClick = {
                        if (currentIndex > 0) selectedLetter = alphabetList[currentIndex - 1]
                    },
                    enabled = currentIndex > 0,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        disabledContainerColor = Color(0xFFF0F0F0)
                    ),
                    border = BorderStroke(1.5.dp, if (currentIndex > 0) Color.Black else Color.LightGray),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = if (currentIndex > 0) Color.Black else Color.Gray,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "sebelumnya",
                            color = if (currentIndex > 0) Color.Black else Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Button(
                    onClick = {
                        if (currentIndex < alphabetList.size - 1) selectedLetter = alphabetList[currentIndex + 1]
                    },
                    enabled = currentIndex < alphabetList.size - 1,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primaryPurple,
                        disabledContainerColor = Color.LightGray
                    ),
                    border = BorderStroke(1.5.dp, Color.Black),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "selanjutnya",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // 5. KEYBOARD ALFABET
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.5.dp, Color.Black),
                color = Color(0xFFF8F9FA)
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 34.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    userScrollEnabled = false
                ) {
                    items(alphabetList) { letter ->
                        val isSelected = letter == selectedLetter

                        Box(
                            modifier = Modifier
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isSelected) lightPurpleSelected else Color.White)
                                .border(
                                    1.dp,
                                    if (isSelected) Color.Black else Color.LightGray,
                                    RoundedCornerShape(10.dp)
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