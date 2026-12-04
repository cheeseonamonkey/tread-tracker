package dev.treadtracker.app.data

import dev.treadtracker.app.util.Dates

internal object CounterDelta {
    fun between(previous: Long, previousAt: Long, raw: Long, now: Long,
                previousBoot: Int, boot: Int): Int {
        if (previous < 0 || raw < previous || previousBoot != boot) return 0
        // Without a boot identity, retain the conservative same-day fallback.
        if (boot < 0 && Dates.dayStart(previousAt) != Dates.dayStart(now)) return 0
        return (raw - previous).coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
    }
}
