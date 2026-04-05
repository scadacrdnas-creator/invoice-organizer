package com.invoiceorganizer.data.local.preferences

import android.content.Context
import android.content.SharedPreferences
import io.mockk.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for AppSettings.
 */
class AppSettingsTest {

    private lateinit var mockContext: Context
    private lateinit var mockPrefs: SharedPreferences
    private lateinit var mockEditor: SharedPreferences.Editor
    private lateinit var appSettings: AppSettings

    @Before
    fun setup() {
        mockContext = mockk()
        mockPrefs = mockk()
        mockEditor = mockk()
        
        every { mockContext.getSharedPreferences(any(), any()) } returns mockPrefs
        every { mockPrefs.edit() } returns mockEditor
        every { mockEditor.apply() } returns mockEditor
        
        appSettings = AppSettings(mockContext)
    }

    @Test
    fun cameraResolution_returnsDefaultValue() {
        // Arrange
        every { mockPrefs.getString(any(), any()) } returns null

        // Act
        val resolution = appSettings.cameraResolution

        // Assert
        assertEquals("High (12MP)", resolution)
    }

    @Test
    fun cameraResolution_setsValue() {
        // Act
        appSettings.cameraResolution = "Medium (8MP)"

        // Assert
        verify(exactly = 1) { mockPrefs.edit() }
        verify(exactly = 1) { mockEditor.putString("camera_resolution", "Medium (8MP)") }
    }

    @Test
    fun batchModeEnabled_returnsDefaultFalse() {
        // Arrange
        every { mockPrefs.getBoolean(any(), any()) } returns false

        // Act
        val enabled = appSettings.batchModeEnabled

        // Assert
        assertFalse(enabled)
    }

    @Test
    fun batchModeEnabled_setsValue() {
        // Act
        appSettings.batchModeEnabled = true

        // Assert
        verify(exactly = 1) { mockEditor.putBoolean("batch_mode_enabled", true) }
    }

    @Test
    fun autoSaveEnabled_returnsDefaultTrue() {
        // Arrange
        every { mockPrefs.getBoolean(any(), any()) } returns true

        // Act
        val enabled = appSettings.autoSaveEnabled

        // Assert
        assertTrue(enabled)
    }

    @Test
    fun ocrLanguage_returnsDefaultValue() {
        // Arrange
        every { mockPrefs.getString(any(), any()) } returns null

        // Act
        val language = appSettings.ocrLanguage

        // Assert
        assertEquals("English", language)
    }

    @Test
    fun clearAll_clearsPreferences() {
        // Act
        appSettings.clearAll()

        // Assert
        verify(exactly = 1) { mockPrefs.edit() }
        verify(exactly = 1) { mockEditor.clear() }
    }
}
