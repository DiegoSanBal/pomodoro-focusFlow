package com.focusflow.app.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.focusflow.app.domain.model.SessionType
import com.focusflow.app.domain.model.TimerState
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.timerDataStore: DataStore<Preferences> by preferencesDataStore(name = "timer_state")

@Singleton
class TimerDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val REMAINING_SECONDS = intPreferencesKey("remaining_seconds")
        val TOTAL_SECONDS = intPreferencesKey("total_seconds")
        val SESSION_TYPE = stringPreferencesKey("session_type")
        val IS_RUNNING = booleanPreferencesKey("is_running")
        val IS_PAUSED = booleanPreferencesKey("is_paused")
        val TIMESTAMP = longPreferencesKey("timestamp")
    }

    val timerState: Flow<TimerState> = context.timerDataStore.data.map { prefs ->
        val remainingSeconds = prefs[Keys.REMAINING_SECONDS] ?: (25 * 60)
        val totalSeconds = prefs[Keys.TOTAL_SECONDS] ?: (25 * 60)
        val sessionTypeStr = prefs[Keys.SESSION_TYPE] ?: SessionType.FOCUS.name
        val isRunning = prefs[Keys.IS_RUNNING] ?: false
        val isPaused = prefs[Keys.IS_PAUSED] ?: false
        val timestamp = prefs[Keys.TIMESTAMP] ?: System.currentTimeMillis()

        val sessionType = try {
            SessionType.valueOf(sessionTypeStr)
        } catch (e: IllegalArgumentException) {
            SessionType.FOCUS
        }

        when {
            isRunning && remainingSeconds > 0 -> {
                // Calculate actual remaining time considering elapsed time
                val elapsed = ((System.currentTimeMillis() - timestamp) / 1000).toInt()
                val actualRemaining = maxOf(0, remainingSeconds - elapsed)
                
                if (actualRemaining <= 0) {
                    TimerState.Completed(sessionType)
                } else {
                    TimerState.Running(actualRemaining, sessionType, totalSeconds)
                }
            }
            isPaused -> TimerState.Paused(remainingSeconds, sessionType, totalSeconds)
            remainingSeconds <= 0 -> TimerState.Completed(sessionType)
            else -> TimerState.Idle
        }
    }

    suspend fun saveTimerState(state: TimerState) {
        context.timerDataStore.edit { prefs ->
            when (state) {
                is TimerState.Idle -> {
                    prefs[Keys.IS_RUNNING] = false
                    prefs[Keys.IS_PAUSED] = false
                    prefs[Keys.REMAINING_SECONDS] = 0
                }
                is TimerState.Running -> {
                    prefs[Keys.REMAINING_SECONDS] = state.remainingSeconds
                    prefs[Keys.TOTAL_SECONDS] = state.totalSeconds
                    prefs[Keys.SESSION_TYPE] = state.sessionType.name
                    prefs[Keys.IS_RUNNING] = true
                    prefs[Keys.IS_PAUSED] = false
                    prefs[Keys.TIMESTAMP] = System.currentTimeMillis()
                }
                is TimerState.Paused -> {
                    prefs[Keys.REMAINING_SECONDS] = state.remainingSeconds
                    prefs[Keys.TOTAL_SECONDS] = state.totalSeconds
                    prefs[Keys.SESSION_TYPE] = state.sessionType.name
                    prefs[Keys.IS_RUNNING] = false
                    prefs[Keys.IS_PAUSED] = true
                }
                is TimerState.Completed -> {
                    prefs[Keys.IS_RUNNING] = false
                    prefs[Keys.IS_PAUSED] = false
                    prefs[Keys.SESSION_TYPE] = state.sessionType.name
                    prefs[Keys.REMAINING_SECONDS] = 0
                }
            }
        }
    }

    suspend fun clearTimerState() {
        context.timerDataStore.edit { prefs ->
            prefs.clear()
        }
    }
}
