package com.focusflow.app.data.mapper

import com.focusflow.app.data.local.database.SessionEntity
import com.focusflow.app.domain.model.PomodoroSession
import com.focusflow.app.domain.model.SessionType
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

fun SessionEntity.toDomain(): PomodoroSession {
    return PomodoroSession(
        id = id,
        startTime = LocalDateTime.ofInstant(
            Instant.ofEpochMilli(startTime),
            ZoneId.systemDefault()
        ),
        endTime = LocalDateTime.ofInstant(
            Instant.ofEpochMilli(endTime),
            ZoneId.systemDefault()
        ),
        durationMinutes = durationMinutes,
        sessionType = SessionType.valueOf(sessionType),
        wasCompleted = wasCompleted
    )
}

fun PomodoroSession.toEntity(): SessionEntity {
    return SessionEntity(
        id = id,
        startTime = startTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
        endTime = endTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
        durationMinutes = durationMinutes,
        sessionType = sessionType.name,
        wasCompleted = wasCompleted
    )
}
