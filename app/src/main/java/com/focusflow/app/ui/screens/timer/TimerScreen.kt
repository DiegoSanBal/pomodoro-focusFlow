package com.focusflow.app.ui.screens.timer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.focusflow.app.R
import com.focusflow.app.domain.model.SessionType
import com.focusflow.app.domain.model.TimerState
import com.focusflow.app.ui.components.SessionProgress
import com.focusflow.app.ui.components.TimerControls
import com.focusflow.app.ui.components.TimerDisplay
import com.focusflow.app.ui.timer.TimerEvent
import com.focusflow.app.ui.timer.TimerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(
    viewModel: TimerViewModel = hiltViewModel<TimerViewModel>()
) {
    val uiState by viewModel.uiState.collectAsState()
    val prefs by viewModel.userPreferences.collectAsState()

    val remainingSeconds = when (val state = uiState.timerState) {
        is TimerState.Running -> state.remainingSeconds
        is TimerState.Paused -> state.remainingSeconds
        is TimerState.Idle -> when (uiState.currentSessionType) {
            SessionType.FOCUS -> prefs.focusDurationMinutes * 60
            SessionType.SHORT_BREAK -> prefs.shortBreakDurationMinutes * 60
            SessionType.LONG_BREAK -> prefs.longBreakDurationMinutes * 60
        }
        is TimerState.Completed -> 0
    }

    val totalSeconds = when (uiState.currentSessionType) {
        SessionType.FOCUS -> prefs.focusDurationMinutes * 60
        SessionType.SHORT_BREAK -> prefs.shortBreakDurationMinutes * 60
        SessionType.LONG_BREAK -> prefs.longBreakDurationMinutes * 60
    }

    val isRunning = uiState.timerState is TimerState.Running
    val isPaused = uiState.timerState is TimerState.Paused

    val sessionColor = when (uiState.currentSessionType) {
        SessionType.FOCUS -> MaterialTheme.colorScheme.primary
        SessionType.SHORT_BREAK -> MaterialTheme.colorScheme.secondary
        SessionType.LONG_BREAK -> MaterialTheme.colorScheme.tertiary
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            // Session Type Label
            Text(
                text = uiState.currentSessionType.label,
                style = MaterialTheme.typography.headlineSmall,
                color = sessionColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Timer Display with Progress Ring
            TimerDisplay(
                remainingSeconds = remainingSeconds,
                totalSeconds = totalSeconds,
                sessionType = uiState.currentSessionType
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Session Progress Dots
            SessionProgress(
                completedSessions = uiState.completedSessions,
                totalSessions = uiState.totalSessions
            )

            Text(
                text = stringResource(
                    R.string.cd_session_progress,
                    uiState.completedSessions + 1,
                    uiState.totalSessions
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Timer Controls
            TimerControls(
                isRunning = isRunning,
                canStart = !isRunning,
                onStart = { viewModel.onEvent(TimerEvent.Start) },
                onPause = { viewModel.onEvent(TimerEvent.Pause) },
                onReset = { viewModel.onEvent(TimerEvent.Reset) },
                onSkip = { viewModel.onEvent(TimerEvent.Skip) }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Today's Progress Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            androidx.compose.material3.Icon(
                                imageVector = Icons.Rounded.LocalFireDepartment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Today's Progress",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            androidx.compose.material3.Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.padding(end = 4.dp)
                            )
                            Text(
                                text = "${uiState.currentStreak} day streak",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${uiState.todaySessions}",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "sessions",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = formatFocusTime(uiState.todayFocusMinutes),
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "focused",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

private fun formatFocusTime(minutes: Int): String {
    return if (minutes >= 60) {
        val hours = minutes / 60
        val mins = minutes % 60
        if (mins > 0) "${hours}h ${mins}m" else "${hours}h"
    } else {
        "${minutes}m"
    }
}
