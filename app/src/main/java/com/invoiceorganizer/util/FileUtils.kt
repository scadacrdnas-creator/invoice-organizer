package com.invoiceorganizer.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

/**
 * Utility object for file operations.
 */
object FileUtils {

    /**
     * Image format for captured photos.
     */
    const val IMAGE_FORMAT = "jpg"

    /**
     * Get the invoices directory in external cache.
     */
    fun getInvoicesDirectory(context: Context): File {
        val dir = File(context.externalCacheDir, "invoices")
        if (!dir.exists()) {
            dir.mkdirs()
        }
        return dir
    }

    /**
     * Generate a unique file name for captured photo.
     */
    fun generatePhotoFileName(): String {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
            .format(Date())
        val uuid = UUID.randomUUID().toString().substring(0, 8)
        return "invoice_${timestamp}_${uuid}"
    }

    /**
     * Generate a file for captured photo.
     */
    fun createPhotoFile(context: Context): File {
        val directory = getInvoicesDirectory(context)
        val fileName = generatePhotoFileName()
        return File(directory, "${fileName}.$IMAGE_FORMAT")
    }

    /**
     * Save bitmap to file.
     */
    fun saveBitmapToFile(bitmap: Bitmap, file: File): Boolean {
        return try {
            val outputStream = FileOutputStream(file)
            bitmap.compress(Bitmap.CompressFormat.JPEG, 95, outputStream)
            outputStream.flush()
            outputStream.close()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Delete old photos (older than specified days).
     */
    fun deleteOldPhotos(context: Context, olderThanDays: Int = 7): Int {
        val directory = getInvoicesDirectory(context)
        val currentTime = System.currentTimeMillis()
        val thresholdTime = currentTime - (olderThanDays * 24 * 60 * 60 * 1000L)

        var deletedCount = 0

        directory.listFiles()?.forEach { file ->
            if (file.isFile && file.extension.lowercase() == IMAGE_FORMAT) {
                if (file.lastModified() < thresholdTime) {
                    if (file.delete()) {
                        deletedCount++
                    }
                }
            }
        }

        return deletedCount
    }

    /**
     * Get total size of photos in bytes.
     */
    fun getPhotosTotalSize(context: Context): Long {
        val directory = getInvoicesDirectory(context)
        var totalSize = 0L

        directory.listFiles()?.forEach { file ->
            if (file.isFile && file.extension.lowercase() == IMAGE_FORMAT) {
                totalSize += file.length()
            }
        }

        return totalSize
    }

    /**
     * Format bytes to human readable string.
     */
    fun formatBytes(bytes: Long): String {
        return when {
            bytes < 1024 -> "$bytes B"
            bytes < 1024 * 1024 -> "${bytes / 1024} KB"
            bytes < 1024 * 1024 * 1024 -> "${bytes / (1024 * 1024)} MB"
            else -> "${bytes / (1024 * 1024 * 1024)} GB"
        }
    }

    /**
     * Get count of photos in directory.
     */
    fun getPhotosCount(context: Context): Int {
        val directory = getInvoicesDirectory(context)
        return directory.listFiles { file ->
            file.isFile && file.extension.lowercase() == IMAGE_FORMAT
        }?.size ?: 0
    }
}
