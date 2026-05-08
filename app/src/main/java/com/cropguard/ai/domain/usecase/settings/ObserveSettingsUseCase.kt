package com.cropguard.ai.domain.usecase.settings

import com.cropguard.ai.domain.model.Settings
import com.cropguard.ai.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveSettingsUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    operator fun invoke(): Flow<Settings> {
        return repository.observeSettings()
    }
}
