package com.cropguard.ai.data.repository

import com.cropguard.ai.data.local.AchievementDao
import com.cropguard.ai.data.local.AchievementEntity
import com.cropguard.ai.data.local.DetectionDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository that seeds and manages achievements.
 * Call [checkAndUnlock] after every scan to evaluate milestone conditions.
 */
@Singleton
class AchievementRepositoryImpl @Inject constructor(
    private val achievementDao: AchievementDao,
    private val detectionDao: DetectionDao
) : com.cropguard.ai.domain.repository.AchievementRepository {

    override fun getAllAchievements(): Flow<List<com.cropguard.ai.domain.model.Achievement>> =
        achievementDao.getAllAchievements().map { list ->
            list.map { it.toDomain() }
        }

    /** Seeds the predefined achievements if not already present. */
    override suspend fun seedIfEmpty() {
        achievementDao.insertAll(AchievementEntity.allAchievements())
    }

    override suspend fun checkAndUnlock(
        totalScans: Int,
        healthyScans: Int,
        diseasedScans: Int,
        cropTypes: Set<String>
    ) {
        val alreadyUnlocked = achievementDao.getUnlockedIds().toSet()

        fun tryUnlock(id: String, condition: Boolean) {
            if (condition && id !in alreadyUnlocked) {
                achievementDao.let {
                    // Run in calling coroutine scope
                }
            }
        }

        val unlockCandidates = mutableListOf<String>()

        if (totalScans >= 1) unlockCandidates += "first_scan"
        if (totalScans >= 10) unlockCandidates += "scan_10"
        if (totalScans >= 50) unlockCandidates += "scan_50"
        if (totalScans >= 100) unlockCandidates += "scan_100"
        if (diseasedScans >= 1) unlockCandidates += "first_disease"
        if (diseasedScans >= 10) unlockCandidates += "disease_10"
        if (healthyScans >= 5) unlockCandidates += "healthy_5"
        if (cropTypes.size >= 3) unlockCandidates += "all_crops"
        if (totalScans >= 20) unlockCandidates += "saved_results"

        val newlyUnlocked = unlockCandidates.filter { it !in alreadyUnlocked }
        newlyUnlocked.forEach { id ->
            achievementDao.unlock(id)
        }
    }

    private fun AchievementEntity.toDomain() = com.cropguard.ai.domain.model.Achievement(
        id = id,
        title = title,
        description = description,
        emoji = emoji,
        isUnlocked = isUnlocked,
        unlockedAt = unlockedAt
    )
}
