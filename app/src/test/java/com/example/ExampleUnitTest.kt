package com.example

import com.example.data.update.UpdateChecker
import com.example.service.EyeCareStateHolder
import com.example.ui.EyeCareUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ExampleUnitTest {

    @Before
    fun setUp() {
        EyeCareStateHolder.resetTimer()
        EyeCareStateHolder.setTargetDurationSeconds(1200)
        EyeCareStateHolder.setTotalScreenTimeTodaySeconds(0)
        EyeCareStateHolder.setTodayCompletedCount(0)
    }

    @Test
    fun testEyeCareStateHolder_timerProgression() {
        assertEquals(0, EyeCareStateHolder.currentElapsedSeconds.value)
        EyeCareStateHolder.updateElapsedSeconds(60)
        assertEquals(60, EyeCareStateHolder.currentElapsedSeconds.value)

        EyeCareStateHolder.resetTimer()
        assertEquals(0, EyeCareStateHolder.currentElapsedSeconds.value)
        assertFalse(EyeCareStateHolder.isBreakAlertActive.value)
    }

    @Test
    fun testEyeCareStateHolder_snoozeAndRestore() {
        EyeCareStateHolder.setTargetDurationSeconds(1200)
        EyeCareStateHolder.updateElapsedSeconds(1200)
        EyeCareStateHolder.setBreakAlertActive(true)

        val snoozeSeconds = 5 * 60 // 300 seconds
        EyeCareStateHolder.handleSnooze(snoozeSeconds)

        assertEquals(1, EyeCareStateHolder.currentSnoozeCount.value)
        assertFalse(EyeCareStateHolder.isBreakAlertActive.value)
        assertEquals(900, EyeCareStateHolder.currentElapsedSeconds.value)

        EyeCareStateHolder.restoreSnoozeCount(2)
        assertEquals(2, EyeCareStateHolder.currentSnoozeCount.value)
    }

    @Test
    fun testEyeCareStateHolder_breakCompletion() {
        EyeCareStateHolder.updateElapsedSeconds(1200)
        EyeCareStateHolder.setBreakAlertActive(true)

        EyeCareStateHolder.handleBreakCompleted()

        assertEquals(0, EyeCareStateHolder.currentElapsedSeconds.value)
        assertEquals(0, EyeCareStateHolder.currentSnoozeCount.value)
        assertFalse(EyeCareStateHolder.isBreakAlertActive.value)
    }

    @Test
    fun testEyeCareStateHolder_deltaScreenTimeAndTodayCount() {
        EyeCareStateHolder.incrementScreenTimeToday(3)
        EyeCareStateHolder.incrementScreenTimeToday(5)
        assertEquals(8, EyeCareStateHolder.totalScreenTimeTodaySeconds.value)

        assertEquals(1, EyeCareStateHolder.incrementTodayCompletedCount())
        assertEquals(2, EyeCareStateHolder.incrementTodayCompletedCount())
        assertEquals(2, EyeCareStateHolder.todayCompletedCount.value)
    }

    @Test
    fun testEyeCareStateHolder_formatShortRemainingTime() {
        assertEquals("0 sn", EyeCareStateHolder.formatShortRemainingTime(0))
        assertEquals("20 sn", EyeCareStateHolder.formatShortRemainingTime(20))
        assertEquals("59 sn", EyeCareStateHolder.formatShortRemainingTime(59))
        assertEquals("~1 dk", EyeCareStateHolder.formatShortRemainingTime(60))
        assertEquals("~2 dk", EyeCareStateHolder.formatShortRemainingTime(125))
        assertEquals("~20 dk", EyeCareStateHolder.formatShortRemainingTime(1200))
    }

    @Test
    fun testUpdateChecker_isNewerVersion() {
        assertTrue(UpdateChecker.isNewerVersion("1.1.0", "1.0.0"))
        assertTrue(UpdateChecker.isNewerVersion("2.0.0", "1.9.9"))
        assertTrue(UpdateChecker.isNewerVersion("1.0.1", "1.0.0"))
        assertFalse(UpdateChecker.isNewerVersion("1.0.0", "1.0.0"))
        assertFalse(UpdateChecker.isNewerVersion("1.0.0", "1.1.0"))
        assertFalse(UpdateChecker.isNewerVersion("", "1.0.0"))
    }

    @Test
    fun testEyeCareUiState_formattedRemainingTime() {
        val state = EyeCareUiState(
            currentElapsedSeconds = 90,
            targetDurationSeconds = 1200
        )
        // remaining = 1110 seconds = 18 mins 30 secs
        assertEquals("18:30", state.formattedRemainingTime)
        assertEquals(1110, state.remainingSeconds)
    }
}
