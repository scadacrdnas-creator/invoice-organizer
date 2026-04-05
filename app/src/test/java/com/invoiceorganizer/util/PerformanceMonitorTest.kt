package com.invoiceorganizer.util

import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for PerformanceMonitor.
 */
class PerformanceMonitorTest {

    @Test
    fun testOcrTimeThreshold_Pass() {
        // Arrange
        val processingTimeMs = 2500L

        // Act & Assert
        assertTrue("Should pass when time is below threshold", 
            processingTimeMs <= PerformanceMonitor.OCR_TIME_THRESHOLD_MS)
    }

    @Test
    fun testOcrTimeThreshold_Fail() {
        // Arrange
        val processingTimeMs = 3500L

        // Act & Assert
        assertFalse("Should fail when time is above threshold", 
            processingTimeMs <= PerformanceMonitor.OCR_TIME_THRESHOLD_MS)
    }

    @Test
    fun testColdStartThreshold_Pass() {
        // Arrange
        val coldStartTimeMs = 1500L

        // Act & Assert
        assertTrue("Should pass when time is below threshold", 
            coldStartTimeMs <= PerformanceMonitor.COLD_START_TIME_THRESHOLD_MS)
    }

    @Test
    fun testColdStartThreshold_Fail() {
        // Arrange
        val coldStartTimeMs = 2500L

        // Act & Assert
        assertFalse("Should fail when time is above threshold", 
            coldStartTimeMs <= PerformanceMonitor.COLD_START_TIME_THRESHOLD_MS)
    }

    @Test
    fun testMemoryUsageThreshold_Pass() {
        // Arrange
        val usedMemoryMb = 80

        // Act & Assert
        assertTrue("Should pass when memory is below threshold", 
            usedMemoryMb <= PerformanceMonitor.MEMORY_USAGE_THRESHOLD_MB)
    }

    @Test
    fun testMemoryUsageThreshold_Fail() {
        // Arrange
        val usedMemoryMb = 120

        // Act & Assert
        assertFalse("Should fail when memory is above threshold", 
            usedMemoryMb <= PerformanceMonitor.MEMORY_USAGE_THRESHOLD_MB)
    }

    @Test
    fun testGetTimestamp_ReturnsFormattedString() {
        // Act
        val timestamp = PerformanceMonitor.getTimestamp()

        // Assert
        assertNotNull(timestamp)
        assertTrue("Timestamp should contain date and time", 
            timestamp.contains("-") && timestamp.contains(":"))
    }
}
