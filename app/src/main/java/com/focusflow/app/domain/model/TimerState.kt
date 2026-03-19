package com.focusflow.app.domain.model

/**
 * Represents the state of the timer
 */
sealed interface TimerState {
    val remainingSeconds: Int
    val sessionType: SessionType

    data object Idle : TimerState {
        override val remainingSeconds: Int = 0
        override val sessionType: SessionType = SessionType.FOCUS
    }
    
    data class Running(
        override val remainingSeconds: Int,
        override val sessionType: SessionType,
        val totalSeconds: Int
    ) : TimerState
    
    data class Paused(
        override val remainingSeconds: Int,
        override val sessionType: SessionType,
        val totalSeconds: Int
    ) : TimerState
    
    data class Completed(
        override val sessionType: SessionType
    ) : TimerState {
        override val remainingSeconds: Int = 0
    }

    fun isRunning(): Boolean = this is Running
}
