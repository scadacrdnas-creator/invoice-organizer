package com.invoiceorganizer.presentation.ui.export

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.local.dao.InvoiceDao

/**
 * Factory for creating ExportViewModel with dependency injection.
 */
class ExportViewModelFactory(
    private val invoiceDao: InvoiceDao
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ExportViewModel::class.java)) {
            return ExportViewModel(invoiceDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
