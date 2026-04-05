package com.invoiceorganizer.data.repository

import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.data.local.entity.InvoiceEntity
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.math.BigDecimal

/**
 * Repository for invoice data.
 */
class InvoiceRepository(
    private val invoiceDao: InvoiceDao
) {

    /**
     * Get all invoices as a Flow.
     */
    fun getAllInvoices(): Flow<List<Invoice>> {
        return invoiceDao.getAllInvoices().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    /**
     * Get all invoices as a list.
     */
    suspend fun getAllInvoicesList(): List<Invoice> {
        return invoiceDao.getAllInvoicesList().map { it.toDomainModel() }
    }

    /**
     * Get invoice by ID.
     */
    suspend fun getInvoiceById(id: Long): Invoice? {
        return invoiceDao.getInvoiceById(id)?.toDomainModel()
    }

    /**
     * Get invoices by date range.
     */
    suspend fun getInvoicesByDateRange(startDate: String, endDate: String): List<Invoice> {
        return invoiceDao.getInvoicesByDateRange(startDate, endDate).map { it.toDomainModel() }
    }

    /**
     * Search invoices by item name.
     */
    suspend fun searchInvoices(query: String): List<Invoice> {
        return invoiceDao.searchInvoices(query).map { it.toDomainModel() }
    }

    /**
     * Insert a new invoice.
     */
    suspend fun insert(invoice: Invoice): Long {
        return invoiceDao.insert(invoice.toEntity())
    }

    /**
     * Update an existing invoice.
     */
    suspend fun update(invoice: Invoice) {
        invoiceDao.update(invoice.toEntity())
    }

    /**
     * Delete an invoice.
     */
    suspend fun delete(invoice: Invoice) {
        invoiceDao.delete(invoice.toEntity())
    }

    /**
     * Delete all invoices.
     */
    suspend fun deleteAll() {
        invoiceDao.deleteAll()
    }

    /**
     * Get total count of invoices.
     */
    suspend fun getCount(): Int {
        return invoiceDao.getCount()
    }

    /**
     * Get total amount of all invoices.
     */
    suspend fun getTotalAmount(): BigDecimal? {
        return invoiceDao.getTotalAmount()
    }
}
