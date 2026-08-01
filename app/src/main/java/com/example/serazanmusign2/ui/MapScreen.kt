package com.example.serazanmusign2.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.serazanmusign2.navigation.Screen // <-- Pastikan baris ini ada

@Composable
fun MapScreen(
    navController: NavController
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_kota_isyarat),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                AppBottomNavigationBar(navController = navController, currentRoute = Screen.Map.route)
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = paddingValues.calculateBottomPadding())
            ) {
                // Header Atas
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

                // Avatar Anak Kecil
                Box(
                    modifier = Modifier
                        .offset(x = 24.dp, y = 90.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.avatar_anak_kecil),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp)
                    )
                }

                // 1. Rumah Ceria
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 130.dp, end = 40.dp)
                ) {
                    MapLocationItem(imageRes = R.drawable.rumah_ceria) {
                        navController.navigate(Screen.RumahCeriaQuiz.route)
                    }
                }

                // 2. Sekolah Seru
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 30.dp, bottom = 40.dp)
                ) {
                    MapLocationItem(imageRes = R.drawable.sekolah_seru) {
                        navController.navigate(Screen.SekolahSeruQuiz.route)
                    }
                }

                // 3. Taman Bermain
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 30.dp, top = 60.dp)
                ) {
                    MapLocationItem(imageRes = R.drawable.taman_bermain) {
                        navController.navigate(Screen.TamanBermainQuiz.route)
                    }
                }
            }
        }
    }
}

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