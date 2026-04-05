package com.invoiceorganizer.presentation.ui.settings

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.invoiceorganizer.data.local.preferences.AppSettings
import io.mockk.*
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/**
 * Unit tests for SettingsViewModel.
 */
class SettingsViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var mockAppSettings: AppSettings
    private lateinit var viewModel: SettingsViewModel

    @Before
    fun setup() {
        mockAppSettings = mockk(relaxed = true)
        every { mockAppSettings.cameraResolution } returns "High (12MP)"
        every { mockAppSettings.batchModeEnabled } returns false
        every { mockAppSettings.autoSaveEnabled } returns true
        every { mockAppSettings.ocrLanguage } returns "English"
        viewModel = SettingsViewModel(mockAppSettings)
    }

    @Test
    fun init_loadsDefaultSettings() = runTest {
        // Act & Assert - settings should be loaded in init{}
        assertEquals("High (12MP)", viewModel.cameraResolution.value)
        assertFalse(viewModel.batchModeEnabled.value!!)
        assertTrue(viewModel.autoSaveEnabled.value!!)
        assertEquals("English", viewModel.ocrLanguage.value)
    }

    @Test
    fun setCameraResolution_updatesValue() = runTest {
        // Act
        viewModel.setCameraResolution("Medium (8MP)")

        // Assert
        assertEquals("Medium (8MP)", viewModel.cameraResolution.value)
        verify(exactly = 1) { mockAppSettings.cameraResolution = "Medium (8MP)" }
    }

    @Test
    fun toggleBatchMode_updatesValue() = runTest {
        // Act
        viewModel.toggleBatchMode(true)

        // Assert
        assertTrue(viewModel.batchModeEnabled.value!!)
        verify(exactly = 1) { mockAppSettings.batchModeEnabled = true }
    }

    @Test
    fun toggleAutoSave_updatesValue() = runTest {
        // Act
        viewModel.toggleAutoSave(false)

        // Assert
        assertFalse(viewModel.autoSaveEnabled.value!!)
        verify(exactly = 1) { mockAppSettings.autoSaveEnabled = false }
    }

    @Test
    fun setOcrLanguage_updatesValue() = runTest {
        // Act
        viewModel.setOcrLanguage("Simplified Chinese")

        // Assert
        assertEquals("Simplified Chinese", viewModel.ocrLanguage.value)
        verify(exactly = 1) { mockAppSettings.ocrLanguage = "Simplified Chinese" }
    }

    @Test
    fun getCameraResolutions_returnsThreeOptions() = runTest {
        // Act
        val resolutions = viewModel.getCameraResolutions()

        // Assert
        assertEquals(3, resolutions.size)
        assertTrue(resolutions.contains("High (12MP)"))
        assertTrue(resolutions.contains("Medium (8MP)"))
        assertTrue(resolutions.contains("Low (4MP)"))
    }

    @Test
    fun getOcrLanguages_returnsThreeOptions() = runTest {
        // Act
        val languages = viewModel.getOcrLanguages()

        // Assert
        assertEquals(3, languages.size)
        assertTrue(languages.contains("English"))
        assertTrue(languages.contains("Simplified Chinese"))
        assertTrue(languages.contains("Traditional Chinese"))
    }
}
