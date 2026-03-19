package com.focusflow.app.data.repository

import com.focusflow.app.data.local.datastore.SettingsDataStore
import com.focusflow.app.domain.model.DarkMode
import com.focusflow.app.domain.model.UserPreferences
import com.focusflow.app.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val settingsDataStore: SettingsDataStore
) : SettingsRepository {

    override fun getUserPreferences(): Flow<UserPreferences> = settingsDataStore.userPreferences

    override suspend fun updateFocusDuration(minutes: Int) {
        settingsDataStore.updateFocusDuration(minutes)
    }

    override suspend fun updateShortBreakDuration(minutes: Int) {
        settingsDataStore.updateShortBreakDuration(minutes)
    }

    override suspend fun updateLongBreakDuration(minutes: Int) {
        settingsDataStore.updateLongBreakDuration(minutes)
    }

    override suspend fun updateSessionsUntilLongBreak(count: Int) {
        settingsDataStore.updateSessionsUntilLongBreak(count)
    }

    override suspend fun updateSoundEnabled(enabled: Boolean) {
        settingsDataStore.updateSoundEnabled(enabled)
    }

    override suspend fun updateVibrationEnabled(enabled: Boolean) {
        settingsDataStore.updateVibrationEnabled(enabled)
    }

    override suspend fun updateAutoStartBreaks(enabled: Boolean) {
        settingsDataStore.updateAutoStartBreaks(enabled)
    }

    override suspend fun updateAutoStartFocus(enabled: Boolean) {
        settingsDataStore.updateAutoStartFocus(enabled)
    }

    override suspend fun updateKeepScreenAwake(enabled: Boolean) {
        settingsDataStore.updateKeepScreenAwake(enabled)
    }

    override suspend fun updateDarkMode(mode: DarkMode) {
        settingsDataStore.updateDarkMode(mode)
    }

    override suspend fun updateDynamicColorsEnabled(enabled: Boolean) {
        settingsDataStore.updateDynamicColorsEnabled(enabled)
    }
}
