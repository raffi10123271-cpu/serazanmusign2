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
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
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
fun HomeScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Scaffold(
        bottomBar = { CustomBottomNavigation(navController) },
        containerColor = Color(0xFFE8F8F5) // Soft Mint Background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            // --- TOP HEADER ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Profile",
                        tint = Color(0xFF2C3E50),
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Halo, Nara!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF00A884)
                    )
                }
                IconButton(onClick = { }) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notification",
                        tint = Color(0xFF00A884),
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- STATS CARDS ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatCard(title = "Level", value = "3", isStar = true)
                StatCard(title = "Bintang", value = "75", isStar = true)
                StatCard(title = "Streak", value = "5 Hari", isFire = true)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- BANNER PETUALANGAN ---
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFA2E8DD)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Petualangan Hari Ini!",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF006654)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Temukan 3 benda di rumah dan pelajari isyaratnya",
                        fontSize = 14.sp,
                        color = Color(0xFF004D3F)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { navController.navigate(Screen.ScanObject.route) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF39C12)),
                        shape = RoundedCornerShape(25.dp),
                        modifier = Modifier.fillMaxWidth(0.85f)
                    ) {
                        Text(
                            text = "MULAI PETUALANGAN ➔",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- MISI HARI INI ---
            Text(
                text = "Misi Hari Ini",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF52B799)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    MissionItem("Pindai 2 benda di rumah", "2/2", 1.0f)
                    HorizontalDivider(color = Color(0xFFF0F0F0), thickness = 1.dp)
                    MissionItem("Pelajari 1 huruf baru", "1/1", 1.0f)
                    HorizontalDivider(color = Color(0xFFF0F0F0), thickness = 1.dp)
                    MissionItem("Menangkan 1 Permainan", "0/1", 0.0f)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- JELAJAHI KOTA ISYARAT ---
            Text(
                text = "Jelajahi Kota Isyarat",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF52B799)
            )
            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    CityCard(
                        imageRes = R.drawable.rumah_ceria,
                        onClick = { navController.navigate(Screen.Map.route) }
                    )
                }
                item {
                    CityCard(
                        imageRes = R.drawable.sekolah_seru,
                        onClick = { navController.navigate(Screen.Map.route) }
                    )
                }
                item {
                    CityCard(
                        imageRes = R.drawable.taman_bermain,
                        onClick = { navController.navigate(Screen.Map.route) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun StatCard(title: String, value: String, isStar: Boolean = false, isFire: Boolean = false) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .width(105.dp)
            .height(65.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = title, fontSize = 12.sp, color = Color(0xFF52B799), fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (isStar) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFC107),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                }
                Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF2C3E50))
            }
        }
    }
}

@Composable
fun MissionItem(title: String, progressText: String, progressRatio: Float) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = if (progressRatio >= 1.0f) Color(0xFF00A884) else Color.LightGray,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2C3E50))
                Text(text = progressText, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            }
            Spacer(modifier = Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = { progressRatio },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = Color(0xFF00A884),
                trackColor = Color(0xFFE0E0E0)
            )
        }
    }
}

@Composable
fun CityCard(imageRes: Int, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .width(130.dp)
            .height(180.dp)
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun CustomBottomNavigation(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(Color.Transparent),
        contentAlignment = Alignment.BottomCenter
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Beranda
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { navController.navigate(Screen.Home.route) }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.beranda),
                        contentDescription = "Beranda",
                        modifier = Modifier.size(28.dp)
                    )
                }

                // Belajar
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { navController.navigate(Screen.Alphabet.route) }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.belajar),
                        contentDescription = "Belajar",
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.width(50.dp)) // Space for Floating Button

                // Permainan
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { navController.navigate(Screen.Quiz.route) }
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.permainan),
                        contentDescription = "Permainan",
                        modifier = Modifier.size(28.dp)
                    )
                }

                // Profil
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { navController.navigate(Screen.Achievement.route) }
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Profil",
                        tint = Color.Gray,
                        modifier = Modifier.size(28.dp)
                    )
                    Text(text = "Profil", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }

        // Floating Camera/AR Button
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-10).dp)
                .size(68.dp)
                .clickable { navController.navigate(Screen.ScanObject.route) },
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