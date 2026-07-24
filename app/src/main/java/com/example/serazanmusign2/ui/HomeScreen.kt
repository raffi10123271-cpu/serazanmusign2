package com.example.serazanmusign2.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.serazanmusign2.R
import com.example.serazanmusign2.navigation.Screen
import com.example.serazanmusign2.ui.viewmodel.UserViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: UserViewModel = viewModel()
) {
    val userState by viewModel.userProfile.collectAsState()
    val scrollState = rememberScrollState()

    Scaffold(
        bottomBar = {
            // Memanggil Bottom Navigation Bar Kustom
            AppBottomNavigationBar(navController = navController, currentRoute = Screen.Home.route)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE8F5E9))
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. HEADER (AVATAR NARA & PROFIL)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.avatar_anak_kecil),
                        contentDescription = "Profil",
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Halo, Nara!",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF00897B)
                    )
                }

                IconButton(onClick = { }) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifikasi",
                        tint = Color(0xFF00897B),
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 2. STATS BAR (LEVEL, BINTANG, STREAK)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White
                ) {
                    Column(
                        modifier = Modifier.padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Level", fontSize = 11.sp, color = Color.Gray)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.icon_bintang),
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${userState.level}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFFA726)
                            )
                        }
                    }
                }

                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White
                ) {
                    Column(
                        modifier = Modifier.padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Bintang", fontSize = 11.sp, color = Color.Gray)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.icon_bintang),
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${userState.totalStars}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFFA726)
                            )
                        }
                    }
                }

                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White
                ) {
                    Column(
                        modifier = Modifier.padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Streak", fontSize = 11.sp, color = Color.Gray)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🔥", fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = "${userState.streakDays} Hari",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 3. BANNER PETUALANGAN HARI INI
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = Color(0xFF80CBC4)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.avatar_anak_kecil),
                        contentDescription = null,
                        modifier = Modifier.size(120.dp)
                    )

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Petualangan\nHari Ini!",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF004D40),
                            lineHeight = 18.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Temukan 3 benda di rumah dan pelajari isyaratnya",
                            fontSize = 9.sp,
                            color = Color(0xFF004D40),
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = { navController.navigate(Screen.Quiz.route) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)),
                            shape = RoundedCornerShape(16.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "MULAI PETUALANGAN ➔",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 4. MISI HARI INI
            Text(
                text = "Misi Hari Ini",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF00695C),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color.White
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HomeMissionBar(
                        title = "Pindai 2 benda di rumah",
                        currentProgress = 0,
                        maxProgress = 2
                    )
                    HomeMissionBar(
                        title = "Pelajari 1 huruf baru",
                        currentProgress = if (userState.learnedWords > 0) 1 else 0,
                        maxProgress = 1
                    )
                    HomeMissionBar(
                        title = "Menangkan 1 Permainan",
                        currentProgress = if (userState.totalStars > 0) 1 else 0,
                        maxProgress = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 5. JELAJAHI KOTA ISYARAT
            Text(
                text = "Jelajahi Kota Isyarat",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF00695C),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    ImageCardItem(
                        imageRes = R.drawable.rumah_ceria,
                        onClick = { navController.navigate(Screen.Map.route) }
                    )
                }
                item {
                    ImageCardItem(
                        imageRes = R.drawable.sekolah_seru,
                        onClick = { navController.navigate(Screen.Map.route) }
                    )
                }
                item {
                    ImageCardItem(
                        imageRes = R.drawable.taman_bermain,
                        onClick = { navController.navigate(Screen.Map.route) }
                    )
                }
                item {
                    ImageCardItem(
                        imageRes = R.drawable.dunia_buah,
                        onClick = { navController.navigate(Screen.Map.route) }
                    )
                }
                item {
                    ImageCardItem(
                        imageRes = R.drawable.dunia_hewan,
                        onClick = { navController.navigate(Screen.Map.route) }
                    )
                }
            }

            // Margin ekstra di bagian paling bawah
            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}

// Sub-component Misi
@Composable
fun HomeMissionBar(title: String, currentProgress: Int, maxProgress: Int) {
    val isCompleted = currentProgress >= maxProgress
    val progressFraction = (currentProgress.toFloat() / maxProgress.toFloat()).coerceIn(0f, 1f)

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .background(
                            if (isCompleted) Color(0xFF00A86B) else Color.LightGray,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (isCompleted) {
                        Text("✓", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )
            }
            Text(
                text = "$currentProgress/$maxProgress",
                fontSize = 11.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .background(Color(0xFFE0E0E0), RoundedCornerShape(3.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction = progressFraction)
                    .fillMaxHeight()
                    .background(Color(0xFF00A86B), RoundedCornerShape(3.dp))
            )
        }
    }
}

// Sub-component Card Gambar Kota Isyarat
@Composable
fun ImageCardItem(
    imageRes: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Image(
        painter = painterResource(id = imageRes),
        contentDescription = null,
        modifier = modifier
            .width(110.dp)
            .aspectRatio(0.72f)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        contentScale = ContentScale.Fit
    )
}

// Bottom Navigation Bar Kustom
@Composable
fun AppBottomNavigationBar(
    navController: NavController,
    currentRoute: String?
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        contentAlignment = Alignment.BottomCenter
    ) {
        // 1. KONTAINER BOTTOM BAR PUTIH DENGAN ROUNDED CORNER ATAS
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
            color = Color.White,
            shadowElevation = 10.dp
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Tab 1: Beranda
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            if (currentRoute != Screen.Home.route) {
                                navController.navigate(Screen.Home.route)
                            }
                        }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.beranda),
                        contentDescription = "Beranda",
                        modifier = Modifier.height(50.dp)
                    )
                }

                // Tab 2: Belajar -> Mengarah ke QuizScreen
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            if (currentRoute != Screen.Quiz.route) {
                                navController.navigate(Screen.Quiz.route)
                            }
                        }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.belajar),
                        contentDescription = "Belajar",
                        modifier = Modifier.height(40.dp)
                    )
                }

                // Spacing Kosong di Tengah
                Spacer(modifier = Modifier.weight(1.2f))

                // Tab 4: Permainan -> DIUBAH KE PETA KOTA ISYARAT (Screen.Map.route)
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            if (currentRoute != Screen.Map.route) {
                                navController.navigate(Screen.Map.route)
                            }
                        }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.permainan),
                        contentDescription = "Permainan",
                        modifier = Modifier.height(50.dp)
                    )
                }

                // Tab 5: Profil
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            if (currentRoute != Screen.Achievement.route) {
                                navController.navigate(Screen.Achievement.route)
                            }
                        }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.avatar_anak_kecil),
                        contentDescription = "Profil",
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                    )
                }
            }
        }

        // 2. TOMBOL PINDAI AR
        Box(
            modifier = Modifier
                .offset(y = (-16).dp)
                .size(76.dp)
                .clip(CircleShape)
                .clickable {
                    navController.navigate(Screen.Scan.route)
                },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.pindai),
                contentDescription = "Pindai AR",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}