package com.invoiceorganizer.presentation.ui.invoices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.math.BigDecimal

/**
 * ViewModel for InvoicesFragment.
 */
class InvoicesViewModel(
    private val invoiceDao: InvoiceDao
) : ViewModel() {

    private val _invoices = MutableStateFlow<List<Invoice>>(emptyList())
    val invoices: StateFlow<List<Invoice>> = _invoices.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadInvoices()
    }

    /**
     * Load all invoices from database.
     */
    private fun loadInvoices() {
        _isLoading.value = true

        viewModelScope.launch {
            invoiceDao.getAllInvoices().collect { entities ->
                _invoices.value = entities.map { it.toDomainModel() }
                _isLoading.value = false
            }
        }
    }

    /**
     * Refresh invoices list.
     */
    fun refreshInvoices() {
        loadInvoices()
    }

    /**
     * Handle invoice item click.
     */
    fun onInvoiceClick(invoice: Invoice) {
        // TODO: Navigate to invoice detail or edit screen
    }

    /**
     * Handle add new invoice button click.
     */
    fun onAddNewInvoice() {
        // TODO: Navigate to invoice preview/create screen
    }

    /**
     * Get total amount of all invoices.
     */
    fun getTotalAmount(): BigDecimal {
        return _invoices.value.fold(BigDecimal.ZERO) { acc, invoice ->
            acc + invoice.amount
        }
    }

    /**
     * Get count of invoices.
     */
    fun getInvoiceCount(): Int {
        return _invoices.value.size
    }
}
