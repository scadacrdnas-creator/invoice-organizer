package com.invoiceorganizer.util

import android.os.SystemClock
import android.util.Log

/**
 * Tracks OCR processing performance metrics.
 * Records start/end times and calculates processing duration.
 */
class OcrPerformanceTracker {
    
    companion object {
        private const val TAG = "OcrPerformanceTracker"
    }

    private var startTime: Long = 0
    private var isTracking = false

    /**
     * Start tracking OCR processing time.
     */
    fun startTracking() {
        startTime = SystemClock.elapsedRealtime()
        isTracking = true
        Log.d(TAG, "OCR tracking started")
    }

    /**
     * Stop tracking and return processing time in milliseconds.
     */
    fun stopTracking(): Long {
        if (!isTracking) {
            Log.w(TAG, "stopTracking called without startTracking")
            return 0L
        }
        
        val endTime = SystemClock.elapsedRealtime()
        val processingTime = endTime - startTime
        isTracking = false
        
        Log.d(TAG, "OCR processing time: ${processingTime}ms")
        return processingTime
    }

    /**
     * Check if currently tracking.
     */
    fun isTracking(): Boolean = isTracking

    /**
     * Reset tracker state.
     */
    fun reset() {
        startTime = 0
        isTracking = false
    }
}
