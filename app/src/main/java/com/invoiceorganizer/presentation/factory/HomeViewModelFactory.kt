package com.invoiceorganizer.presentation.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.presentation.ui.home.HomeViewModel

/**
 * Factory for creating HomeViewModel instances.
 */
class HomeViewModelFactory(
    private val invoiceDao: InvoiceDao
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(invoiceDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
