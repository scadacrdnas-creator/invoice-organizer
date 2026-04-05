package com.invoiceorganizer.presentation.ui.list

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import io.mockk.*
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.math.BigDecimal

/**
 * Unit tests for InvoiceListViewModel.
 */
class InvoiceListViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var mockInvoiceDao: InvoiceDao
    private lateinit var viewModel: InvoiceListViewModel

    @Before
    fun setup() {
        mockInvoiceDao = mockk()
        viewModel = InvoiceListViewModel(mockInvoiceDao)
    }

    @Test
    fun getInvoices_returnsAllInvoicesFromDao() = runTest {
        // Arrange
        val mockEntities = listOf(
            mockk<com.invoiceorganizer.data.local.entity.InvoiceEntity>().apply {
                every { toDomainModel() } returns Invoice(1, "Item 1", BigDecimal("10.00"), "2024-01-15")
            },
            mockk<com.invoiceorganizer.data.local.entity.InvoiceEntity>().apply {
                every { toDomainModel() } returns Invoice(2, "Item 2", BigDecimal("20.00"), "2024-01-14")
            }
        )
        every { mockInvoiceDao.getAllInvoicesSortedByDateDescending() } returns mockEntities

        // Act
        viewModel.getInvoices()

        // Assert
        waitUntilIdle()
        assertEquals(2, viewModel.invoices.value?.size)
        verify(exactly = 1) { mockInvoiceDao.getAllInvoicesSortedByDateDescending() }
    }

    @Test
    fun getInvoices_returnsEmptyListWhenNoInvoices() = runTest {
        // Arrange
        every { mockInvoiceDao.getAllInvoicesSortedByDateDescending() } returns emptyList()

        // Act
        viewModel.getInvoices()

        // Assert
        waitUntilIdle()
        assertEquals(0, viewModel.invoices.value?.size)
    }

    @Test
    fun refreshInvoices_callsGetInvoices() = runTest {
        // Arrange
        val mockEntities = listOf(
            mockk<com.invoiceorganizer.data.local.entity.InvoiceEntity>().apply {
                every { toDomainModel() } returns Invoice(1, "Item 1", BigDecimal("10.00"), "2024-01-15")
            }
        )
        every { mockInvoiceDao.getAllInvoicesSortedByDateDescending() } returns mockEntities

        // Act
        viewModel.refreshInvoices()

        // Assert
        waitUntilIdle()
        assertEquals(1, viewModel.invoices.value?.size)
        verify(exactly = 2) { mockInvoiceDao.getAllInvoicesSortedByDateDescending() }
    }

    @Test
    fun deleteInvoice_removesInvoiceFromList() = runTest {
        // Arrange
        val invoice = Invoice(1, "Item 1", BigDecimal("10.00"), "2024-01-15")
        val mockEntities = listOf(
            mockk<com.invoiceorganizer.data.local.entity.InvoiceEntity>().apply {
                every { toDomainModel() } returns invoice
            }
        )
        every { mockInvoiceDao.getAllInvoicesSortedByDateDescending() } returns mockEntities
        every { mockInvoiceDao.delete(any()) } returns 1

        viewModel.getInvoices()
        waitUntilIdle()

        // Act
        viewModel.deleteInvoice(invoice)

        // Assert
        verify(exactly = 1) { mockInvoiceDao.delete(any()) }
    }
}
