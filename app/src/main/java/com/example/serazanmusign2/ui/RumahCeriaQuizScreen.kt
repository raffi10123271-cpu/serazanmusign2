package com.example.serazanmusign2.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.example.serazanmusign2.navigation.Screen

@Composable
fun RumahCeriaQuizScreen(navController: NavController) {
    val darkTealHeader = Color(0xFF00695C)
    val lightBackground = Color(0xFFE8F5E9)

    // State dinamis menggunakan mutableIntStateOf untuk performa optimal
    var currentQuestionIndex by remember { mutableIntStateOf(1) } // Mulai dari 1
    val totalQuestions = 10
    var lives by remember { mutableIntStateOf(3) } // Nyawa awal ada 3 (❤️❤️❤️)

    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isAnswerCorrect by remember { mutableStateOf<Boolean?>(null) }
    val correctAnswer = "KURSI"

    Scaffold(
        bottomBar = {
            AppBottomNavigationBar(navController = navController, currentRoute = Screen.Quiz.route)
        },
        containerColor = lightBackground
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // 1. HEADER ATAS
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(darkTealHeader)
                    .padding(top = 16.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f))
                        .clickable { navController.popBackStack() },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.arrow),
                        contentDescription = "Kembali",
                        modifier = Modifier.size(22.dp)
                    )
                }
                Text(
                    text = "Rumah Ceria",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // 2. KONTEN UTAMA KUIS
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Baris Info Level, Progress Dinamis (1/10), dan Nyawa Dinamis (❤️❤️❤️)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Color(0xFFFFA726)),
                        color = Color.White
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("⭐", fontSize = 12.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "level 1", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        }
                    }

                    // Progress dinamis (misal: 1/10)
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFF4DB6AC),
                        modifier = Modifier.width(100.dp).height(28.dp),
                        contentColor = Color.White
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(text = "$currentQuestionIndex/$totalQuestions", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Tampilan Nyawa Dinamis berdasarkan sisa nyawa
                    val heartsText = when (lives) {
                        3 -> "❤️❤️❤️"
                        2 -> "❤️❤️🤍"
                        1 -> "❤️🤍🤍"
                        else -> "🤍🤍🤍"
                    }
                    Text(heartsText, fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Kartu Gambar Utama Isyarat Tangan
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, Color(0xFFC8E6C9)),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Image(
                            painter = painterResource(id = R.drawable.rumah_ceria),
                            contentDescription = null,
                            modifier = Modifier.size(130.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "? - ? - ? - ? - ?",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF004D40),
                    letterSpacing = 4.sp
                )
                Spacer(modifier = Modifier.height(14.dp))

                // 3. PILIHAN JAWABAN (GRID 2x2)
                val options = listOf(
                    Pair("MEJA", R.drawable.dunia_buah),
                    Pair("KURSI", R.drawable.rumah_ceria),
                    Pair("LEMARI", R.drawable.sekolah_seru),
                    Pair("PINTU", R.drawable.taman_bermain)
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuizImageOptionButton(
                            text = options[0].first,
                            imageRes = options[0].second,
                            isSelected = selectedAnswer == options[0].first,
                            modifier = Modifier.weight(1f)
                        ) {
                            selectedAnswer = options[0].first
                            val correct = (options[0].first == correctAnswer)
                            isAnswerCorrect = correct
                            if (!correct && lives > 0) lives-- // Nyawa berkurang jika salah
                        }
                        QuizImageOptionButton(
                            text = options[1].first,
                            imageRes = options[1].second,
                            isSelected = selectedAnswer == options[1].first,
                            modifier = Modifier.weight(1f)
                        ) {
                            selectedAnswer = options[1].first
                            val correct = (options[1].first == correctAnswer)
                            isAnswerCorrect = correct
                            if (!correct && lives > 0) lives--
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuizImageOptionButton(
                            text = options[2].first,
                            imageRes = options[2].second,
                            isSelected = selectedAnswer == options[2].first,
                            modifier = Modifier.weight(1f)
                        ) {
                            selectedAnswer = options[2].first
                            val correct = (options[2].first == correctAnswer)
                            isAnswerCorrect = correct
                            if (!correct && lives > 0) lives--
                        }
                        QuizImageOptionButton(
                            text = options[3].first,
                            imageRes = options[3].second,
                            isSelected = selectedAnswer == options[3].first,
                            modifier = Modifier.weight(1f)
                        ) {
                            selectedAnswer = options[3].first
                            val correct = (options[3].first == correctAnswer)
                            isAnswerCorrect = correct
                            if (!correct && lives > 0) lives--
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 4. FEEDBACK / BALASAN KARAKTER NARA
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.avatar_anak_kecil),
                        contentDescription = null,
                        modifier = Modifier.size(50.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White,
                        border = BorderStroke(1.5.dp, darkTealHeader),
                        modifier = Modifier.width(200.dp)
                    ) {
                        Text(
                            text = when (isAnswerCorrect) {
                                true -> "Hebat, Jawabanmu benar!"
                                false -> "Oops, kurang tepat nih!"
                                null -> "Pilih salah satu jawaban di atas ya!"
                            },
                            modifier = Modifier.padding(10.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = darkTealHeader
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Kotak Tombol Status Bawah
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, Color.DarkGray)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = when (isAnswerCorrect) {
                                true -> "Keren, lanjutkan soal berikutnya! 🎉"
                                false -> "Hampir benar coba sekali lagi!"
                                null -> "Ayo mulai tebak isyaratnya!"
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.DarkGray
                        )
                        Text(text = "🔄", fontSize = 16.sp)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

// Komponen Tombol Pilihan Berisi Gambar & Teks Khas
@Composable
fun QuizImageOptionButton(
    text: String,
    imageRes: Int,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) Color(0xFF00695C) else Color.LightGray),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White),
        contentPadding = PaddingValues(6.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = text,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF00695C)
            )
        }
    }
}