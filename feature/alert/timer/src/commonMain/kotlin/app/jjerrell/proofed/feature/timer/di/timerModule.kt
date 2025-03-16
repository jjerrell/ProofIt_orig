package app.jjerrell.proofed.feature.timer.di

import app.jjerrell.proofed.feature.timer.TimerManager
import app.jjerrell.proofed.feature.timer.service.TimerAlarmService
import app.jjerrell.proofed.feature.timer.service.TimerService
import kotlin.time.Duration
import kotlin.uuid.Uuid
import org.koin.dsl.module

private val timerInstanceCache = mutableMapOf<Uuid, TimerManager>()

val timerModule = module {
    factory { (id: Uuid, duration: Duration, isAlarm: Boolean, description: String?) ->
        timerInstanceCache.getOrPut(id) {
            TimerManager(
                id,
                duration,
                isAlarm,
                description,
                get<TimerService>(),
                get<TimerAlarmService>()
            )
        }
    }
}
