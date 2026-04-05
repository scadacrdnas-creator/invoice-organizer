package com.invoiceorganizer.data.local.dao

import androidx.room.*
import com.invoiceorganizer.data.local.entity.InvoiceEntity
import kotlinx.coroutines.flow.Flow
import java.math.BigDecimal

/**
 * Data Access Object for Invoice entity.
 */
@Dao
interface InvoiceDao {

    /**
     * Get all invoices ordered by date descending.
     */
    @Query("SELECT * FROM invoices ORDER BY invoiceDate DESC")
    fun getAllInvoices(): Flow<List<InvoiceEntity>>

    /**
     * Get all invoices as a list (eager loading).
     */
    @Query("SELECT * FROM invoices ORDER BY invoiceDate DESC")
    suspend fun getAllInvoicesList(): List<InvoiceEntity>

    /**
     * Get invoice by ID.
     */
    @Query("SELECT * FROM invoices WHERE id = :id")
    suspend fun getInvoiceById(id: Long): InvoiceEntity?

    /**
     * Get invoices by date range.
     */
    @Query("SELECT * FROM invoices WHERE invoiceDate >= :startDate AND invoiceDate <= :endDate ORDER BY invoiceDate DESC")
    suspend fun getInvoicesByDateRange(startDate: String, endDate: String): List<InvoiceEntity>

    /**
     * Get invoices by item name (contains).
     */
    @Query("SELECT * FROM invoices WHERE itemName LIKE '%' || :query || '%' ORDER BY invoiceDate DESC")
    suspend fun searchInvoices(query: String): List<InvoiceEntity>

    /**
     * Insert a new invoice.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(invoice: InvoiceEntity): Long

    /**
     * Update an existing invoice.
     */
    @Update
    suspend fun update(invoice: InvoiceEntity)

    /**
     * Delete an invoice.
     */
    @Delete
    suspend fun delete(invoice: InvoiceEntity)

    /**
     * Delete all invoices.
     */
    @Query("DELETE FROM invoices")
    suspend fun deleteAll()

    /**
     * Get total count of invoices.
     */
    @Query("SELECT COUNT(*) FROM invoices")
    suspend fun getCount(): Int

    /**
     * Get total amount of all invoices.
     */
    @Query("SELECT SUM(amount) FROM invoices")
    suspend fun getTotalAmount(): BigDecimal?

    /**
     * Get total count as Flow.
     */
    @Query("SELECT COUNT(*) FROM invoices")
    fun getCountFlow(): Flow<Long>

    /**
     * Get total amount as Flow.
     */
    @Query("SELECT SUM(amount) FROM invoices")
    fun getTotalAmountFlow(): Flow<BigDecimal?>

    /**
     * Search invoices by item name (Flow).
     */
    @Query("SELECT * FROM invoices WHERE itemName LIKE :query ORDER BY invoiceDate DESC")
    fun searchByName(query: String): Flow<List<InvoiceEntity>>

    /**
     * Get invoices within date range (Flow).
     */
    @Query("SELECT * FROM invoices WHERE invoiceDate >= :startDate AND invoiceDate <= :endDate ORDER BY invoiceDate DESC")
    fun getInvoicesByDateRange(startDate: String, endDate: String): Flow<List<InvoiceEntity>>

    /**
     * Get invoices within amount range (Flow).
     */
    @Query("SELECT * FROM invoices WHERE amount >= :minAmount AND amount <= :maxAmount ORDER BY amount DESC")
    fun getInvoicesByAmountRange(minAmount: BigDecimal, maxAmount: BigDecimal): Flow<List<InvoiceEntity>>

    /**
     * Get recent invoices (Flow).
     */
    @Query("SELECT * FROM invoices ORDER BY invoiceDate DESC LIMIT :limit")
    fun getRecentInvoices(limit: Int): Flow<List<InvoiceEntity>>

    /**
     * Get all invoices sorted by amount (descending) (Flow).
     */
    @Query("SELECT * FROM invoices ORDER BY amount DESC")
    fun getInvoicesSortedByAmount(): Flow<List<InvoiceEntity>>

    /**
     * Get all invoices sorted by date (newest first) (Flow).
     */
    @Query("SELECT * FROM invoices ORDER BY invoiceDate DESC")
    fun getInvoicesSortedByDate(): Flow<List<InvoiceEntity>>
}
