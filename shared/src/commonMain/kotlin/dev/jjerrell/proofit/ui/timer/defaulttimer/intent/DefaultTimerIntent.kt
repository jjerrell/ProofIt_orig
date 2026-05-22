package dev.jjerrell.proofit.ui.timer.defaulttimer.intent

sealed class DefaultTimerIntent {
    data object Start : DefaultTimerIntent()
    data object Pause : DefaultTimerIntent()
    data object Reset : DefaultTimerIntent()
    data object Delete : DefaultTimerIntent()
    data class Tick(val elapsedMillis: Long) : DefaultTimerIntent()
}
