package com.warbler.data.model.weather

import org.junit.Assert.assertEquals
import org.junit.Test

class ConversionMoonTest {
    @Test
    fun getMoonPhaseName_returnsCorrectPhaseNames() {
        assertEquals("New Moon", Conversion.getMoonPhaseName(0.0))
        assertEquals("New Moon", Conversion.getMoonPhaseName(1.0))
        assertEquals("Waxing Crescent", Conversion.getMoonPhaseName(0.12))
        assertEquals("First Quarter Moon", Conversion.getMoonPhaseName(0.25))
        assertEquals("Waxing Gibbous", Conversion.getMoonPhaseName(0.35))
        assertEquals("Full Moon", Conversion.getMoonPhaseName(0.5))
        assertEquals("Waning Gibbous", Conversion.getMoonPhaseName(0.65))
        assertEquals("Last Quarter Moon", Conversion.getMoonPhaseName(0.75))
        assertEquals("Waning Crescent", Conversion.getMoonPhaseName(0.85))
        assertEquals("Unknown", Conversion.getMoonPhaseName(-0.1))
        assertEquals("Unknown", Conversion.getMoonPhaseName(1.1))
    }

    @Test
    fun getMoonIllumination_returnsCorrectIlluminationPercentage() {
        assertEquals("0%", Conversion.getMoonIllumination(0.0))
        assertEquals("0%", Conversion.getMoonIllumination(1.0))
        assertEquals("15%", Conversion.getMoonIllumination(0.125))
        assertEquals("50%", Conversion.getMoonIllumination(0.25))
        assertEquals("85%", Conversion.getMoonIllumination(0.375))
        assertEquals("100%", Conversion.getMoonIllumination(0.5))
        assertEquals("85%", Conversion.getMoonIllumination(0.625))
        assertEquals("50%", Conversion.getMoonIllumination(0.75))
        assertEquals("15%", Conversion.getMoonIllumination(0.875))
        assertEquals("0%", Conversion.getMoonIllumination(-0.5))
        assertEquals("0%", Conversion.getMoonIllumination(1.5))
    }

    @Test
    fun getMoonIlluminationPercentage_returnsCorrectIntegers() {
        assertEquals(0, Conversion.getMoonIlluminationPercentage(0.0))
        assertEquals(0, Conversion.getMoonIlluminationPercentage(1.0))
        assertEquals(15, Conversion.getMoonIlluminationPercentage(0.125))
        assertEquals(50, Conversion.getMoonIlluminationPercentage(0.25))
        assertEquals(85, Conversion.getMoonIlluminationPercentage(0.375))
        assertEquals(100, Conversion.getMoonIlluminationPercentage(0.5))
        assertEquals(85, Conversion.getMoonIlluminationPercentage(0.625))
        assertEquals(50, Conversion.getMoonIlluminationPercentage(0.75))
        assertEquals(15, Conversion.getMoonIlluminationPercentage(0.875))
    }

    @Test
    fun getTimeFromTimeStamp_handlesZeroTimestamp() {
        assertEquals("--", Conversion.getTimeFromTimeStamp(0L, 0L))
        assertEquals("--", Conversion.getTimeFromTimeStamp(0L, -18000L))
        assertEquals("--", Conversion.getTimeFromTimeStamp(-1L, 0L))
    }
}
