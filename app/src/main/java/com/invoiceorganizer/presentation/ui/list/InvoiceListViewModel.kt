package com.invoiceorganizer.presentation.ui.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * ViewModel for Invoice List screen.
 * Manages the list of invoices with sorting and refresh capabilities.
 */
class InvoiceListViewModel(
    private val invoiceDao: InvoiceDao
) : ViewModel() {

    private val _invoices = MutableLiveData<List<Invoice>>()
    val invoices: LiveData<List<Invoice>> = _invoices

    private val _isRefreshing = MutableLiveData(false)
    val isRefreshing: LiveData<Boolean> = _isRefreshing

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadInvoices()
    }

    /**
     * Load all invoices from database, sorted by date descending (newest first).
     */
    fun loadInvoices() {
        viewModelScope.launch(Dispatchers.IO) {
            _isLoading.value = true
            try {
                val invoiceList = invoiceDao.getAllInvoicesSortedByDateDescending()
                _invoices.postValue(invoiceList.map { it.toDomainModel() })
            } finally {
                _isLoading.value = false
                _isRefreshing.value = false
            }
        }
    }

    /**
     * Refresh invoices (called on pull-to-refresh).
     */
    fun refreshInvoices() {
        _isRefreshing.value = true
        loadInvoices()
    }

    /**
     * Delete an invoice from the list.
     */
    fun deleteInvoice(invoice: Invoice) {
        viewModelScope.launch(Dispatchers.IO) {
            invoiceDao.delete(invoice.toEntity())
            // Reload to reflect deletion
            loadInvoices()
        }
    }

    /**
     * Get invoice count.
     */
    fun getInvoiceCount(): Int {
        return _invoices.value?.size ?: 0
    }
}
