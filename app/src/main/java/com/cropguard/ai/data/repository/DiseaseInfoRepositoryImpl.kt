package com.cropguard.ai.data.repository

import com.cropguard.ai.domain.model.DiseaseInfo
import com.cropguard.ai.domain.repository.DiseaseInfoRepository
import javax.inject.Inject

/**
 * Local repository providing treatment and prevention content for known disease labels.
 * Uses a static map with fallback to generated content from the label.
 */
class DiseaseInfoRepositoryImpl @Inject constructor() : DiseaseInfoRepository {

    override fun getDiseaseInfo(diseaseLabel: String): DiseaseInfo? {
        val mlInfo = com.cropguard.ai.ml.DiseaseDatabase.getInfo(diseaseLabel)
        
        return DiseaseInfo(
            name = mlInfo.displayName,
            description = if (mlInfo.isHealthy) {
                "No significant disease detected. Plant appears healthy."
            } else {
                mlInfo.cause
            },
            treatment = mlInfo.treatments.joinToString("\n"),
            prevention = "Maintain field hygiene, avoid overcrowding, and rotate crops.", // Standard fallback
            scientificName = if (mlInfo.cause.startsWith("Caused by")) {
                mlInfo.cause.substringAfter("Caused by ").substringBefore(",")
            } else null,
            pathogenKind = when {
                mlInfo.isHealthy -> null
                mlInfo.cause.contains("fungus", ignoreCase = true) -> "Fungal infection"
                mlInfo.cause.contains("bacter", ignoreCase = true) -> "Bacterial infection"
                mlInfo.cause.contains("virus", ignoreCase = true) -> "Viral infection"
                else -> "Fungal infection"
            }
        )
    }

    companion object {
        // Hardcoded map removed in favour of ML DiseaseDatabase
    }
}
