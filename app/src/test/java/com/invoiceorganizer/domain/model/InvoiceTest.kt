package com.invoiceorganizer.domain.model

import org.junit.Assert.*
import org.junit.Test
import java.math.BigDecimal

/**
 * Unit tests for Invoice domain model.
 */
class InvoiceTest {

    @Test
    fun invoiceConstructor_setsAllFields() {
        val id = 1L
        val itemName = "Test Item"
        val amount = BigDecimal("100.00")
        val invoiceDate = "2024-01-15"

        val invoice = Invoice(id, itemName, amount, invoiceDate)

        assertEquals(id, invoice.id)
        assertEquals(itemName, invoice.itemName)
        assertEquals(amount, invoice.amount)
        assertEquals(invoiceDate, invoice.invoiceDate)
    }

    @Test
    fun invoiceToString_returnsFormattedString() {
        val invoice = Invoice(1, "Test Item", BigDecimal("100.00"), "2024-01-15")

        val string = invoice.toString()

        assertTrue(string.contains("Test Item"))
        assertTrue(string.contains("100.00"))
    }

    @Test
    fun invoiceEquals_sameObjectsAreEqual() {
        val invoice1 = Invoice(1, "Test Item", BigDecimal("100.00"), "2024-01-15")
        val invoice2 = Invoice(1, "Test Item", BigDecimal("100.00"), "2024-01-15")

        assertEquals(invoice1, invoice2)
    }

    @Test
    fun invoiceEquals_differentIdsAreNotEqual() {
        val invoice1 = Invoice(1, "Test Item", BigDecimal("100.00"), "2024-01-15")
        val invoice2 = Invoice(2, "Test Item", BigDecimal("100.00"), "2024-01-15")

        assertNotEquals(invoice1, invoice2)
    }

    @Test
    fun invoiceHashCode_consistent() {
        val invoice = Invoice(1, "Test Item", BigDecimal("100.00"), "2024-01-15")

        val hash1 = invoice.hashCode()
        val hash2 = invoice.hashCode()

        assertEquals(hash1, hash2)
    }

    @Test
    fun formatAmount_returnsCurrencyString() {
        val invoice = Invoice(1, "Test Item", BigDecimal("100.00"), "2024-01-15")

        val formatted = invoice.formatAmount()

        assertTrue(formatted.startsWith("\$"))
        assertTrue(formatted.contains("100.00"))
    }
}
