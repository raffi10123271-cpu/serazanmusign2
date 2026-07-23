package com.example.serazanmusign2.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Map : Screen("map_screen")
    object ScanObject : Screen("scan_object_screen")
    object Alphabet : Screen("alphabet_screen")
    object Quiz : Screen("quiz_screen")
    object Achievement : Screen("achievement_screen")
}