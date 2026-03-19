package com.focusflow.app.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.focusflow.app.domain.model.DarkMode
import com.focusflow.app.ui.components.SettingsItem
import com.focusflow.app.ui.components.SettingsSlider
import com.focusflow.app.ui.settings.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel<SettingsViewModel>()
) {
    val preferences by viewModel.userPreferences.collectAsState()
    var showClearDataDialog by remember { mutableStateOf(false) }
    var showDarkModeDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Settings",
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 8.dp)
        ) {
            // Timer Duration Section
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column {
                    Text(
                        text = "Timer Duration",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )

                    SettingsSlider(
                        title = "Focus Duration",
                        value = preferences.focusDurationMinutes,
                        valueRange = 1..60,
                        valueText = "${preferences.focusDurationMinutes} min",
                        onValueChange = { viewModel.updateFocusDuration(it) }
                    )

                    SettingsSlider(
                        title = "Short Break",
                        value = preferences.shortBreakDurationMinutes,
                        valueRange = 1..15,
                        valueText = "${preferences.shortBreakDurationMinutes} min",
                        onValueChange = { viewModel.updateShortBreakDuration(it) }
                    )

                    SettingsSlider(
                        title = "Long Break",
                        value = preferences.longBreakDurationMinutes,
                        valueRange = 5..30,
                        valueText = "${preferences.longBreakDurationMinutes} min",
                        onValueChange = { viewModel.updateLongBreakDuration(it) }
                    )

                    SettingsSlider(
                        title = "Sessions until long break",
                        value = preferences.sessionsUntilLongBreak,
                        valueRange = 2..8,
                        valueText = preferences.sessionsUntilLongBreak.toString(),
                        onValueChange = { viewModel.updateSessionsUntilLongBreak(it) },
                        steps = 5
                    )
                }
            }

            // Notifications Section
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column {
                    Text(
                        text = "Notifications",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )

                    SettingsItem(
                        title = "Sound Effects",
                        description = "Play sound when timer completes",
                        checked = preferences.soundEnabled,
                        onCheckedChange = { viewModel.updateSoundEnabled(it) }
                    )

                    SettingsItem(
                        title = "Vibration",
                        description = "Vibrate on timer events",
                        checked = preferences.vibrationEnabled,
                        onCheckedChange = { viewModel.updateVibrationEnabled(it) }
                    )
                }
            }

            // Appearance Section
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column {
                    Text(
                        text = "Appearance",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )

                    SettingsItem(
                        title = "Dark Mode",
                        description = "Current: ${preferences.darkMode.name.lowercase().replaceFirstChar { it.uppercase() }}",
                        checked = preferences.darkMode == DarkMode.DARK,
                        onCheckedChange = { showDarkModeDialog = true }
                    )

                    SettingsItem(
                        title = "Dynamic Colors",
                        description = "Use Material You colors from wallpaper",
                        checked = preferences.dynamicColorsEnabled,
                        onCheckedChange = { viewModel.updateDynamicColorsEnabled(it) }
                    )
                }
            }

            // Focus Mode Section
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column {
                    Text(
                        text = "Focus Mode",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )

                    SettingsItem(
                        title = "Auto-start Breaks",
                        description = "Automatically start break timer",
                        checked = preferences.autoStartBreaks,
                        onCheckedChange = { viewModel.updateAutoStartBreaks(it) }
                    )

                    SettingsItem(
                        title = "Keep Screen Awake",
                        description = "Prevent screen from turning off during timer",
                        checked = preferences.keepScreenAwake,
                        onCheckedChange = { viewModel.updateKeepScreenAwake(it) }
                    )
                }
            }

            // Data Section
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column {
                    Text(
                        text = "Data",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )

                    TextButton(
                        onClick = { showClearDataDialog = true },
                        modifier = Modifier.padding(horizontal = 8.dp)
                    ) {
                        Text(
                            text = "Clear All Data",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Dark Mode Selection Dialog
    if (showDarkModeDialog) {
        AlertDialog(
            onDismissRequest = { showDarkModeDialog = false },
            title = { Text("Dark Mode") },
            text = {
                Column {
                    DarkMode.values().forEach { mode ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = preferences.darkMode == mode,
                                onClick = {
                                    viewModel.updateDarkMode(mode)
                                    showDarkModeDialog = false
                                }
                            )
                            Text(
                                text = mode.name.lowercase().replaceFirstChar { it.uppercase() },
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showDarkModeDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Clear Data Confirmation Dialog
    if (showClearDataDialog) {
        AlertDialog(
            onDismissRequest = { showClearDataDialog = false },
            title = { Text("Clear All Data") },
            text = { Text("This will delete all your session history and statistics. This action cannot be undone.") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.clearAllData()
                        showClearDataDialog = false
                    }
                ) {
                    Text("Clear")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDataDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
