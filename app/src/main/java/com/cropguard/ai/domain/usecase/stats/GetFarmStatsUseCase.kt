package com.cropguard.ai.domain.usecase.stats

import com.cropguard.ai.domain.repository.DetectionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

data class FarmStats(
    val totalScans: Int,
    val healthyScans: Int,
    val diseasedScans: Int,
    val healthScore: Float
)

/**
 * Calculates farm health stats over a rolling 30-day window.
 */
class GetFarmStatsUseCase @Inject constructor(
    private val repository: DetectionRepository
) {
    operator fun invoke(windowDays: Int = 30): Flow<FarmStats> {
        val thirtyDaysAgo = System.currentTimeMillis() - (windowDays * 24 * 60 * 60 * 1000L)
        
        return repository.getDetectionsSince(thirtyDaysAgo).map { list ->
            val total = list.size
            val healthy = list.count { it.isHealthy }
            val diseased = total - healthy
            val score = if (total > 0) healthy.toFloat() / total else 1.0f
            
            FarmStats(
                totalScans = total,
                healthyScans = healthy,
                diseasedScans = diseased,
                healthScore = score
            )
        }
    }
}
