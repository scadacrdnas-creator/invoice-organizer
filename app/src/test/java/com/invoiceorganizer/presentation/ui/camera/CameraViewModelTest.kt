package com.invoiceorganizer.presentation.ui.camera

import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import java.math.BigDecimal

/**
 * Unit tests for CameraViewModel.
 */
class CameraViewModelTest {

    @Test
    fun constructor_initializesDefaults() {
        // Act
        val viewModel = CameraViewModel()

        // Assert
        assertTrue(viewModel.isCameraReady.value == true)
        assertTrue(viewModel.capturedPhotos.value?.isEmpty() == true)
    }

    @Test
    fun processPhotoWithOcr_setsProcessingState() = runTest {
        // Arrange
        val viewModel = CameraViewModel()
        val photoPath = "/path/to/photo.jpg"

        // Act
        viewModel.processPhotoWithOcr(photoPath)

        // Assert
        assertTrue(viewModel.isProcessingOcr.value == true)
    }

    @Test
    fun processPhotoWithOcr_returnsFalseWhenAlreadyProcessing() {
        // Arrange
        val viewModel = CameraViewModel()
        viewModel._isProcessingOcr.value = true

        // Act
        val result = viewModel.processPhotoWithOcr("/path/to/photo.jpg")

        // Assert
        assertFalse(result)
    }

    @Test
    fun setBatchMode_updatesState() {
        // Arrange
        val viewModel = CameraViewModel()

        // Act
        viewModel.setBatchMode(true)

        // Assert
        assertTrue(viewModel.isBatchMode.value == true)
    }

    @Test
    fun setBatchMode_false_clearsPhotos() {
        // Arrange
        val viewModel = CameraViewModel()
        viewModel._capturedPhotos.value = listOf("photo1.jpg", "photo2.jpg")

        // Act
        viewModel.setBatchMode(false)

        // Assert
        assertTrue(viewModel.capturedPhotos.value?.isEmpty() == true)
    }

    @Test
    fun addPhotoToBatch_addsPhoto() {
        // Arrange
        val viewModel = CameraViewModel()
        viewModel._capturedPhotos.value = emptyList()

        // Act
        viewModel.addPhotoToBatch("photo1.jpg")

        // Assert
        assertEquals(1, viewModel.capturedPhotos.value?.size)
    }

    @Test
    fun clearBatchPhotos_clearsList() {
        // Arrange
        val viewModel = CameraViewModel()
        viewModel._capturedPhotos.value = listOf("photo1.jpg", "photo2.jpg")

        // Act
        viewModel.clearBatchPhotos()

        // Assert
        assertTrue(viewModel.capturedPhotos.value?.isEmpty() == true)
    }

    @Test
    fun getCapturedPhotoCount_returnsCorrectCount() {
        // Arrange
        val viewModel = CameraViewModel()
        viewModel._capturedPhotos.value = listOf("photo1.jpg", "photo2.jpg", "photo3.jpg")

        // Act
        val count = viewModel.getCapturedPhotoCount()

        // Assert
        assertEquals(3, count)
    }

    @Test
    fun removePhotoFromBatch_removesAtIndex() {
        // Arrange
        val viewModel = CameraViewModel()
        viewModel._capturedPhotos.value = listOf("photo1.jpg", "photo2.jpg", "photo3.jpg")

        // Act
        viewModel.removePhotoFromBatch(1)

        // Assert
        assertEquals(2, viewModel.capturedPhotos.value?.size)
        assertTrue(viewModel.capturedPhotos.value?.contains("photo2.jpg") == false)
    }
}
