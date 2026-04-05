package com.invoiceorganizer.presentation.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.repository.OcrRepository
import com.invoiceorganizer.domain.usecase.ParseInvoiceData
import com.invoiceorganizer.domain.usecase.RecognizeInvoiceText
import com.invoiceorganizer.presentation.ui.camera.CameraViewModel

/**
 * Factory for creating CameraViewModel instances.
 */
class CameraViewModelFactory(
    private val recognizeInvoiceText: RecognizeInvoiceText,
    private val parseInvoiceData: ParseInvoiceData
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CameraViewModel::class.java)) {
            val ocrRepository = OcrRepository(recognizeInvoiceText, parseInvoiceData)
            return CameraViewModel(ocrRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
