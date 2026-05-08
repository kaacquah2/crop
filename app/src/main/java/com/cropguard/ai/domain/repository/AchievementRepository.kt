package com.cropguard.ai.domain.repository

import com.cropguard.ai.domain.model.Achievement
import kotlinx.coroutines.flow.Flow

interface AchievementRepository {
    fun getAllAchievements(): Flow<List<Achievement>>
    suspend fun seedIfEmpty()
    suspend fun checkAndUnlock(
        totalScans: Int,
        healthyScans: Int,
        diseasedScans: Int,
        cropTypes: Set<String>
    )
}
