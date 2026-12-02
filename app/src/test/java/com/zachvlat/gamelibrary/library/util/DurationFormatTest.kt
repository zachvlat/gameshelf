package com.zachvlat.gamelibrary.library.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DurationFormatTest {

    @Test
    fun hidesMissingOrZeroPlaytime() {
        assertNull(formatMinutes(null))
        assertNull(formatMinutes(0))
    }

    @Test
    fun formatsUnderOneHour() {
        assertEquals("59m", formatMinutes(59))
    }

    @Test
    fun formatsWholeHours() {
        assertEquals("1h", formatMinutes(60))
        assertEquals("25h", formatMinutes(1500))
    }

    @Test
    fun formatsHoursAndMinutes() {
        assertEquals("1h 1m", formatMinutes(61))
        assertEquals("12h 34m", formatMinutes(754))
    }

    @Test
    fun roundsSecondsUpToWholeMinutes() {
        assertNull(secondsToMinutes(null))
        assertNull(secondsToMinutes(0))
        assertEquals(1, secondsToMinutes(1))
        assertEquals(1, secondsToMinutes(60))
        assertEquals(2, secondsToMinutes(61))
        assertEquals(120, secondsToMinutes(7200))
    }
}
