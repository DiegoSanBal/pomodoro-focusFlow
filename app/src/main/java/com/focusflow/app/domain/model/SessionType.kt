package com.focusflow.app.domain.model

/**
 * Represents the type of Pomodoro session
 */
enum class SessionType(val defaultDurationMinutes: Int, val label: String) {
    FOCUS(25, "Focus Time"),
    SHORT_BREAK(5, "Short Break"),
    LONG_BREAK(15, "Long Break");

    fun getNextSession(completedFocusSessions: Int, sessionsUntilLongBreak: Int): SessionType {
        return when (this) {
            FOCUS -> {
                if (completedFocusSessions >= sessionsUntilLongBreak) LONG_BREAK else SHORT_BREAK
            }
            SHORT_BREAK, LONG_BREAK -> FOCUS
        }
    }
}
