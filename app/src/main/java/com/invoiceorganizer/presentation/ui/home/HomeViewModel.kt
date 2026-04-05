package com.invoiceorganizer.presentation.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.math.BigDecimal

/**
 * ViewModel for HomeFragment.
 */
class HomeViewModel(
    private val invoiceDao: InvoiceDao
) : ViewModel() {

    /**
     * Get all invoices as a Flow.
     */
    fun getAllInvoices(): Flow<List<Invoice>> {
        return invoiceDao.getAllInvoices().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    /**
     * Get total count of invoices.
     */
    fun getTotalCount(): Flow<Int> {
        return invoiceDao.getCountFlow().map { it.toInt() }
    }

    /**
     * Get total amount of all invoices.
     */
    fun getTotalAmount(): Flow<BigDecimal?> {
        return invoiceDao.getTotalAmountFlow()
    }

    /**
     * Refresh invoice statistics.
     */
    fun refreshStatistics() {
        viewModelScope.launch {
            // Trigger data refresh if needed
        }
    }
}

// Extension functions for DAO to support Flow operations
private fun InvoiceDao.getCountFlow(): Flow<Long> {
    return getAllInvoices().map { it.size.toLong() }
}

private fun InvoiceDao.getTotalAmountFlow(): Flow<BigDecimal?> {
    return getAllInvoices().map { invoices ->
        invoices.fold(BigDecimal.ZERO) { total, invoice ->
            total + invoice.amount
        }
    }
}
