package com.cropguard.ai.domain.usecase.community

import com.cropguard.ai.domain.model.DetectionResult
import com.cropguard.ai.domain.repository.CommunityRepository
import javax.inject.Inject

/**
 * Logic for submitting a scan for expert review within the community.
 */
class ExpertConsultationUseCase @Inject constructor(
    private val communityRepository: CommunityRepository
) {
    suspend operator fun invoke(detection: DetectionResult, message: String) {
        // In a real app, this would post to a specialized "Expert" endpoint
        // or add a specific tag to a community post.
        communityRepository.postUpdate(
            title = "Expert Review Requested: ${detection.displayName}",
            body = "I need help with this detection. $message",
            tag = "Expert Help"
        )
    }
}
