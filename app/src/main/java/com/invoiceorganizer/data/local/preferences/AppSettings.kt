package com.invoiceorganizer.data.local.preferences

import android.content.Context
import android.content.SharedPreferences

/**
 * App settings manager using SharedPreferences.
 * Stores camera settings, OCR preferences, and other app configurations.
 */
class AppSettings(private val context: Context) {

    companion object {
        private const val PREFS_NAME = "invoice_organizer_settings"
        private const val KEY_CAMERA_RESOLUTION = "camera_resolution"
        private const val KEY_BATCH_MODE_ENABLED = "batch_mode_enabled"
        private const val KEY_AUTO_SAVE_ENABLED = "auto_save_enabled"
        private const val KEY_OCR_LANGUAGE = "ocr_language"
    }

    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    // Camera resolution (default: High)
    var cameraResolution: String
        get() = prefs.getString(KEY_CAMERA_RESOLUTION, "High (12MP)") ?: "High (12MP)"
        set(value) = prefs.edit().putString(KEY_CAMERA_RESOLUTION, value).apply()

    // Batch mode enabled (default: false)
    var batchModeEnabled: Boolean
        get() = prefs.getBoolean(KEY_BATCH_MODE_ENABLED, false)
        set(value) = prefs.edit().putBoolean(KEY_BATCH_MODE_ENABLED, value).apply()

    // Auto-save after preview (default: true)
    var autoSaveEnabled: Boolean
        get() = prefs.getBoolean(KEY_AUTO_SAVE_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_AUTO_SAVE_ENABLED, value).apply()

    // OCR language (default: English)
    var ocrLanguage: String
        get() = prefs.getString(KEY_OCR_LANGUAGE, "English") ?: "English"
        set(value) = prefs.edit().putString(KEY_OCR_LANGUAGE, value).apply()

    /**
     * Clear all settings (useful for testing).
     */
    fun clearAll() {
        prefs.edit().clear().apply()
    }
}
