package com.cropguard.ai.domain.repository

import com.cropguard.ai.domain.model.DetectionResult
import kotlinx.coroutines.flow.Flow

interface DetectionRepository {
    suspend fun save(result: DetectionResult): Long
    fun getAll(userId: String, fallbackId: String): Flow<List<DetectionResult>>
    fun getDiseased(userId: String, fallbackId: String): Flow<List<DetectionResult>>
    fun getHealthy(userId: String, fallbackId: String): Flow<List<DetectionResult>>
    fun getRecent(userId: String, fallbackId: String): Flow<List<DetectionResult>>
    fun getDetectionsSince(userId: String, fallbackId: String, timestamp: Long): Flow<List<DetectionResult>>
    suspend fun getById(id: Int): DetectionResult?
    suspend fun getStatsSummary(userId: String, fallbackId: String): Triple<Int, Int, Set<String>>
    suspend fun clearAll()
}
