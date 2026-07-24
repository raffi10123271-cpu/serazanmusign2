package com.example.serazanmusign2.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.serazanmusign2.R
import com.example.serazanmusign2.ui.viewmodel.UserViewModel

@Composable
fun AchievementScreen(
    navController: NavController,
    viewModel: UserViewModel = viewModel() // Menambahkan parameter viewModel
) {
    // Membaca state profil pengguna secara real-time
    val userState by viewModel.userProfile.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFDF5))
            .statusBarsPadding()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // 1. TOP BAR / HEADER ORANGE
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFFFFA726),
            border = BorderStroke(1.5.dp, Color(0xFFE65100))
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Kembali",
                        tint = Color.Black,
                        modifier = Modifier.size(26.dp)
                    )
                }
                Text(
                    text = "Pencapaian",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 2. HERO BARIS ATAS (PIALA + STATS LEVEL & BINTANG DINAMIS)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.icon_piala),
                contentDescription = "Piala",
                modifier = Modifier.size(130.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.End
            ) {
                // Card Level Saat Ini
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    shadowElevation = 2.dp,
                    modifier = Modifier.width(135.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Level Saat Ini",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.icon_bintang),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${userState.level}",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFFEF6C00)
                            )
                        }
                    }
                }

                // Card Total Bintang
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    shadowElevation = 2.dp,
                    modifier = Modifier.width(135.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Total Bintang",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.icon_bintang),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${userState.totalStars}",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFF00897B)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. STATS KECIL (MINGGU INI & KOSAKATA DIPELAJARI DINAMIS)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.icon_kalender),
                        contentDescription = null,
                        modifier = Modifier.size(70.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text("Minggu Ini", fontSize = 15.sp, color = Color.Gray)
                        Text("${userState.streakDays} hari", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1976D2))
                    }
                }
            }

            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.icon_buku),
                        contentDescription = null,
                        modifier = Modifier.size(70.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text("Kosakata Dipelajari", fontSize = 15.sp, color = Color.Gray)
                        Text("${userState.learnedWords} kata", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF00796B))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 4. JUDUL JELAJAHI KOTA ISYARAT
        Text(
            text = "Jelajahi Kota Isyarat",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4FC3F7),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 5. GRID LENCANA (STATUS TERKUNCI/BUKA DINAMIS)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BadgeCard(
                    iconRes = R.drawable.icon_rumah,
                    title = "Penjelajah\nRumah",
                    isUnlocked = userState.unlockedBadges.contains("penjelajah_rumah"),
                    modifier = Modifier.weight(1f)
                )
                BadgeCard(
                    iconRes = R.drawable.icon_alphabet,
                    title = "Jago\nAlfabet",
                    isUnlocked = userState.unlockedBadges.contains("jago_alfabet"),
                    modifier = Modifier.weight(1f)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BadgeCard(
                    iconRes = R.drawable.icon_mendali,
                    title = "Tebak\nIsyarat",
                    isUnlocked = userState.unlockedBadges.contains("tebak_isyarat"),
                    modifier = Modifier.weight(1f)
                )
                BadgeCard(
                    iconRes = R.drawable.icon_tanggal,
                    title = "Belajar 3 Hari\nBerturut-turut",
                    isUnlocked = userState.unlockedBadges.contains("streak_3_hari"),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 6. CARD PETI HADIAH & PROGRESS BINTANG DINAMIS
        val starsNeeded = (userState.targetStarsForChest - userState.totalStars).coerceAtLeast(0)
        val progressFraction = if (userState.targetStarsForChest > 0) {
            (userState.totalStars.toFloat() / userState.targetStarsForChest).coerceIn(0f, 1f)
        } else 0f

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            shadowElevation = 2.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (starsNeeded > 0)
                            "Kumpulkan $starsNeeded bintang lagi untuk membuka Peti Hadiah!"
                        else "Peti Hadiah Siap Dibuka! 🎉",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(22.dp)
                            .background(Color(0xFFE0E0E0), RoundedCornerShape(11.dp)),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction = if (progressFraction == 0f) 0.05f else progressFraction)
                                .fillMaxHeight()
                                .background(Color(0xFFFFA726), RoundedCornerShape(11.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${userState.totalStars}/${userState.targetStarsForChest}",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Image(
                    painter = painterResource(id = R.drawable.icon_hartakarun),
                    contentDescription = "Peti Hadiah",
                    modifier = Modifier.size(65.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 7. AVATAR & BUBBLE CHAT
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.BottomStart
        ) {
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Start
            ) {
                Image(
                    painter = painterResource(id = R.drawable.avatar_anak_kecil_bintang),
                    contentDescription = "Avatar",
                    modifier = Modifier.size(150.dp)
                )

                Box(
                    modifier = Modifier
                        .offset(x = (-15).dp, y = (-20).dp)
                        .size(width = 140.dp, height = 75.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.teks_box_awan_kosong),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(scaleX = -1f)
                    )
                    Text(
                        text = "Kamu hebat!\nTerus belajar,\nPetualangan\nbelum selesai",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        textAlign = TextAlign.Center,
                        lineHeight = 11.sp,
                        modifier = Modifier.padding(bottom = 6.dp, start = 8.dp)
                    )
                }
            }
        }
    }
}

// Sub-component Card Lencana
@Composable
fun BadgeCard(
    iconRes: Int,
    title: String,
    isUnlocked: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.height(72.dp),
        shape = RoundedCornerShape(16.dp),
        color = if (isUnlocked) Color.White else Color(0xFFF2F2F2),
        shadowElevation = if (isUnlocked) 2.dp else 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(44.dp),
                alpha = if (isUnlocked) 1.0f else 0.35f
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = if (isUnlocked) Color.DarkGray else Color.Gray,
                lineHeight = 13.sp
            )
        }
    }
}