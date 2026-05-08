package com.cropguard.ai.domain.usecase.history

import com.cropguard.ai.domain.repository.DetectionRepository
import javax.inject.Inject

class ClearHistoryUseCase @Inject constructor(
    private val repository: DetectionRepository
) {
    suspend operator fun invoke() {
        repository.clearAll()
    }
}
