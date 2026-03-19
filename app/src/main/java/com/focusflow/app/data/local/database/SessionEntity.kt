package com.focusflow.app.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.focusflow.app.domain.model.SessionType

@Entity(tableName = "sessions")
data class SessionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val startTime: Long, // Epoch millis
    val endTime: Long,   // Epoch millis
    val durationMinutes: Int,
    val sessionType: String,
    val wasCompleted: Boolean
)
