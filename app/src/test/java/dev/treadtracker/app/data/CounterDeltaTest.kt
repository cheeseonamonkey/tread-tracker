package dev.treadtracker.app.data

import dev.treadtracker.app.util.Dates
import org.junit.Assert.assertEquals
import org.junit.Test

class CounterDeltaTest {
    private val today = Dates.today()
    private val yesterday = Dates.addDays(today, -1)

    @Test fun sameDayDelta() {
        assertEquals(42, CounterDelta.between(500, today, 542, today + 120_000, 7, 7))
    }

    @Test fun firstReadingIsBaseline() {
        assertEquals(0, CounterDelta.between(-1, -1, 500, today, -1, 7))
    }

    @Test fun sensorResetStartsNewBaseline() {
        assertEquals(0, CounterDelta.between(500, today, 10, today + 600_000, 7, 7))
    }

    @Test fun crossingMidnightPreservesSameBootSteps() {
        assertEquals(300, CounterDelta.between(500, yesterday, 800, today + 60_000, 7, 7))
    }

    @Test fun rebootEvenWithLargerCounterStartsNewBaseline() {
        assertEquals(0, CounterDelta.between(500, today, 800, today + 60_000, 7, 8))
    }

    @Test fun unknownBootRetainsConservativeFallback() {
        assertEquals(0, CounterDelta.between(500, yesterday, 800, today, -1, -1))
        assertEquals(300, CounterDelta.between(500, today, 800, today + 60_000, -1, -1))
        assertEquals(0, CounterDelta.between(500, today, 800, today + 60_000, -1, 7))
    }

    @Test fun validLargeCounterGapIsNotSilentlyClipped() {
        assertEquals(200_000, CounterDelta.between(0, today, 200_000, today + 60_000, 7, 7))
    }
}
