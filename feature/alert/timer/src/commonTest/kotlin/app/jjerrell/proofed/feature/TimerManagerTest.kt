package app.jjerrell.proofed.feature

import app.jjerrell.proofed.feature.timer.TimerData
import app.jjerrell.proofed.feature.timer.TimerManager
import app.jjerrell.proofed.feature.timer.TimerState
import app.jjerrell.proofed.feature.timer.service.ITimerService
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Ignore
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds
import kotlin.uuid.Uuid
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get

@OptIn(ExperimentalCoroutinesApi::class)
class TimerManagerTest : KoinTest {

    private lateinit var testModules: Module

    @BeforeTest
    fun setup() {
        testModules = module {
            factory { (id: Uuid, duration: Duration) ->
                TimerManager(
                    id = id,
                    duration = duration,
                    isAlarm = false,
                    description = "Test Timer",
                    timerService = TimerServiceMock(),
                    alarmService = TimerAlarmServiceMock()
                )
            }
        }
        startKoin { modules(testModules) }
    }

    @AfterTest
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun `TimerManager initializes in Idle state`() {
        val timerId = Uuid.parse("4126cbe8-f90b-424e-abe6-6b14a37936e7")
        val timerManager = get<TimerManager> { parametersOf(timerId, 10.seconds) }

        assertEquals(TimerState.Idle, timerManager.timerStateFlow.value)
    }

    @Test
    //    @Ignore // TODO: Run manually
    fun `timerStateFlow emits correct states`() = runTest {
        val timerId = Uuid.parse("fcc69471-c2e7-46fd-8e71-6df384cd6f34")
        val timerManager = get<TimerManager> { parametersOf(timerId, 10.seconds) }

        val emittedValues = mutableListOf<TimerState>()
        val collectJob = collectTimerStateFlow(timerManager, emittedValues)

        advanceTimer(timerManager)

        val expected = listOf(TimerState.Idle, TimerState.Running, TimerState.Idle)
        assertEquals(expected, emittedValues)

        collectJob.cancel()
    }

    @Test
    @Ignore // TODO: Run manually
    fun `remainingTimeFlow emits correct durations`() = runTest {
        val timerId = Uuid.parse("62660427-45e6-4ecf-a06c-46ab85508470")
        val timerManager = get<TimerManager> { parametersOf(timerId, 10.seconds) }

        val emittedValues = mutableListOf<Duration>()
        val collectJob = collectRemainingTimeFlow(timerManager, emittedValues)

        advanceTimer(timerManager)

        val expectedEntries = listOf(10.seconds, 9.seconds, 10.seconds)
        assertEquals(expectedEntries, emittedValues)

        collectJob.cancel()
    }

    @Test
    fun `pause and resume transitions through correct states`() = runTest {
        val timerId = Uuid.parse("7a16bd4c-71b5-40b1-a83b-e143bbd70db3")
        val timerManager = get<TimerManager> { parametersOf(timerId, 10.seconds) }

        val emittedValues = mutableListOf<TimerState>()
        val collectJob = collectTimerStateFlow(timerManager, emittedValues)

        advanceTimer(timerManager, pause = true)
        advanceTimer(timerManager)

        val expected =
            listOf(
                TimerState.Idle,
                TimerState.Running,
                TimerState.Paused,
                TimerState.Running,
                TimerState.Idle
            )
        assertContentEquals(expected, emittedValues, "Expected: $expected\nActual: $emittedValues")

        collectJob.cancel()
    }

    @Test
    fun `start called twice throws exception`() = runTest {
        val timerId = Uuid.parse("7a16bd4c-71b5-40b1-a83b-e143bbd70db4")
        val timerManager = get<TimerManager> { parametersOf(timerId, 10.seconds) }
        timerManager.start()
        assertFailsWith<IllegalStateException> { timerManager.start() }
    }

    private suspend fun TestScope.advanceTimer(timerManager: TimerManager, pause: Boolean = false) {
        timerManager.start()
        delay(2000)
        advanceUntilIdle()
        if (pause) {
            timerManager.pause()
        } else {
            timerManager.stop()
        }
        advanceUntilIdle()
        advanceTimeBy(3000)
        advanceUntilIdle()
    }

    private fun TestScope.collectTimerStateFlow(
        timerManager: TimerManager,
        emittedValues: MutableList<TimerState>
    ): Job {
        return launch(UnconfinedTestDispatcher()) {
            timerManager.timerStateFlow.toList(emittedValues)
        }
    }

    private fun TestScope.collectRemainingTimeFlow(
        timerManager: TimerManager,
        emittedValues: MutableList<Duration>
    ): Job {
        return launch(UnconfinedTestDispatcher()) {
            timerManager.remainingTimeFlow.toList(emittedValues)
        }
    }
}

class TimerServiceMock : ITimerService {
    override fun startTimer(timerData: TimerData) {}

    override fun updateTimer(timerData: TimerData) {}

    override fun stopTimer(timerData: TimerData) {}
}

class TimerAlarmServiceMock : ITimerService {
    override fun startTimer(timerData: TimerData) {}

    override fun updateTimer(timerData: TimerData) {}

    override fun stopTimer(timerData: TimerData) {}
}
