package com.invoiceorganizer.domain.usecase

import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.math.BigDecimal

/**
 * Use case for searching invoices.
 */
class SearchInvoices(
    private val invoiceDao: InvoiceDao
) {

    /**
     * Search results with pagination support.
     */
    data class SearchResult(
        val invoices: List<Invoice>,
        val totalCount: Int,
        val hasMore: Boolean
    )

    companion object {
        const val DEFAULT_PAGE_SIZE = 20
    }

    /**
     * Search invoices by item name.
     */
    fun searchByName(query: String): Flow<List<Invoice>> {
        if (query.isBlank()) {
            return invoiceDao.getAllInvoices()
        }

        val searchPattern = "%${query.trim()}%"
        return invoiceDao.searchByName(searchPattern).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    /**
     * Search invoices by date range.
     */
    fun searchByDateRange(startDate: String, endDate: String): Flow<List<Invoice>> {
        return invoiceDao.getInvoicesByDateRange(startDate, endDate).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    /**
     * Search invoices by amount range.
     */
    fun searchByAmountRange(minAmount: BigDecimal, maxAmount: BigDecimal): Flow<List<Invoice>> {
        return invoiceDao.getInvoicesByAmountRange(minAmount, maxAmount).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    /**
     * Get recent invoices (last N).
     */
    fun getRecentInvoices(limit: Int = DEFAULT_PAGE_SIZE): Flow<List<Invoice>> {
        return invoiceDao.getRecentInvoices(limit).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    /**
     * Get invoices sorted by amount (descending).
     */
    fun getInvoicesSortedByAmount(): Flow<List<Invoice>> {
        return invoiceDao.getInvoicesSortedByAmount().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    /**
     * Get invoices sorted by date (newest first).
     */
    fun getInvoicesSortedByDate(): Flow<List<Invoice>> {
        return invoiceDao.getInvoicesSortedByDate().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    /**
     * Get statistics summary.
     */
    fun getStatistics(): Flow<Statistics> {
        return invoiceDao.getAllInvoices().map { invoices ->
            val domainInvoices = invoices.map { it.toDomainModel() }
            
            Statistics(
                totalCount = domainInvoices.size,
                totalAmount = domainInvoices.fold(BigDecimal.ZERO) { acc, invoice ->
                    acc + invoice.amount
                },
                averageAmount = if (domainInvoices.isNotEmpty()) {
                    domainInvoices.map { it.amount }.fold(BigDecimal.ZERO) { acc, amount ->
                        acc + amount
                    } / domainInvoices.size
                } else BigDecimal.ZERO,
                minAmount = domainInvoices.minByOrNull { it.amount }?.amount ?: BigDecimal.ZERO,
                maxAmount = domainInvoices.maxByOrNull { it.amount }?.amount ?: BigDecimal.ZERO
            )
        }
    }

    /**
     * Statistics data class.
     */
    data class Statistics(
        val totalCount: Int,
        val totalAmount: BigDecimal,
        val averageAmount: BigDecimal,
        val minAmount: BigDecimal,
        val maxAmount: BigDecimal
    )
}
