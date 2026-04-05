package com.invoiceorganizer.presentation.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.local.dao.InvoiceDao

/**
 * Factory for creating HomeViewModel instances.
 */
class HomeViewModelFactory(
    private val invoiceDao: InvoiceDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(invoiceDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
