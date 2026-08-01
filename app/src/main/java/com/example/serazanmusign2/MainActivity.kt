package com.example.serazanmusign2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.serazanmusign2.navigation.Screen
import com.example.serazanmusign2.ui.*
import com.example.serazanmusign2.ui.theme.Serazanmusign2Theme
import com.example.serazanmusign2.ui.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Serazanmusign2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Single instance ViewModel agar data tersinkronisasi antar layar
    val userViewModel: UserViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route // Halaman awal aplikasi
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController, viewModel = userViewModel)
        }
        composable(Screen.Alphabet.route) {
            AlphabetScreen(navController = navController)
        }
        composable(Screen.Scan.route) {
            ScanObjectScreen(navController = navController)
        }
        composable(Screen.Map.route) {
            MapScreen(navController = navController)
        }
        composable(Screen.Quiz.route) {
            // Mengirim userViewModel ke QuizScreen
            QuizScreen(navController = navController, viewModel = userViewModel)
        }
        composable(Screen.Achievement.route) {
            // Mengirim userViewModel yang sama ke AchievementScreen
            AchievementScreen(navController = navController, viewModel = userViewModel)
        }

        // --- RUTE KUIS MAP (RUMAH CERIA, SEKOLAH SERU, TAMAN BERMAIN) ---
        composable(Screen.RumahCeriaQuiz.route) {
            RumahCeriaQuizScreen(navController = navController)
        }
        composable(Screen.SekolahSeruQuiz.route) {
            SekolahSeruQuizScreen(navController = navController)
        }
        composable(Screen.TamanBermainQuiz.route) {
            TamanBermainQuizScreen(navController = navController)
        }
    }
}