package com.invoiceorganizer.util

import android.app.ActivityManager
import android.content.Context
import android.util.Log

/**
 * Monitors memory usage of the app.
 * Provides current memory usage and available memory information.
 */
class MemoryMonitor(private val context: Context) {
    
    companion object {
        private const val TAG = "MemoryMonitor"
    }

    private val activityManager: ActivityManager by lazy {
        context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
    }

    /**
     * Get current memory usage in megabytes.
     */
    fun getCurrentMemoryUsageMb(): Int {
        val runtime = Runtime.getRuntime()
        val usedMemory = runtime.totalMemory() - runtime.freeMemory()
        return (usedMemory / 1024 / 1024).toInt()
    }

    /**
     * Get total available memory in megabytes.
     */
    fun getTotalMemoryMb(): Int {
        val runtime = Runtime.getRuntime()
        return (runtime.totalMemory() / 1024 / 1024).toInt()
    }

    /**
     * Get max memory in megabytes.
     */
    fun getMaxMemoryMb(): Int {
        val runtime = Runtime.getRuntime()
        return (runtime.maxMemory() / 1024 / 1024).toInt()
    }

    /**
     * Get memory usage percentage.
     */
    fun getMemoryUsagePercent(): Int {
        val used = getCurrentMemoryUsageMb()
        val total = getTotalMemoryMb()
        return if (total > 0) (used * 100 / total).coerceAtMost(100) else 0
    }

    /**
     * Get app memory info.
     */
    fun getAppMemoryInfo(): ActivityManager.RunningAppProcessInfo? {
        val myPid = android.os.Process.myPid()
        return activityManager.runningAppProcesses.find { it.pid == myPid }
    }

    /**
     * Log current memory status.
     */
    fun logMemoryStatus(phase: String = "") {
        val usedMb = getCurrentMemoryUsageMb()
        val totalMb = getTotalMemoryMb()
        val maxMb = getMaxMemoryMb()
        val percent = getMemoryUsagePercent()
        
        val phaseInfo = if (phase.isNotEmpty()) " ($phase)" else ""
        Log.d(TAG, "Memory$phaseInfo: ${usedMb}MB / ${totalMb}MB (${percent}%) - Max: ${maxMb}MB")
    }

    /**
     * Check if memory usage is above threshold.
     */
    fun isMemoryAboveThreshold(thresholdMb: Int): Boolean {
        return getCurrentMemoryUsageMb() > thresholdMb
    }

    /**
     * Suggest garbage collection and return freed memory in MB.
     */
    fun suggestGarbageCollection(): Int {
        val before = getCurrentMemoryUsageMb()
        Runtime.getRuntime().gc()
        val after = getCurrentMemoryUsageMb()
        val freed = before - after
        
        if (freed > 0) {
            Log.d(TAG, "GC freed ${freed}MB")
        }
        return freed
    }
}
