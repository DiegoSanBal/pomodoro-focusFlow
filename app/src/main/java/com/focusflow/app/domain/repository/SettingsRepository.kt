package com.focusflow.app.domain.repository

import com.focusflow.app.domain.model.DarkMode
import com.focusflow.app.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getUserPreferences(): Flow<UserPreferences>
    
    suspend fun updateFocusDuration(minutes: Int)
    suspend fun updateShortBreakDuration(minutes: Int)
    suspend fun updateLongBreakDuration(minutes: Int)
    suspend fun updateSessionsUntilLongBreak(count: Int)
    suspend fun updateSoundEnabled(enabled: Boolean)
    suspend fun updateVibrationEnabled(enabled: Boolean)
    suspend fun updateAutoStartBreaks(enabled: Boolean)
    suspend fun updateAutoStartFocus(enabled: Boolean)
    suspend fun updateKeepScreenAwake(enabled: Boolean)
    suspend fun updateDarkMode(mode: DarkMode)
    suspend fun updateDynamicColorsEnabled(enabled: Boolean)
}
