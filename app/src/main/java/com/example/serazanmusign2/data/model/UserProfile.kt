package com.example.serazanmusign2.data.model

data class UserProfile(
    val level: Int = 1,
    val totalStars: Int = 0,
    val streakDays: Int = 0,
    val learnedWords: Int = 0,
    val targetStarsForChest: Int = 50,
    val unlockedBadges: List<String> = emptyList() // User baru mulai dengan 0 lencana
)