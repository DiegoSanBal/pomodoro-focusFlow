package com.focusflow.app.domain.model

/**
 * User configurable preferences
 */
data class UserPreferences(
    val focusDurationMinutes: Int = 25,
    val shortBreakDurationMinutes: Int = 5,
    val longBreakDurationMinutes: Int = 15,
    val sessionsUntilLongBreak: Int = 4,
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = false,
    val autoStartBreaks: Boolean = false,
    val autoStartFocus: Boolean = false,
    val keepScreenAwake: Boolean = true,
    val darkMode: DarkMode = DarkMode.SYSTEM,
    val dynamicColorsEnabled: Boolean = true
)

enum class DarkMode {
    LIGHT,
    DARK,
    SYSTEM
}
