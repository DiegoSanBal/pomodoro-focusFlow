package com.focusflow.app.domain.model

import java.time.LocalDateTime

/**
 * Represents a completed Pomodoro session
 */
data class PomodoroSession(
    val id: Long = 0,
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val durationMinutes: Int,
    val sessionType: SessionType,
    val wasCompleted: Boolean
) {
    val actualDurationSeconds: Int
        get() = java.time.Duration.between(startTime, endTime).seconds.toInt()
}
