package com.cropguard.ai.domain.repository

import kotlinx.coroutines.flow.Flow

sealed class DownloadStatus {
    object Idle : DownloadStatus()
    data class Progress(val progress: Float) : DownloadStatus()
    data class Success(val filePath: String) : DownloadStatus()
    data class Error(val message: String) : DownloadStatus()
}

interface ModelRepository {
    fun downloadModel(url: String, version: String): Flow<DownloadStatus>
    fun getLocalModelPath(): String?
    fun getLocalModelVersion(): String?
    fun deleteLocalModel()
}
