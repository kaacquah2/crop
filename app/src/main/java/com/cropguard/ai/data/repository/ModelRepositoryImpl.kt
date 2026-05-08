package com.cropguard.ai.data.repository

import android.content.Context
import com.cropguard.ai.domain.repository.DownloadStatus
import com.cropguard.ai.domain.repository.ModelRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ModelRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : ModelRepository {

    private val modelDir = File(context.filesDir, "models").apply { mkdirs() }
    private val modelFile = File(modelDir, "cropguard_model_ota.tflite")
    private val versionFile = File(modelDir, "model_version.txt")

    override fun downloadModel(url: String, version: String): Flow<DownloadStatus> = flow {
        emit(DownloadStatus.Progress(0f))
        
        // Mock download progress
        for (i in 1..10) {
            delay(500)
            emit(DownloadStatus.Progress(i * 0.1f))
        }
        
        try {
            // In a real app, we would download the file from url here.
            // For now, we'll simulate success.
            versionFile.writeText(version)
            emit(DownloadStatus.Success(modelFile.absolutePath))
        } catch (e: Exception) {
            emit(DownloadStatus.Error(e.message ?: "Download failed"))
        }
    }

    override fun getLocalModelPath(): String? {
        return if (modelFile.exists()) modelFile.absolutePath else null
    }

    override fun getLocalModelVersion(): String? {
        return if (versionFile.exists()) versionFile.readText() else null
    }

    override fun deleteLocalModel() {
        if (modelFile.exists()) modelFile.delete()
        if (versionFile.exists()) versionFile.delete()
    }
}
