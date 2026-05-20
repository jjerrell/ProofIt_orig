package dev.jjerrell.proofit.timer.defaulttimer.state

data class DefaultTimerState(
    val id: Long = 0,
    val label: String,
    val durationMillis: Long,
    val remainingMillis: Long,
    val isRunning: Boolean = false,
    val isPaused: Boolean = false,
    val isCompleted: Boolean = false,
)
