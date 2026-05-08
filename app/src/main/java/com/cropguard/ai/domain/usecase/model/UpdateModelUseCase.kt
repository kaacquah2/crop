package com.cropguard.ai.domain.usecase.model

import com.cropguard.ai.domain.repository.DownloadStatus
import com.cropguard.ai.domain.repository.ModelConfigRepository
import com.cropguard.ai.domain.repository.ModelRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

/**
 * Checks for model updates and manages the OTA download process.
 */
class UpdateModelUseCase @Inject constructor(
    private val modelConfigRepository: ModelConfigRepository,
    private val modelRepository: ModelRepository
) {
    suspend operator fun invoke(): Flow<DownloadStatus> {
        modelConfigRepository.refresh()
        val latestVersion = modelConfigRepository.minModelVersion()
        val localVersion = modelRepository.getLocalModelVersion() ?: "1.0.0"
        
        return if (isNewer(latestVersion, localVersion)) {
            // In a real app, the URL would also come from Remote Config
            val downloadUrl = "https://assets.cropguard.ai/models/v$latestVersion/model.tflite"
            modelRepository.downloadModel(downloadUrl, latestVersion)
        } else {
            flowOf(DownloadStatus.Idle)
        }
    }

    private fun isNewer(latest: String, current: String): Boolean {
        val latestParts = latest.split(".").mapNotNull { it.toIntOrNull() }
        val currentParts = current.split(".").mapNotNull { it.toIntOrNull() }
        
        for (i in 0 until minOf(latestParts.size, currentParts.size)) {
            if (latestParts[i] > currentParts[i]) return true
            if (latestParts[i] < currentParts[i]) return false
        }
        return latestParts.size > currentParts.size
    }
}
