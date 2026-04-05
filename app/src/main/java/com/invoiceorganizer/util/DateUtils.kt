package com.invoiceorganizer.util

import java.text.SimpleDateFormat
import java.util.*

/**
 * Utility object for date operations.
 */
object DateUtils {

    private const val DATE_FORMAT = "yyyy-MM-dd"
    private const val DISPLAY_DATE_FORMAT = "MMM dd, yyyy"
    private const val FILENAME_DATE_FORMAT = "yyyyMMdd_HHmmss"

    /**
     * Get current date as string.
     */
    fun getCurrentDate(): String {
        return SimpleDateFormat(DATE_FORMAT, Locale.US).format(Date())
    }

    /**
     * Format date for display.
     */
    fun formatDateForDisplay(dateString: String): String {
        try {
            val inputFormat = SimpleDateFormat(DATE_FORMAT, Locale.US)
            val outputFormat = SimpleDateFormat(DISPLAY_DATE_FORMAT, Locale.US)
            val date = inputFormat.parse(dateString)
            return date?.let { outputFormat.format(it) } ?: dateString
        } catch (e: Exception) {
            return dateString
        }
    }

    /**
     * Generate filename timestamp.
     */
    fun getFilenameTimestamp(): String {
        return SimpleDateFormat(FILENAME_DATE_FORMAT, Locale.US).format(Date())
    }

    /**
     * Parse date string to Date object.
     */
    fun parseDate(dateString: String): Date? {
        return try {
            SimpleDateFormat(DATE_FORMAT, Locale.US).parse(dateString)
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Compare two date strings.
     * Returns negative if date1 < date2, zero if equal, positive if date1 > date2
     */
    fun compareDates(date1: String, date2: String): Int {
        return date1.compareTo(date2)
    }

    /**
     * Check if date is today.
     */
    fun isToday(dateString: String): Boolean {
        return dateString == getCurrentDate()
    }

    /**
     * Check if date is this month.
     */
    fun isThisMonth(dateString: String): Boolean {
        val currentDate = getCurrentDate()
        return dateString.startsWith(currentDate.substring(0, 7)) // Compare yyyy-MM
    }

    /**
     * Get date range for this week.
     */
    fun getThisWeekDateRange(): Pair<String, String> {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
        val startDate = SimpleDateFormat(DATE_FORMAT, Locale.US).format(calendar.time)
        
        calendar.add(Calendar.DAY_OF_WEEK, 6)
        val endDate = SimpleDateFormat(DATE_FORMAT, Locale.US).format(calendar.time)
        
        return Pair(startDate, endDate)
    }

    /**
     * Get date range for this month.
     */
    fun getThisMonthDateRange(): Pair<String, String> {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        val startDate = SimpleDateFormat(DATE_FORMAT, Locale.US).format(calendar.time)
        
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
        val endDate = SimpleDateFormat(DATE_FORMAT, Locale.US).format(calendar.time)
        
        return Pair(startDate, endDate)
    }
}
