package com.focusflow.app.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focusflow.app.domain.model.DarkMode
import com.focusflow.app.domain.model.UserPreferences
import com.focusflow.app.domain.repository.SettingsRepository
import com.focusflow.app.domain.repository.TimerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val timerRepository: TimerRepository
) : ViewModel() {

    val userPreferences: StateFlow<UserPreferences> = settingsRepository
        .getUserPreferences()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserPreferences()
        )

    fun updateFocusDuration(minutes: Int) {
        viewModelScope.launch {
            settingsRepository.updateFocusDuration(minutes)
        }
    }

    fun updateShortBreakDuration(minutes: Int) {
        viewModelScope.launch {
            settingsRepository.updateShortBreakDuration(minutes)
        }
    }

    fun updateLongBreakDuration(minutes: Int) {
        viewModelScope.launch {
            settingsRepository.updateLongBreakDuration(minutes)
        }
    }

    fun updateSessionsUntilLongBreak(count: Int) {
        viewModelScope.launch {
            settingsRepository.updateSessionsUntilLongBreak(count)
        }
    }

    fun updateSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateSoundEnabled(enabled)
        }
    }

    fun updateVibrationEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateVibrationEnabled(enabled)
        }
    }

    fun updateAutoStartBreaks(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateAutoStartBreaks(enabled)
        }
    }

    fun updateKeepScreenAwake(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateKeepScreenAwake(enabled)
        }
    }

    fun updateDarkMode(mode: DarkMode) {
        viewModelScope.launch {
            settingsRepository.updateDarkMode(mode)
        }
    }

    fun updateDynamicColorsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateDynamicColorsEnabled(enabled)
        }
    }

    fun clearAllData() {
        viewModelScope.launch {
            timerRepository.clearAllSessions()
            timerRepository.clearTimerState()
        }
    }
}
