package com.focusflow.app.domain.usecase

import com.focusflow.app.domain.model.PomodoroSession
import com.focusflow.app.domain.repository.TimerRepository
import javax.inject.Inject

class SaveSessionUseCase @Inject constructor(
    private val timerRepository: TimerRepository
) {
    suspend operator fun invoke(session: PomodoroSession) {
        timerRepository.saveSession(session)
    }
}
