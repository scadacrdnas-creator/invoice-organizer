package com.invoiceorganizer.util

import android.util.Log
import java.text.SimpleDateFormat
import java.util.*

/**
 * Performance monitoring utility for tracking app metrics.
 * Monitors OCR processing time, app cold start time, and memory usage.
 */
object PerformanceMonitor {
    
    private const val TAG = "PerformanceMonitor"
    
    // Performance thresholds
    const val OCR_TIME_THRESHOLD_MS = 3000L  // 3 seconds
    const val COLD_START_TIME_THRESHOLD_MS = 2000L  // 2 seconds
    const val MEMORY_USAGE_THRESHOLD_MB = 100  // 100 MB during batch capture
    
    // Date format for logs
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)
    
    /**
     * Record app cold start time.
     * Call this in Application.onCreate() or MainActivity.onCreate()
     */
    fun recordColdStartTime(coldStartTimeMs: Long) {
        val status = if (coldStartTimeMs <= COLD_START_TIME_THRESHOLD_MS) "✅ PASS" else "❌ FAIL"
        Log.d(TAG, "[$status] Cold Start Time: ${coldStartTimeMs}ms (threshold: ${COLD_START_TIME_THRESHOLD_MS}ms)")
    }
    
    /**
     * Record OCR processing time for a single photo.
     */
    fun recordOcrProcessingTime(photoId: String, processingTimeMs: Long) {
        val status = if (processingTimeMs <= OCR_TIME_THRESHOLD_MS) "✅ PASS" else "❌ FAIL"
        Log.d(TAG, "[$status] OCR Processing Time for $photoId: ${processingTimeMs}ms (threshold: ${OCR_TIME_THRESHOLD_MS}ms)")
    }
    
    /**
     * Record memory usage during batch capture.
     */
    fun recordMemoryUsage(phase: String, usedMemoryMb: Int, totalMemoryMb: Int) {
        val usagePercent = (usedMemoryMb * 100 / totalMemoryMb).coerceAtMost(100)
        val status = if (usedMemoryMb <= MEMORY_USAGE_THRESHOLD_MB) "✅ PASS" else "❌ FAIL"
        Log.d(TAG, "[$status] Memory Usage ($phase): ${usedMemoryMb}MB / ${totalMemoryMb}MB (${usagePercent}%)")
    }
    
    /**
     * Get formatted timestamp for logging.
     */
    fun getTimestamp(): String {
        return dateFormat.format(Date())
    }
    
    /**
     * Log performance summary.
     */
    fun logPerformanceSummary(
        coldStartTimeMs: Long,
        avgOcrTimeMs: Long,
        maxMemoryUsageMb: Int
    ) {
        Log.d(TAG, "\n" + "=".repeat(50))
        Log.d(TAG, "PERFORMANCE SUMMARY")
        Log.d(TAG, "=".repeat(50))
        Log.d(TAG, "Cold Start Time:     ${coldStartTimeMs}ms ${if (coldStartTimeMs <= COLD_START_TIME_THRESHOLD_MS) "✅" else "❌"}")
        Log.d(TAG, "Avg OCR Time:        ${avgOcrTimeMs}ms ${if (avgOcrTimeMs <= OCR_TIME_THRESHOLD_MS) "✅" else "❌"}")
        Log.d(TAG, "Max Memory Usage:    ${maxMemoryUsageMb}MB ${if (maxMemoryUsageMb <= MEMORY_USAGE_THRESHOLD_MB) "✅" else "❌"}")
        Log.d(TAG, "=".repeat(50) + "\n")
    }
}
