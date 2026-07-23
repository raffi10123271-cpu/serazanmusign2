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
fun QuizScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().background(GreenPrimary).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) { Text("⬅️", color = Color.White) }
            Text("Tebak Isyaratnya", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth().height(220.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("✊ ✋ 👊", fontSize = 50.sp) // Ilustrasi Soal
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Option Buttons Grid
        val options = listOf("MEJA", "KURSI", "LEMARI", "PINTU")
        Column {
            options.chunked(2).forEach { rowOptions ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    rowOptions.forEach { option ->
                        Button(
                            onClick = { },
                            modifier = Modifier.weight(1f).padding(6.dp).height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Text(option, color = TextDark, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}