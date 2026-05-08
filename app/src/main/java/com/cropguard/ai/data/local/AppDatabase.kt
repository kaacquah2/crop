package com.cropguard.ai.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [DetectionEntity::class, AchievementEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun detectionDao(): DetectionDao
    abstract fun achievementDao(): AchievementDao
}
