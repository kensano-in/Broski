package com.verlyn.audio.audio

import org.junit.Assert.assertEquals
import org.junit.Test

class EqBandProfileTest {
    @Test fun nativeFiveBandIndexesAreClamped() {
        assertEquals(0, EqBandProfile.clampIndex(-1, 5))
        assertEquals(4, EqBandProfile.clampIndex(99, 5))
        assertEquals(3, EqBandProfile.nearestAnchorIndex(3600, intArrayOf(60, 230, 910, 3600, 14000)))
    }

    @Test fun dynamicsTenBandIndexesAreClamped() {
        assertEquals(0, EqBandProfile.clampIndex(-1, 10))
        assertEquals(9, EqBandProfile.clampIndex(10, 10))
        assertEquals(9, EqBandProfile.clampIndex(Int.MAX_VALUE, 10))
    }

    @Test fun emptyBandArraysDoNotProduceAnIndex() {
        assertEquals(-1, EqBandProfile.clampIndex(0, 0))
        assertEquals(-1, EqBandProfile.nearestAnchorIndex(1000, intArrayOf()))
    }

    @Test fun gainsArePaddedAndClamped() {
        assertEquals(listOf(-12f, 0f, 12f, 0f, 0f), EqBandProfile.normalize(listOf(-20f, 0f, 20f), 5))
    }
}
