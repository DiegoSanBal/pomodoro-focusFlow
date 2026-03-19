package com.focusflow.app.domain.usecase

import com.focusflow.app.domain.model.DayData
import com.focusflow.app.domain.model.PomodoroSession
import com.focusflow.app.domain.model.SessionType
import com.focusflow.app.domain.model.Statistics
import com.focusflow.app.domain.repository.TimerRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import javax.inject.Inject

class GetStatisticsUseCase @Inject constructor(
    private val timerRepository: TimerRepository
) {
    suspend operator fun invoke(): Statistics = withContext(Dispatchers.IO) {
        val allSessions = timerRepository.getAllSessions()
        val today = LocalDate.now()
        val weekStart = today.minusDays(6)

        val focusSessions = allSessions.filter { 
            it.sessionType == SessionType.FOCUS && it.wasCompleted 
        }

        val todaySessions = focusSessions.filter { 
            it.startTime.toLocalDate() == today 
        }

        val weekSessions = focusSessions.filter {
            it.startTime.toLocalDate() >= weekStart
        }

        val weekData = (0..6).map { daysAgo ->
            val date = today.minusDays(daysAgo.toLong())
            val daySessions = focusSessions.filter { 
                it.startTime.toLocalDate() == date 
            }
            DayData(
                date = date,
                sessions = daySessions.size,
                focusMinutes = daySessions.sumOf { it.durationMinutes }
            )
        }.reversed()

        Statistics(
            totalSessions = focusSessions.size,
            totalFocusMinutes = focusSessions.sumOf { it.durationMinutes },
            currentStreak = calculateStreak(focusSessions, today),
            longestStreak = calculateLongestStreak(focusSessions),
            todaySessions = todaySessions.size,
            todayFocusMinutes = todaySessions.sumOf { it.durationMinutes },
            weekData = weekData,
            completionRate = calculateCompletionRate(allSessions)
        )
    }

    private fun calculateStreak(focusSessions: List<PomodoroSession>, today: LocalDate): Int {
        if (focusSessions.isEmpty()) return 0

        var streak = 0
        var currentDate = today
        val sessionDates = focusSessions.map { it.startTime.toLocalDate() }.distinct().toSet()

        while (currentDate in sessionDates) {
            streak++
            currentDate = currentDate.minusDays(1)
        }

        return streak
    }

    private fun calculateLongestStreak(focusSessions: List<PomodoroSession>): Int {
        if (focusSessions.isEmpty()) return 0

        val sortedDates = focusSessions
            .map { it.startTime.toLocalDate() }
            .distinct()
            .sorted()

        var longestStreak = 1
        var currentStreak = 1

        for (i in 1 until sortedDates.size) {
            val daysBetween = ChronoUnit.DAYS.between(sortedDates[i - 1], sortedDates[i])
            if (daysBetween == 1L) {
                currentStreak++
                longestStreak = maxOf(longestStreak, currentStreak)
            } else {
                currentStreak = 1
            }
        }

        return longestStreak
    }

    private fun calculateCompletionRate(allSessions: List<PomodoroSession>): Float {
        if (allSessions.isEmpty()) return 0f

        val focusSessions = allSessions.filter { it.sessionType == SessionType.FOCUS }
        if (focusSessions.isEmpty()) return 0f

        val completed = focusSessions.count { it.wasCompleted }
        return completed.toFloat() / focusSessions.size
    }
}
