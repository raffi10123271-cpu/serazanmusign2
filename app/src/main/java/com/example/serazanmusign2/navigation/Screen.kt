package com.example.serazanmusign2.navigation

sealed class Screen(val route: String) {
    object Home : Screen(route = "home_screen")
    object Map : Screen(route = "map_screen")
    object Alphabet : Screen(route = "alphabet_screen")
    object Scan : Screen(route = "scan_screen")
    object Quiz : Screen(route = "quiz_screen")
    object Achievement : Screen(route = "achievement_screen")

    // --- RUTE KUIS MAP ---
    object RumahCeriaQuiz : Screen(route = "rumah_ceria_quiz")
    object SekolahSeruQuiz : Screen(route = "sekolah_seru_quiz")
    object TamanBermainQuiz : Screen(route = "taman_bermain_quiz")
}