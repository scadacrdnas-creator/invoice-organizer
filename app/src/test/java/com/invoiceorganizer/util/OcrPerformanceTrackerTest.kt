package com.invoiceorganizer.util

import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for OcrPerformanceTracker.
 */
class OcrPerformanceTrackerTest {

    @Test
    fun testStartTracking_setsIsTrackingTrue() {
        // Arrange
        val tracker = OcrPerformanceTracker()

        // Act
        tracker.startTracking()

        // Assert
        assertTrue(tracker.isTracking())
    }

    @Test
    fun testStopTracking_returnsPositiveTime() {
        // Arrange
        val tracker = OcrPerformanceTracker()
        tracker.startTracking()
        
        // Small delay to ensure positive time
        try { Thread.sleep(10) } catch (e: InterruptedException) {}

        // Act
        val processingTime = tracker.stopTracking()

        // Assert
        assertTrue("Processing time should be positive", processingTime >= 0L)
    }

    @Test
    fun testStopTracking_setsIsTrackingFalse() {
        // Arrange
        val tracker = OcrPerformanceTracker()
        tracker.startTracking()

        // Act
        tracker.stopTracking()

        // Assert
        assertFalse(tracker.isTracking())
    }

    @Test
    fun testReset_clearsState() {
        // Arrange
        val tracker = OcrPerformanceTracker()
        tracker.startTracking()

        // Act
        tracker.reset()

        // Assert
        assertFalse(tracker.isTracking())
    }

    @Test
    fun testStopTrackingWithoutStart_returnsZero() {
        // Arrange
        val tracker = OcrPerformanceTracker()

        // Act
        val processingTime = tracker.stopTracking()

        // Assert
        assertEquals(0L, processingTime)
    }
}
