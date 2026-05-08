package com.cropguard.ai.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for storing farmer achievements/badges.
 * All achievements are pre-defined; only [isUnlocked] and [unlockedAt] change.
 */
@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val emoji: String,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long? = null
) {
    companion object {
        /** Returns the full list of predefined achievements seeded on first run. */
        fun allAchievements(): List<AchievementEntity> = listOf(
            AchievementEntity(
                id = "first_scan",
                title = "First Scan",
                description = "Complete your very first crop scan.",
                emoji = "🌱"
            ),
            AchievementEntity(
                id = "scan_10",
                title = "Dedicated Farmer",
                description = "Complete 10 crop scans.",
                emoji = "🔟"
            ),
            AchievementEntity(
                id = "scan_50",
                title = "Field Expert",
                description = "Complete 50 crop scans.",
                emoji = "🏅"
            ),
            AchievementEntity(
                id = "scan_100",
                title = "Master Agronomist",
                description = "Complete 100 crop scans.",
                emoji = "🏆"
            ),
            AchievementEntity(
                id = "first_disease",
                title = "Disease Hunter",
                description = "Detect your first crop disease.",
                emoji = "🔬"
            ),
            AchievementEntity(
                id = "disease_10",
                title = "Vigilant Guardian",
                description = "Detect 10 different disease instances.",
                emoji = "🦺"
            ),
            AchievementEntity(
                id = "healthy_5",
                title = "Green Thumb",
                description = "Scan 5 healthy leaves in a row.",
                emoji = "🌿"
            ),
            AchievementEntity(
                id = "healthy_streak_7",
                title = "7-Day Healthy Streak",
                description = "Keep your crops healthy for 7 days of scanning.",
                emoji = "🔥"
            ),
            AchievementEntity(
                id = "all_crops",
                title = "Crop Collector",
                description = "Scan at least 3 different crop types.",
                emoji = "🌽"
            ),
            AchievementEntity(
                id = "saved_results",
                title = "Record Keeper",
                description = "Save 20 scan results to your history.",
                emoji = "📋"
            )
        )
    }
}
