package com.example.serazanmusign2.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.example.serazanmusign2.ui.theme.*
import com.example.serazanmusign2.ui.viewmodel.UserViewModel

// Data Class untuk Opsi Jawaban
data class QuizOptionItem(
    val label: String,
    val imageRes: Int,
    val borderColor: Color,
    val textColor: Color
)

@Composable
fun QuizScreen(
    navController: NavController,
    viewModel: UserViewModel = viewModel()
) {
    // Membaca status profil pengguna secara real-time
    val userProfile by viewModel.userProfile.collectAsState()

    // 🛠️ STATE INDEKS SOAL & TOTAL SOAL (Dimulai dari 0)
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    val totalQuestions = 10

    // 🛠️ PAKSA RESET KE SOAL 1 (1/10) TIAP KALI SCREEN INI DIBUKA
    LaunchedEffect(Unit) {
        currentQuestionIndex = 0
    }

    // Kunci jawaban benar untuk pertanyaan saat ini
    val correctAnswer = "MEJA"

    // Daftar opsi jawaban sesuai mockup
    val options = listOf(
        QuizOptionItem("MEJA", R.drawable.permainan, Color(0xFF64B5F6), Color(0xFF1976D2)),
        QuizOptionItem("KURSI", R.drawable.permainan, Color(0xFF81C784), Color(0xFF388E3C)),
        QuizOptionItem("LEMARI", R.drawable.permainan, Color(0xFFFFB74D), Color(0xFFF57C00)),
        QuizOptionItem("PINTU", R.drawable.permainan, Color(0xFFBA68C8), Color(0xFF7B1FA2))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        // 1. TOP BAR / HEADER HIJAU
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            color = GreenPrimary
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
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Text(
                    text = "Tebak Isyaratnya",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // 2. STATS BAR (LEVEL DINAMIS, PROGRESS DINAMIS, NYAWA)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Badges Level Dinamis dari ViewModel
            Surface(
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.5.dp, Color.Black),
                color = Color.White
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFC107),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "level ${userProfile.level}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = TextDark
                    )
                }
            }

            // 🛠️ PROGRESS DINAMIS (Akan Tampil "1/10" di Awal Permainan)
            Surface(
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.5.dp, Color.Black),
                color = GreenPrimary
            ) {
                Text(
                    text = "${currentQuestionIndex + 1}/$totalQuestions",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 4.dp)
                )
            }

            // Lives / Heart
            Row {
                Text("❤️", fontSize = 18.sp)
                Text("❤️", fontSize = 18.sp)
                Text("🤍", fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // 3. GAMBAR ISYARAT UTAMA
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .aspectRatio(1f),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.5.dp, Color.Black),
            color = Color.White
        ) {
            Box(contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(id = R.drawable.rumah_ceria),
                    contentDescription = "Gambar Soal Isyarat",
                    modifier = Modifier.fillMaxSize(0.75f)
                )
            }
        }

        // 4. TEKS PETUNJUK (? - ? - ?)
        Text(
            text = "? - ? - ? - ? - ?",
            fontSize = 22.sp,
            fontWeight = FontWeight.Black,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 2.dp)
        )

        // 5. GRID PILIHAN JAWABAN (2x2 CARD WITH ONCLICK HANDLER)
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                QuizOptionCard(
                    option = options[0],
                    modifier = Modifier.weight(1f),
                    onClick = {
                        if (options[0].label == correctAnswer) {
                            viewModel.completeQuiz(starsGained = 5, wordsLearnedGained = 1)
                            // Lanjut ke soal berikutnya jika belum soal terakhir
                            if (currentQuestionIndex < totalQuestions - 1) {
                                currentQuestionIndex++
                            }
                        }
                    }
                )
                QuizOptionCard(
                    option = options[1],
                    modifier = Modifier.weight(1f),
                    onClick = { /* Aksi jika opsi salah */ }
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                QuizOptionCard(
                    option = options[2],
                    modifier = Modifier.weight(1f),
                    onClick = { /* Aksi jika opsi salah */ }
                )
                QuizOptionCard(
                    option = options[3],
                    modifier = Modifier.weight(1f),
                    onClick = { /* Aksi jika opsi salah */ }
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // 6. AVATAR + BUBBLE CHAT SELEBRASI
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            contentAlignment = Alignment.BottomStart
        ) {
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Start
            ) {
                Image(
                    painter = painterResource(id = R.drawable.avatar_anak_kecil_bahagia),
                    contentDescription = "Avatar Feedback",
                    modifier = Modifier.size(115.dp)
                )

                Box(
                    modifier = Modifier
                        .offset(x = (-18).dp, y = (-25).dp)
                        .size(width = 135.dp, height = 70.dp),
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
                        text = "Hebat,\nJawabanmu\nbenar!",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenPrimary,
                        textAlign = TextAlign.Center,
                        lineHeight = 12.sp,
                        modifier = Modifier.padding(bottom = 6.dp, start = 8.dp)
                    )
                }
            }
        }

        // 7. TOMBOL RESTART / ULANG DI BAWAH
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .clickable {
                    // Reset soal kembali ke 1/10
                    currentQuestionIndex = 0
                },
            shape = RoundedCornerShape(22.dp),
            border = BorderStroke(1.5.dp, Color.Black),
            color = Color.White
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Hampir benar coba sekali lagi!",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Refresh",
                    tint = TextDark,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

// Sub-component Kartu Opsi Jawaban dengan Handler Klik
@Composable
fun QuizOptionCard(
    option: QuizOptionItem,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Surface(
        modifier = modifier
            .height(95.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, option.borderColor),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(id = option.imageRes),
                contentDescription = option.label,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = option.label,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                color = option.textColor
            )
        }
    }
}