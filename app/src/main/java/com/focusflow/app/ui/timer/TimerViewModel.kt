package com.focusflow.app.ui.timer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focusflow.app.domain.model.PomodoroSession
import com.focusflow.app.domain.model.SessionType
import com.focusflow.app.domain.model.TimerState
import com.focusflow.app.domain.model.UserPreferences
import com.focusflow.app.domain.repository.SettingsRepository
import com.focusflow.app.domain.usecase.GetStatisticsUseCase
import com.focusflow.app.domain.usecase.TimerUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

data class TimerUiState(
    val timerState: TimerState = TimerState.Idle,
    val currentSessionType: SessionType = SessionType.FOCUS,
    val completedSessions: Int = 0,
    val totalSessions: Int = 4,
    val sessionProgress: Float = 1f,
    val sessionStartTime: LocalDateTime? = null,
    val todaySessions: Int = 0,
    val todayFocusMinutes: Int = 0,
    val currentStreak: Int = 0
)

sealed interface TimerEvent {
    data object Start : TimerEvent
    data object Pause : TimerEvent
    data object Resume : TimerEvent
    data object Reset : TimerEvent
    data object Skip : TimerEvent
    data object SessionComplete : TimerEvent
}

@HiltViewModel
class TimerViewModel @Inject constructor(
    private val timerUseCases: TimerUseCases,
    private val settingsRepository: SettingsRepository,
    private val getStatisticsUseCase: GetStatisticsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState.asStateFlow()

    val userPreferences: StateFlow<UserPreferences> = settingsRepository
        .getUserPreferences()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserPreferences()
        )

    private var timerJob: Job? = null

    init {
        loadStatistics()
        restoreTimerState()
    }

    private fun loadStatistics() {
        viewModelScope.launch {
            val stats = getStatisticsUseCase()
            _uiState.update { state ->
                state.copy(
                    todaySessions = stats.todaySessions,
                    todayFocusMinutes = stats.todayFocusMinutes,
                    currentStreak = stats.currentStreak,
                    totalSessions = userPreferences.value.sessionsUntilLongBreak
                )
            }
        }
    }

    private fun restoreTimerState() {
        viewModelScope.launch {
            val savedState = timerUseCases.getTimerState().first()
            if (savedState is TimerState.Running) {
                startTimerJob(savedState)
            } else if (savedState is TimerState.Paused) {
                _uiState.update { state ->
                    state.copy(
                        timerState = savedState,
                        currentSessionType = savedState.sessionType,
                        sessionProgress = savedState.remainingSeconds.toFloat() / savedState.totalSeconds
                    )
                }
            }
        }
    }

    fun onEvent(event: TimerEvent) {
        viewModelScope.launch {
            when (event) {
                is TimerEvent.Start -> startTimer()
                is TimerEvent.Pause -> pauseTimer()
                is TimerEvent.Resume -> resumeTimer()
                is TimerEvent.Reset -> resetTimer()
                is TimerEvent.Skip -> skipSession()
                is TimerEvent.SessionComplete -> handleSessionComplete()
            }
        }
    }

    private fun startTimer() {
        viewModelScope.launch {
            val prefs = userPreferences.value
            val durationMinutes = when (_uiState.value.currentSessionType) {
                SessionType.FOCUS -> prefs.focusDurationMinutes
                SessionType.SHORT_BREAK -> prefs.shortBreakDurationMinutes
                SessionType.LONG_BREAK -> prefs.longBreakDurationMinutes
            }
            val totalSeconds = durationMinutes * 60

            val runningState = TimerState.Running(
                remainingSeconds = totalSeconds,
                sessionType = _uiState.value.currentSessionType,
                totalSeconds = totalSeconds
            )

            _uiState.update { state ->
                state.copy(
                    timerState = runningState,
                    sessionStartTime = LocalDateTime.now(),
                    sessionProgress = 1f
                )
            }

            timerUseCases.saveTimerState(runningState)
            startTimerJob(runningState)
        }
    }

    private fun startTimerJob(initialState: TimerState.Running) {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            var currentState = initialState
            while (isActive) {
                delay(1000)

                val newRemaining = currentState.remainingSeconds - 1
                if (newRemaining <= 0) {
                    _uiState.update { state ->
                        state.copy(
                            timerState = TimerState.Completed(currentState.sessionType),
                            sessionProgress = 0f
                        )
                    }
                    timerUseCases.saveTimerState(TimerState.Completed(currentState.sessionType))
                    handleSessionComplete()
                    break
                } else {
                    currentState = currentState.copy(remainingSeconds = newRemaining)
                    _uiState.update { state ->
                        state.copy(
                            timerState = currentState,
                            sessionProgress = newRemaining.toFloat() / currentState.totalSeconds
                        )
                    }
                    timerUseCases.saveTimerState(currentState)
                }
            }
        }

        _uiState.update { state ->
            state.copy(timerState = initialState)
        }
    }

    private suspend fun pauseTimer() {
        timerJob?.cancel()
        val current = _uiState.value.timerState
        if (current is TimerState.Running) {
            val pausedState = TimerState.Paused(
                remainingSeconds = current.remainingSeconds,
                sessionType = current.sessionType,
                totalSeconds = current.totalSeconds
            )
            _uiState.update { state -> state.copy(timerState = pausedState) }
            timerUseCases.saveTimerState(pausedState)
        }
    }

    private suspend fun resumeTimer() {
        val current = _uiState.value.timerState
        if (current is TimerState.Paused) {
            val runningState = TimerState.Running(
                remainingSeconds = current.remainingSeconds,
                sessionType = current.sessionType,
                totalSeconds = current.totalSeconds
            )
            _uiState.update { state -> state.copy(timerState = runningState) }
            timerUseCases.saveTimerState(runningState)
            startTimerJob(runningState)
        }
    }

    private suspend fun resetTimer() {
        timerJob?.cancel()
        timerUseCases.clearTimerState()

        _uiState.update { state ->
            state.copy(
                timerState = TimerState.Idle,
                currentSessionType = SessionType.FOCUS,
                sessionProgress = 1f,
                sessionStartTime = null
            )
        }
    }

    private fun skipSession() {
        timerJob?.cancel()
        moveToNextSession()
    }

    private fun handleSessionComplete() {
        viewModelScope.launch {
            val sessionType = _uiState.value.currentSessionType
            val startTime = _uiState.value.sessionStartTime

            if (startTime != null) {
                val prefs = userPreferences.value
                val session = PomodoroSession(
                    startTime = startTime,
                    endTime = LocalDateTime.now(),
                    durationMinutes = when (sessionType) {
                        SessionType.FOCUS -> prefs.focusDurationMinutes
                        SessionType.SHORT_BREAK -> prefs.shortBreakDurationMinutes
                        SessionType.LONG_BREAK -> prefs.longBreakDurationMinutes
                    },
                    sessionType = sessionType,
                    wasCompleted = true
                )
                timerUseCases.completeSession(
                    TimerState.Completed(sessionType),
                    _uiState.value.completedSessions,
                    startTime
                )
            }

            if (sessionType == SessionType.FOCUS) {
                _uiState.update { state ->
                    state.copy(
                        completedSessions = state.completedSessions + 1,
                        todaySessions = state.todaySessions + 1,
                        todayFocusMinutes = state.todayFocusMinutes + userPreferences.value.focusDurationMinutes
                    )
                }
            }

            moveToNextSession()
        }
    }

    private fun moveToNextSession() {
        viewModelScope.launch {
            val currentType = _uiState.value.currentSessionType
            val completedFocus = if (currentType == SessionType.FOCUS) {
                _uiState.value.completedSessions
            } else {
                _uiState.value.completedSessions
            }

            val nextType = timerUseCases.getNextSessionType(
                currentType,
                completedFocus
            )

            val newCompletedCount = if (currentType == SessionType.LONG_BREAK) {
                0
            } else {
                _uiState.value.completedSessions
            }

            timerUseCases.clearTimerState()

            _uiState.update { state ->
                state.copy(
                    timerState = TimerState.Idle,
                    currentSessionType = nextType,
                    completedSessions = newCompletedCount,
                    sessionProgress = 1f,
                    sessionStartTime = null
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
