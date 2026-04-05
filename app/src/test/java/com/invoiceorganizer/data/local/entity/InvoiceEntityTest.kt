package com.invoiceorganizer.data.local.entity

import com.invoiceorganizer.domain.model.Invoice
import org.junit.Assert.*
import org.junit.Test
import java.math.BigDecimal

/**
 * Unit tests for InvoiceEntity.
 */
class InvoiceEntityTest {

    @Test
    fun invoiceEntityConstructor_setsAllFields() {
        val itemName = "Test Item"
        val amount = BigDecimal("100.00")
        val invoiceDate = "2024-01-15"

        val entity = InvoiceEntity(itemName, amount, invoiceDate)

        assertEquals(itemName, entity.itemName)
        assertEquals(amount, entity.amount)
        assertEquals(invoiceDate, entity.invoiceDate)
    }

    @Test
    fun toDomainModel_returnsInvoiceWithSameData() {
        val entity = InvoiceEntity(1, "Test Item", BigDecimal("100.00"), "2024-01-15")

        val invoice = entity.toDomainModel()

        assertEquals(entity.id, invoice.id)
        assertEquals(entity.itemName, invoice.itemName)
        assertEquals(entity.amount, invoice.amount)
        assertEquals(entity.invoiceDate, invoice.invoiceDate)
    }

    @Test
    fun toDomainModel_createsNewInstance() {
        val entity = InvoiceEntity(1, "Test Item", BigDecimal("100.00"), "2024-01-15")

        val invoice1 = entity.toDomainModel()
        val invoice2 = entity.toDomainModel()

        assertNotSame(invoice1, invoice2)
        assertEquals(invoice1, invoice2)
    }

    @Test
    fun toEntity_extensionFunction_works() {
        val invoice = Invoice(1, "Test Item", BigDecimal("100.00"), "2024-01-15")

        val entity = invoice.toEntity()

        assertEquals(invoice.id, entity.id)
        assertEquals(invoice.itemName, entity.itemName)
        assertEquals(invoice.amount, entity.amount)
        assertEquals(invoice.invoiceDate, entity.invoiceDate)
    }
}
