package dev.jjerrell.proofit.ui.timer.defaulttimer.reducer

import dev.jjerrell.proofit.ui.timer.defaulttimer.intent.DefaultTimerIntent
import dev.jjerrell.proofit.ui.timer.defaulttimer.state.DefaultTimerState

fun defaultTimerReducer(state: DefaultTimerState, intent: DefaultTimerIntent): DefaultTimerState =
    when (intent) {
        DefaultTimerIntent.Start -> state.copy(isRunning = true, isPaused = false)
        DefaultTimerIntent.Pause -> state.copy(isRunning = false, isPaused = true)
        DefaultTimerIntent.Reset -> state.copy(
            remainingMillis = state.durationMillis,
            isRunning = false,
            isPaused = false,
            isCompleted = false,
        )
        DefaultTimerIntent.Delete -> state
        is DefaultTimerIntent.Tick -> {
            val remaining = (state.remainingMillis - intent.elapsedMillis).coerceAtLeast(0)
            state.copy(
                remainingMillis = remaining,
                isRunning = remaining > 0,
                isCompleted = remaining == 0L,
            )
        }
    }
