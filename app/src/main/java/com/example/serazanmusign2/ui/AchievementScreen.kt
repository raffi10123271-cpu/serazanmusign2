package com.example.serazanmusign2.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.serazanmusign2.ui.theme.*

@Composable
fun AchievementScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().background(OrangeAccent).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Text("⬅️", color = Color.White) }
            Text("Pencapaian", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text("🏆", fontSize = 80.sp)
        Text("Total Bintang: 75 ⭐", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Lencana Terbuka", fontWeight = FontWeight.Bold, color = TextDark)
                Spacer(modifier = Modifier.height(10.dp))
                Text("🏠 Penjelajah Rumah  |  🔤 Jago Alfabet")
            }
        }
    }
}