package com.focusflow.app.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface SessionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: SessionEntity): Long

    @Query("SELECT * FROM sessions ORDER BY startTime DESC")
    suspend fun getAllSessions(): List<SessionEntity>

    @Query("SELECT * FROM sessions WHERE startTime >= :startOfDay AND startTime < :endOfDay ORDER BY startTime DESC")
    suspend fun getSessionsForDateRange(startOfDay: Long, endOfDay: Long): List<SessionEntity>

    @Query("SELECT * FROM sessions WHERE startTime >= :startTime AND startTime < :endTime ORDER BY startTime DESC")
    suspend fun getSessionsBetween(startTime: Long, endTime: Long): List<SessionEntity>

    @Query("DELETE FROM sessions")
    suspend fun deleteAllSessions()

    @Query("SELECT COUNT(*) FROM sessions WHERE sessionType = 'FOCUS' AND wasCompleted = 1")
    fun getTotalFocusSessions(): Flow<Int>
}
