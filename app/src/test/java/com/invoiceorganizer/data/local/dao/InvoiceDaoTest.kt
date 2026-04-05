package com.invoiceorganizer.data.local.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.invoiceorganizer.data.local.InvoiceDatabase
import com.invoiceorganizer.data.local.entity.InvoiceEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.math.BigDecimal

/**
 * Unit tests for InvoiceDao.
 */
class InvoiceDaoTest {

    private lateinit var database: InvoiceDatabase
    private lateinit var dao: InvoiceDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            InvoiceDatabase::class.java
        ).build()
        dao = database.invoiceDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertInvoice_returnsPositiveId() = runTest {
        // Arrange
        val invoice = InvoiceEntity(
            itemName = "Test Item",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )

        // Act
        val id = dao.insert(invoice)

        // Assert
        assertTrue(id > 0)
    }

    @Test
    fun getInvoiceById_returnsCorrectInvoice() = runTest {
        // Arrange
        val invoice = InvoiceEntity(
            itemName = "Test Item",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )
        val id = dao.insert(invoice)

        // Act
        val result = dao.getInvoiceById(id)

        // Assert
        assertNotNull(result)
        assertEquals("Test Item", result?.itemName)
        assertEquals(BigDecimal("100.00"), result?.amount)
    }

    @Test
    fun getAllInvoicesSortedByDateDescending_returnsCorrectOrder() = runTest {
        // Arrange
        val invoice1 = InvoiceEntity(itemName = "Invoice 1", amount = BigDecimal("10.00"), invoiceDate = "2024-01-10")
        val invoice2 = InvoiceEntity(itemName = "Invoice 2", amount = BigDecimal("20.00"), invoiceDate = "2024-01-15")
        val invoice3 = InvoiceEntity(itemName = "Invoice 3", amount = BigDecimal("30.00"), invoiceDate = "2024-01-12")
        
        dao.insert(invoice1)
        dao.insert(invoice2)
        dao.insert(invoice3)

        // Act
        val result = dao.getAllInvoicesSortedByDateDescending()

        // Assert
        assertEquals(3, result.size)
        assertEquals("Invoice 2", result[0].itemName)  // 2024-01-15
        assertEquals("Invoice 3", result[1].itemName)  // 2024-01-12
        assertEquals("Invoice 1", result[2].itemName)  // 2024-01-10
    }

    @Test
    fun getInvoicesByDateRange_returnsFilteredResults() = runTest {
        // Arrange
        val invoice1 = InvoiceEntity(itemName = "Invoice 1", amount = BigDecimal("10.00"), invoiceDate = "2024-01-10")
        val invoice2 = InvoiceEntity(itemName = "Invoice 2", amount = BigDecimal("20.00"), invoiceDate = "2024-01-15")
        val invoice3 = InvoiceEntity(itemName = "Invoice 3", amount = BigDecimal("30.00"), invoiceDate = "2024-01-20")
        
        dao.insert(invoice1)
        dao.insert(invoice2)
        dao.insert(invoice3)

        // Act
        val result = dao.getInvoicesByDateRange("2024-01-12", "2024-01-18")

        // Assert
        assertEquals(1, result.size)
        assertEquals("Invoice 2", result[0].itemName)
    }

    @Test
    fun deleteInvoice_removesInvoice() = runTest {
        // Arrange
        val invoice = InvoiceEntity(itemName = "Test Item", amount = BigDecimal("100.00"), invoiceDate = "2024-01-15")
        dao.insert(invoice)

        // Act
        dao.delete(invoice)
        val result = dao.getInvoiceById(invoice.id)

        // Assert
        assertNull(result)
    }

    @Test
    fun getCount_returnsCorrectCount() = runTest {
        // Arrange
        dao.insert(InvoiceEntity(itemName = "1", amount = BigDecimal("10.00"), invoiceDate = "2024-01-01"))
        dao.insert(InvoiceEntity(itemName = "2", amount = BigDecimal("20.00"), invoiceDate = "2024-01-02"))

        // Act
        val count = dao.getCount()

        // Assert
        assertEquals(2, count)
    }
}
