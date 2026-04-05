package com.invoiceorganizer.presentation.ui.export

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
 * Unit tests for ExportViewModel.
 */
class ExportViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var mockInvoiceDao: InvoiceDao
    private lateinit var viewModel: ExportViewModel

    @Before
    fun setup() {
        mockInvoiceDao = mockk()
        viewModel = ExportViewModel(mockInvoiceDao)
    }

    @Test
    fun setDefaultDateRange_setsLast30Days() = runTest {
        // The default date range should be set in init{}
        // End date should be today (or close to it)
        // Start date should be ~30 days ago
        
        val endDate = viewModel.endDate.value
        val startDate = viewModel.startDate.value
        
        assertNotNull(endDate)
        assertNotNull(startDate)
        
        // Format should be yyyy-MM-dd
        assertTrue(endDate!!.length == 10)
        assertTrue(startDate!!.length == 10)
    }

    @Test
    fun filterInvoicesByDateRange_callsDaoAndUpdatesFilteredInvoices() = runTest {
        // Arrange
        val mockEntities = listOf(
            mockk<com.invoiceorganizer.data.local.entity.InvoiceEntity>().apply {
                every { toDomainModel() } returns Invoice(1, "Item 1", BigDecimal("10.00"), "2024-01-15")
            }
        )
        every { mockInvoiceDao.getInvoicesByDateRange(any(), any()) } returns mockEntities

        // Set date range
        viewModel.setStartDate("2024-01-01")
        viewModel.setEndDate("2024-01-31")

        // Act
        viewModel.filterInvoicesByDateRange()

        // Assert
        waitUntilIdle()
        assertEquals(1, viewModel.filteredInvoices.value?.size)
        verify(exactly = 1) { mockInvoiceDao.getInvoicesByDateRange("2024-01-01", "2024-01-31") }
    }

    @Test
    fun exportToCsv_withEmptyList_returnsError() = runTest {
        // Arrange
        every { mockInvoiceDao.getInvoicesByDateRange(any(), any()) } returns emptyList()
        viewModel.filterInvoicesByDateRange()
        waitUntilIdle()

        // Act
        val result = viewModel.exportToCsv()

        // Assert
        assertNull(result)
        assertTrue(viewModel.exportResult.value is ExportResult.Error)
    }

    @Test
    fun exportToCsv_withInvoices_setsIsExportingTrue() = runTest {
        // Arrange
        val mockEntities = listOf(
            mockk<com.invoiceorganizer.data.local.entity.InvoiceEntity>().apply {
                every { toDomainModel() } returns Invoice(1, "Item 1", BigDecimal("10.00"), "2024-01-15")
            }
        )
        every { mockInvoiceDao.getInvoicesByDateRange(any(), any()) } returns mockEntities
        viewModel.filterInvoicesByDateRange()
        waitUntilIdle()

        // Act
        viewModel.exportToCsv()

        // Assert - isExporting should be true during export
        assertTrue(viewModel.isExporting.value == true)
    }

    @Test
    fun getFilteredInvoiceCount_returnsCorrectCount() = runTest {
        // Arrange
        val mockEntities = listOf(
            mockk<com.invoiceorganizer.data.local.entity.InvoiceEntity>().apply {
                every { toDomainModel() } returns Invoice(1, "Item 1", BigDecimal("10.00"), "2024-01-15")
            },
            mockk<com.invoiceorganizer.data.local.entity.InvoiceEntity>().apply {
                every { toDomainModel() } returns Invoice(2, "Item 2", BigDecimal("20.00"), "2024-01-16")
            }
        )
        every { mockInvoiceDao.getInvoicesByDateRange(any(), any()) } returns mockEntities
        viewModel.filterInvoicesByDateRange()
        waitUntilIdle()

        // Act
        val count = viewModel.getFilteredInvoiceCount()

        // Assert
        assertEquals(2, count)
    }
}
