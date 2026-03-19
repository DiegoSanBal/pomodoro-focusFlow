package com.focusflow.app.data.repository

import com.focusflow.app.data.local.datastore.TimerDataStore
import com.focusflow.app.data.local.database.SessionDao
import com.focusflow.app.data.local.database.SessionEntity
import com.focusflow.app.data.mapper.toDomain
import com.focusflow.app.data.mapper.toEntity
import com.focusflow.app.domain.model.PomodoroSession
import com.focusflow.app.domain.model.TimerState
import com.focusflow.app.domain.repository.TimerRepository
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.LocalTime
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TimerRepositoryImpl @Inject constructor(
    private val timerDataStore: TimerDataStore,
    private val sessionDao: SessionDao
) : TimerRepository {

    override fun getTimerState(): Flow<TimerState> = timerDataStore.timerState

    override suspend fun saveTimerState(state: TimerState) {
        timerDataStore.saveTimerState(state)
    }

    override suspend fun clearTimerState() {
        timerDataStore.clearTimerState()
    }

    override suspend fun saveSession(session: PomodoroSession) {
        sessionDao.insertSession(session.toEntity())
    }

    override suspend fun getSessionsForDate(date: LocalDate): List<PomodoroSession> {
        val startOfDay = date.atStartOfDay()
            .atZone(java.time.ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
        
        val endOfDay = date.atTime(LocalTime.MAX)
            .atZone(java.time.ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        return sessionDao.getSessionsBetween(startOfDay, endOfDay).map { it.toDomain() }
    }

    override suspend fun getSessionsBetween(
        startDate: LocalDate,
        endDate: LocalDate
    ): List<PomodoroSession> {
        val start = startDate.atStartOfDay()
            .atZone(java.time.ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
        
        val end = endDate.atTime(LocalTime.MAX)
            .atZone(java.time.ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        return sessionDao.getSessionsBetween(start, end).map { it.toDomain() }
    }

    override suspend fun getAllSessions(): List<PomodoroSession> {
        return sessionDao.getAllSessions().map { it.toDomain() }
    }

    override suspend fun clearAllSessions() {
        sessionDao.deleteAllSessions()
    }
}
