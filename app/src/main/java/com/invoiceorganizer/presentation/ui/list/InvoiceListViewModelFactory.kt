package com.invoiceorganizer.presentation.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.local.dao.InvoiceDao

/**
 * Factory for creating InvoiceListViewModel with dependency injection.
 */
class InvoiceListViewModelFactory(
    private val invoiceDao: InvoiceDao
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(InvoiceListViewModel::class.java)) {
            return InvoiceListViewModel(invoiceDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
