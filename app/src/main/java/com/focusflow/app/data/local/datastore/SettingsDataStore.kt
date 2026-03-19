package com.focusflow.app.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.focusflow.app.domain.model.DarkMode
import com.focusflow.app.domain.model.UserPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

@Singleton
class SettingsDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val FOCUS_DURATION = intPreferencesKey("focus_duration_minutes")
        val SHORT_BREAK_DURATION = intPreferencesKey("short_break_duration_minutes")
        val LONG_BREAK_DURATION = intPreferencesKey("long_break_duration_minutes")
        val SESSIONS_UNTIL_LONG_BREAK = intPreferencesKey("sessions_until_long_break")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        val AUTO_START_BREAKS = booleanPreferencesKey("auto_start_breaks")
        val AUTO_START_FOCUS = booleanPreferencesKey("auto_start_focus")
        val KEEP_SCREEN_AWAKE = booleanPreferencesKey("keep_screen_awake")
        val DARK_MODE = stringPreferencesKey("dark_mode")
        val DYNAMIC_COLORS = booleanPreferencesKey("dynamic_colors_enabled")
    }

    val userPreferences: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            focusDurationMinutes = prefs[Keys.FOCUS_DURATION] ?: 25,
            shortBreakDurationMinutes = prefs[Keys.SHORT_BREAK_DURATION] ?: 5,
            longBreakDurationMinutes = prefs[Keys.LONG_BREAK_DURATION] ?: 15,
            sessionsUntilLongBreak = prefs[Keys.SESSIONS_UNTIL_LONG_BREAK] ?: 4,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            vibrationEnabled = prefs[Keys.VIBRATION_ENABLED] ?: false,
            autoStartBreaks = prefs[Keys.AUTO_START_BREAKS] ?: false,
            autoStartFocus = prefs[Keys.AUTO_START_FOCUS] ?: false,
            keepScreenAwake = prefs[Keys.KEEP_SCREEN_AWAKE] ?: true,
            darkMode = prefs[Keys.DARK_MODE]?.let { DarkMode.valueOf(it) } ?: DarkMode.SYSTEM,
            dynamicColorsEnabled = prefs[Keys.DYNAMIC_COLORS] ?: true
        )
    }

    suspend fun updateFocusDuration(minutes: Int) {
        context.dataStore.edit { it[Keys.FOCUS_DURATION] = minutes.coerceIn(1, 120) }
    }

    suspend fun updateShortBreakDuration(minutes: Int) {
        context.dataStore.edit { it[Keys.SHORT_BREAK_DURATION] = minutes.coerceIn(1, 30) }
    }

    suspend fun updateLongBreakDuration(minutes: Int) {
        context.dataStore.edit { it[Keys.LONG_BREAK_DURATION] = minutes.coerceIn(5, 60) }
    }

    suspend fun updateSessionsUntilLongBreak(count: Int) {
        context.dataStore.edit { it[Keys.SESSIONS_UNTIL_LONG_BREAK] = count.coerceIn(1, 10) }
    }

    suspend fun updateSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.SOUND_ENABLED] = enabled }
    }

    suspend fun updateVibrationEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.VIBRATION_ENABLED] = enabled }
    }

    suspend fun updateAutoStartBreaks(enabled: Boolean) {
        context.dataStore.edit { it[Keys.AUTO_START_BREAKS] = enabled }
    }

    suspend fun updateAutoStartFocus(enabled: Boolean) {
        context.dataStore.edit { it[Keys.AUTO_START_FOCUS] = enabled }
    }

    suspend fun updateKeepScreenAwake(enabled: Boolean) {
        context.dataStore.edit { it[Keys.KEEP_SCREEN_AWAKE] = enabled }
    }

    suspend fun updateDarkMode(mode: DarkMode) {
        context.dataStore.edit { it[Keys.DARK_MODE] = mode.name }
    }

    suspend fun updateDynamicColorsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DYNAMIC_COLORS] = enabled }
    }
}
