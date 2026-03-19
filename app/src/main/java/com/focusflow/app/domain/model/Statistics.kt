package com.focusflow.app.domain.model

import java.time.LocalDate

/**
 * Statistics data for a given period
 */
data class Statistics(
    val totalSessions: Int,
    val totalFocusMinutes: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val todaySessions: Int,
    val todayFocusMinutes: Int,
    val weekData: List<DayData>,
    val completionRate: Float
)

data class DayData(
    val date: LocalDate,
    val sessions: Int,
    val focusMinutes: Int
)
