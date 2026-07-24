package com.example.serazanmusign2.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.serazanmusign2.data.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Inisialisasi DataStore
private val Context.dataStore by preferencesDataStore(name = "user_settings")

class UserPreferences(private val context: Context) {

    companion object {
        val KEY_LEVEL = intPreferencesKey("user_level")
        val KEY_TOTAL_STARS = intPreferencesKey("total_stars")
        val KEY_STREAK_DAYS = intPreferencesKey("streak_days")
        val KEY_LEARNED_WORDS = intPreferencesKey("learned_words")
        val KEY_UNLOCKED_BADGES = stringSetPreferencesKey("unlocked_badges")
    }

    // Membaca Profil Pengguna secara Real-time dari Penyimpanan HP
    val userProfileFlow: Flow<UserProfile> = context.dataStore.data.map { prefs ->
        UserProfile(
            level = prefs[KEY_LEVEL] ?: 1,
            totalStars = prefs[KEY_TOTAL_STARS] ?: 0,
            streakDays = prefs[KEY_STREAK_DAYS] ?: 0,
            learnedWords = prefs[KEY_LEARNED_WORDS] ?: 0,
            unlockedBadges = prefs[KEY_UNLOCKED_BADGES]?.toList() ?: emptyList()
        )
    }

    // Menyimpan Perubahan Data Profil ke HP
    suspend fun saveUserProfile(profile: UserProfile) {
        context.dataStore.edit { prefs ->
            prefs[KEY_LEVEL] = profile.level
            prefs[KEY_TOTAL_STARS] = profile.totalStars
            prefs[KEY_STREAK_DAYS] = profile.streakDays
            prefs[KEY_LEARNED_WORDS] = profile.learnedWords
            prefs[KEY_UNLOCKED_BADGES] = profile.unlockedBadges.toSet()
        }
    }
}