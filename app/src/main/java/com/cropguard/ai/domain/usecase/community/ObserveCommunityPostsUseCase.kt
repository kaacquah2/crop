package com.cropguard.ai.domain.usecase.community

import com.cropguard.ai.domain.model.CommunityPost
import com.cropguard.ai.domain.repository.CommunityRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveCommunityPostsUseCase @Inject constructor(
    private val repository: CommunityRepository
) {
    operator fun invoke(userId: String): Flow<List<CommunityPost>> {
        return repository.observePosts(userId)
    }
}
