package com.invoiceorganizer.presentation.ui.settings

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.invoiceorganizer.data.local.preferences.AppSettings

/**
 * ViewModel for Settings screen.
 * Manages camera settings, OCR language selection, and app preferences.
 */
class SettingsViewModel(
    private val appSettings: AppSettings
) : ViewModel() {

    // Camera resolution setting
    private val _cameraResolution = MutableLiveData<String>()
    val cameraResolution: LiveData<String> = _cameraResolution

    // Batch mode enabled/disabled
    private val _batchModeEnabled = MutableLiveData(false)
    val batchModeEnabled: LiveData<Boolean> = _batchModeEnabled

    // Auto-save after preview
    private val _autoSaveEnabled = MutableLiveData(true)
    val autoSaveEnabled: LiveData<Boolean> = _autoSaveEnabled

    // OCR language (simplified for now)
    private val _ocrLanguage = MutableLiveData<String>()
    val ocrLanguage: LiveData<String> = _ocrLanguage

    // App version info
    private val _appVersion = MutableLiveData<String>()
    val appVersion: LiveData<String> = _appVersion

    init {
        loadSettings()
    }

    /**
     * Load all settings from storage.
     */
    private fun loadSettings() {
        _cameraResolution.value = appSettings.cameraResolution
        _batchModeEnabled.value = appSettings.batchModeEnabled
        _autoSaveEnabled.value = appSettings.autoSaveEnabled
        _ocrLanguage.value = appSettings.ocrLanguage
        _appVersion.value = "1.0.0" // TODO: Read from BuildConfig
    }

    /**
     * Set camera resolution.
     */
    fun setCameraResolution(resolution: String) {
        appSettings.cameraResolution = resolution
        _cameraResolution.value = resolution
    }

    /**
     * Toggle batch mode.
     */
    fun toggleBatchMode(enabled: Boolean) {
        appSettings.batchModeEnabled = enabled
        _batchModeEnabled.value = enabled
    }

    /**
     * Toggle auto-save.
     */
    fun toggleAutoSave(enabled: Boolean) {
        appSettings.autoSaveEnabled = enabled
        _autoSaveEnabled.value = enabled
    }

    /**
     * Set OCR language.
     */
    fun setOcrLanguage(language: String) {
        appSettings.ocrLanguage = language
        _ocrLanguage.value = language
    }

    /**
     * Get available camera resolutions.
     */
    fun getCameraResolutions(): List<String> {
        return listOf("High (12MP)", "Medium (8MP)", "Low (4MP)")
    }

    /**
     * Get available OCR languages.
     */
    fun getOcrLanguages(): List<String> {
        return listOf("English", "Simplified Chinese", "Traditional Chinese")
    }
}
