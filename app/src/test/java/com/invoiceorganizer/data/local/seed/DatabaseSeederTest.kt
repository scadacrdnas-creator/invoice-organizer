package com.invoiceorganizer.data.local.seed

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.invoiceorganizer.data.local.InvoiceDatabase
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for DatabaseSeeder.
 */
class DatabaseSeederTest {

    private lateinit var database: InvoiceDatabase
    private lateinit var seeder: DatabaseSeeder

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            InvoiceDatabase::class.java
        ).build()
        
        seeder = DatabaseSeeder(ApplicationProvider.getApplicationContext())
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun createSampleInvoices_returnsTenInvoices() = runTest {
        val invoices = seeder.createSampleInvoices()

        assertEquals(10, invoices.size)
    }

    @Test
    fun createSampleInvoices_containsExpectedItems() = runTest {
        val invoices = seeder.createSampleInvoices()

        val itemNames = invoices.map { it.itemName }
        assertTrue(itemNames.any { it.contains("Amazon") })
        assertTrue(itemNames.any { it.contains("Starbucks") })
        assertTrue(itemNames.any { it.contains("Apple Store") })
    }

    @Test
    fun createSampleInvoices_datesInRange() = runTest {
        val invoices = seeder.createSampleInvoices()

        for (invoice in invoices) {
            assertTrue("Date should start with 2024-01", 
                invoice.invoiceDate.startsWith("2024-01"))
        }
    }

    @Test
    fun createSampleInvoices_amountsArePositive() = runTest {
        val invoices = seeder.createSampleInvoices()

        for (invoice in invoices) {
            assertTrue("Amount should be positive for ${invoice.itemName}", 
                invoice.amount.compareTo(java.math.BigDecimal.ZERO) > 0)
        }
    }
}
