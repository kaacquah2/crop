package com.cropguard.ai.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cropguard.ai.domain.model.DetectionResult
import com.cropguard.ai.domain.usecase.stats.GetFarmStatsUseCase
import com.cropguard.ai.domain.usecase.stats.FarmStats
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import java.util.*
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val detectionRepository: DetectionRepository,
    private val getFarmStatsUseCase: GetFarmStatsUseCase
) : ViewModel() {

    val recentScans: StateFlow<List<DetectionResult>> =
        detectionRepository.getRecent()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val stats: StateFlow<FarmStats> =
        getFarmStatsUseCase()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), FarmStats(0, 0, 0, 1f))

    fun getDailyTipIndex(tipsCount: Int): Int {
        val calendar = Calendar.getInstance()
        val dayOfYear = calendar.get(Calendar.DAY_OF_YEAR)
        return dayOfYear % tipsCount
    }
}
