package com.cropguard.ai.presentation.screens.scanner

/**
 * Holds the result of a single real-time camera frame inference.
 */
data class LiveInference(
    val label: String,
    val confidence: Float,
    val isHealthy: Boolean
) {
    val confidencePercent: Int get() = (confidence * 100).toInt()

    val displayLabel: String
        get() = label
            .removePrefix("Tomato___").removePrefix("Maize_").removePrefix("Potato_")
            .replace("_", " ")
            .replaceFirstChar { it.uppercaseChar() }
}
