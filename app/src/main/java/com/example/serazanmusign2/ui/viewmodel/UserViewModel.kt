package com.example.serazanmusign2.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.serazanmusign2.data.UserPreferences
import com.example.serazanmusign2.data.model.UserProfile
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val userPreferences = UserPreferences(application)

    // Flow profil pengguna yang otomatis terhubung ke penyimpanan lokal permanen
    val userProfile: StateFlow<UserProfile> = userPreferences.userProfileFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserProfile() // Nilai default untuk user baru
        )

    // Fungsi menambah bintang setelah main/kuis
    fun addStars(amount: Int) {
        viewModelScope.launch {
            val current = userProfile.value
            val newStars = current.totalStars + amount
            val newLevel = (newStars / 25) + 1 // Naik level tiap 25 bintang

            val updatedBadges = current.unlockedBadges.toMutableList()
            if (newStars >= 10 && !updatedBadges.contains("penjelajah_rumah")) {
                updatedBadges.add("penjelajah_rumah")
            }

            val newProfile = current.copy(
                totalStars = newStars,
                level = newLevel,
                unlockedBadges = updatedBadges
            )

            // Simpan perubahan secara permanen ke DataStore
            userPreferences.saveUserProfile(newProfile)
        }
    }

    // Tambahkan di dalam class UserViewModel

    // Fungsi untuk menyelesaikan kuis (menambah bintang & kosakata)
    fun completeQuiz(starsGained: Int = 5, wordsLearnedGained: Int = 1) {
        viewModelScope.launch {
            val current = userProfile.value
            val newStars = current.totalStars + starsGained
            val newWords = current.learnedWords + wordsLearnedGained
            val newLevel = (newStars / 25) + 1 // Naik level tiap kelipatan 25 bintang

            val updatedBadges = current.unlockedBadges.toMutableList()

            // Logika Unlocked Badges Otomatis
            if (newStars >= 10 && !updatedBadges.contains("penjelajah_rumah")) {
                updatedBadges.add("penjelajah_rumah")
            }
            if (newWords >= 5 && !updatedBadges.contains("jago_alfabet")) {
                updatedBadges.add("jago_alfabet")
            }

            val updatedProfile = current.copy(
                totalStars = newStars,
                learnedWords = newWords,
                level = newLevel,
                unlockedBadges = updatedBadges
            )

            // Simpan ke DataStore
            userPreferences.saveUserProfile(updatedProfile)
        }
    }
}