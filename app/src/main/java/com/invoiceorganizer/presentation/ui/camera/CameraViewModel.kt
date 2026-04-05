package com.invoiceorganizer.presentation.ui.camera

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.repository.OcrRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for CameraFragment.
 */
class CameraViewModel(
    private val ocrRepository: OcrRepository
) : ViewModel() {

    private val _isBatchMode = MutableStateFlow(false)
    val isBatchMode: StateFlow<Boolean> = _isBatchMode.asStateFlow()

    private val _capturedPhotos = MutableStateFlow<List<String>>(emptyList())
    val capturedPhotos: StateFlow<List<String>> = _capturedPhotos.asStateFlow()

    private val _isProcessingOcr = MutableStateFlow(false)
    val isProcessingOcr: StateFlow<Boolean> = _isProcessingOcr.asStateFlow()

    /**
     * Set batch mode on or off.
     */
    fun setBatchMode(isBatch: Boolean) {
        _isBatchMode.value = isBatch
        if (!isBatch) {
            clearCapturedPhotos()
        }
    }

    /**
     * Add a photo to the batch list.
     */
    fun addPhotoToBatch(photoPath: String) {
        val currentList = _capturedPhotos.value.toMutableList()
        currentList.add(photoPath)
        _capturedPhotos.value = currentList
    }

    /**
     * Get the count of captured photos.
     */
    fun getCapturedPhotoCount(): Int {
        return _capturedPhotos.value.size
    }

    /**
     * Clear all captured photos.
     */
    fun clearCapturedPhotos() {
        _capturedPhotos.value = emptyList()
    }

    /**
     * Remove a photo from the batch list.
     */
    fun removePhotoFromBatch(photoPath: String) {
        val currentList = _capturedPhotos.value.toMutableList()
        currentList.remove(photoPath)
        _capturedPhotos.value = currentList
    }

    /**
     * Set processing state for OCR.
     */
    fun setProcessingOcr(isProcessing: Boolean) {
        _isProcessingOcr.value = isProcessing
    }

    /**
     * Process captured photo with OCR.
     */
    fun processPhotoWithOcr(photoPath: String) {
        viewModelScope.launch {
            _isProcessingOcr.value = true
            
            try {
                val result = ocrRepository.processInvoiceImage(photoPath)
                
                when (result) {
                    is OcrRepository.OcrAndParseResult.Success -> {
                        // OCR succeeded, emit parsed data
                        _ocrResult.value = result
                    }
                    is OcrRepository.OcrAndParseResult.Error -> {
                        _ocrError.value = result.message
                    }
                    else -> {
                        // Processing state
                    }
                }
            } catch (e: Exception) {
                _ocrError.value = e.message ?: "OCR failed"
            } finally {
                _isProcessingOcr.value = false
            }
        }
    }

    /**
     * Clear OCR result.
     */
    fun clearOcrResult() {
        _ocrResult.value = null
        _ocrError.value = null
    }

    /**
     * Get the latest OCR result.
     */
    fun getLatestOcrResult(): OcrRepository.OcrAndParseResult? {
        return _ocrResult.value
    }
}
