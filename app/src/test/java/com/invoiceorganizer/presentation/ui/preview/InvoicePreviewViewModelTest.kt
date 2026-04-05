package com.invoiceorganizer.presentation.ui.preview

import androidx.lifecycle.SavedStateHandle
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import java.math.BigDecimal

/**
 * Unit tests for InvoicePreviewViewModel.
 */
class InvoicePreviewViewModelTest {

    private lateinit var invoiceDao: InvoiceDao
    private lateinit var viewModel: InvoicePreviewViewModel

    @Test
    fun setInvoice_updatesCurrentInvoice() {
        // Arrange
        invoiceDao = mock(InvoiceDao::class.java)
        viewModel = InvoicePreviewViewModel(invoiceDao)

        val invoice = Invoice(
            id = 1,
            itemName = "Test Item",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )

        // Act
        viewModel.setInvoice(invoice)

        // Assert
        assertEquals(invoice, viewModel.currentInvoice.value)
    }

    @Test
    fun updateItemName_updatesCurrentInvoice() {
        // Arrange
        invoiceDao = mock(InvoiceDao::class.java)
        viewModel = InvoicePreviewViewModel(invoiceDao)

        val invoice = Invoice(
            id = 1,
            itemName = "Old Name",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )
        viewModel.setInvoice(invoice)

        // Act
        viewModel.updateItemName("New Name")

        // Assert
        assertEquals("New Name", viewModel.currentInvoice.value?.itemName)
    }

    @Test
    fun updateAmount_updatesCurrentInvoice() {
        // Arrange
        invoiceDao = mock(InvoiceDao::class.java)
        viewModel = InvoicePreviewViewModel(invoiceDao)

        val invoice = Invoice(
            id = 1,
            itemName = "Test Item",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )
        viewModel.setInvoice(invoice)

        // Act
        viewModel.updateAmount(BigDecimal("200.00"))

        // Assert
        assertEquals(BigDecimal("200.00"), viewModel.currentInvoice.value?.amount)
    }

    @Test
    fun updateInvoiceDate_updatesCurrentInvoice() {
        // Arrange
        invoiceDao = mock(InvoiceDao::class.java)
        viewModel = InvoicePreviewViewModel(invoiceDao)

        val invoice = Invoice(
            id = 1,
            itemName = "Test Item",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )
        viewModel.setInvoice(invoice)

        // Act
        viewModel.updateInvoiceDate("2024-02-20")

        // Assert
        assertEquals("2024-02-20", viewModel.currentInvoice.value?.invoiceDate)
    }

    @Test
    fun getItemName_returnsCurrentItemName() {
        // Arrange
        invoiceDao = mock(InvoiceDao::class.java)
        viewModel = InvoicePreviewViewModel(invoiceDao)

        val invoice = Invoice(
            id = 1,
            itemName = "Test Item",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )
        viewModel.setInvoice(invoice)

        // Act
        val itemName = viewModel.getItemName()

        // Assert
        assertEquals("Test Item", itemName)
    }

    @Test
    fun getAmountString_returnsCurrentAmountAsString() {
        // Arrange
        invoiceDao = mock(InvoiceDao::class.java)
        viewModel = InvoicePreviewViewModel(invoiceDao)

        val invoice = Invoice(
            id = 1,
            itemName = "Test Item",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )
        viewModel.setInvoice(invoice)

        // Act
        val amountString = viewModel.getAmountString()

        // Assert
        assertEquals("100.00", amountString)
    }

    @Test
    fun getInvoiceDate_returnsCurrentInvoiceDate() {
        // Arrange
        invoiceDao = mock(InvoiceDao::class.java)
        viewModel = InvoicePreviewViewModel(invoiceDao)

        val invoice = Invoice(
            id = 1,
            itemName = "Test Item",
            amount = BigDecimal("100.00"),
            invoiceDate = "2024-01-15"
        )
        viewModel.setInvoice(invoice)

        // Act
        val invoiceDate = viewModel.getInvoiceDate()

        // Assert
        assertEquals("2024-01-15", invoiceDate)
    }
}
