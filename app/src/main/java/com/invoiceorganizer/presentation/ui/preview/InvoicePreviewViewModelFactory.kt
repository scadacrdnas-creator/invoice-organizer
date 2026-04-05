package com.invoiceorganizer.presentation.ui.preview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.local.dao.InvoiceDao

/**
 * Factory for creating InvoicePreviewViewModel instances.
 */
class InvoicePreviewViewModelFactory(
    private val invoiceDao: InvoiceDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(InvoicePreviewViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return InvoicePreviewViewModel(invoiceDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
