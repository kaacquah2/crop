package com.cropguard.ai.domain.usecase.community

import com.cropguard.ai.domain.model.CommunityPost
import com.cropguard.ai.domain.repository.CommunityRepository
import javax.inject.Inject

class AddCommunityPostUseCase @Inject constructor(
    private val repository: CommunityRepository
) {
    suspend operator fun invoke(userId: String, post: CommunityPost) {
        repository.addPost(userId, post)
    }
}
