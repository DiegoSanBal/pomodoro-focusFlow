package com.focusflow.app.domain.usecase

import com.focusflow.app.domain.model.PomodoroSession
import com.focusflow.app.domain.model.SessionType
import com.focusflow.app.domain.model.TimerState
import com.focusflow.app.domain.model.UserPreferences
import com.focusflow.app.domain.repository.SettingsRepository
import com.focusflow.app.domain.repository.TimerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.time.LocalDate
import java.time.LocalDateTime
import javax.inject.Inject

/**
 * Use case for managing timer operations
 */
class TimerUseCases @Inject constructor(
    private val timerRepository: TimerRepository,
    private val settingsRepository: SettingsRepository
) {
    suspend fun saveTimerState(state: TimerState) {
        timerRepository.saveTimerState(state)
    }

    fun getTimerState(): Flow<TimerState> = timerRepository.getTimerState()

    suspend fun clearTimerState() {
        timerRepository.clearTimerState()
    }

    suspend fun completeSession(
        state: TimerState.Completed,
        completedFocusSessions: Int,
        startTime: LocalDateTime
    ): Pair<PomodoroSession, Int> {
        val prefs = settingsRepository.getUserPreferences().first()
        val wasFocus = state.sessionType == SessionType.FOCUS
        val newCompletedCount = if (wasFocus) completedFocusSessions + 1 else completedFocusSessions

        val session = PomodoroSession(
            startTime = startTime,
            endTime = LocalDateTime.now(),
            durationMinutes = when (state.sessionType) {
                SessionType.FOCUS -> prefs.focusDurationMinutes
                SessionType.SHORT_BREAK -> prefs.shortBreakDurationMinutes
                SessionType.LONG_BREAK -> prefs.longBreakDurationMinutes
            },
            sessionType = state.sessionType,
            wasCompleted = true
        )

        timerRepository.saveSession(session)
        return session to newCompletedCount
    }

    suspend fun getNextSessionType(
        currentType: SessionType,
        completedFocusSessions: Int
    ): SessionType {
        val prefs = settingsRepository.getUserPreferences().first()
        return currentType.getNextSession(completedFocusSessions, prefs.sessionsUntilLongBreak)
    }
}
