package com.focusflow.app.domain.repository

import com.focusflow.app.domain.model.PomodoroSession
import com.focusflow.app.domain.model.TimerState
import kotlinx.coroutines.flow.Flow

interface TimerRepository {
    // Timer state persistence
    fun getTimerState(): Flow<TimerState>
    suspend fun saveTimerState(state: TimerState)
    suspend fun clearTimerState()
    
    // Session history
    suspend fun saveSession(session: PomodoroSession)
    suspend fun getSessionsForDate(date: java.time.LocalDate): List<PomodoroSession>
    suspend fun getSessionsBetween(startDate: java.time.LocalDate, endDate: java.time.LocalDate): List<PomodoroSession>
    suspend fun getAllSessions(): List<PomodoroSession>
    suspend fun clearAllSessions()
}
