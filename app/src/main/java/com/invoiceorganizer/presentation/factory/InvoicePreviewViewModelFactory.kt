package com.invoiceorganizer.presentation.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.presentation.ui.preview.InvoicePreviewViewModel

/**
 * Factory for creating InvoicePreviewViewModel instances.
 */
class InvoicePreviewViewModelFactory(
    private val invoiceDao: InvoiceDao
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(InvoicePreviewViewModel::class.java)) {
            return InvoicePreviewViewModel(invoiceDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
