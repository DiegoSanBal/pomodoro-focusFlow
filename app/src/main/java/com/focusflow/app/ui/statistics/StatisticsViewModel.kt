package com.focusflow.app.ui.statistics

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focusflow.app.domain.model.Statistics
import com.focusflow.app.domain.usecase.GetStatisticsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StatisticsUiState(
    val statistics: Statistics? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val getStatisticsUseCase: GetStatisticsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        Log.d("StatisticsViewModel", "ViewModel initialized: $this")
        loadStatistics()
    }

    fun loadStatistics() {
        viewModelScope.launch {
            Log.d("StatisticsViewModel", "Loading statistics...")
            _uiState.update { it.copy(isLoading = true) }
            val stats = getStatisticsUseCase()
            Log.d("StatisticsViewModel", "Statistics loaded: $stats")
            _uiState.update { 
                it.copy(
                    statistics = stats,
                    isLoading = false
                )
            }
        }
    }
}
