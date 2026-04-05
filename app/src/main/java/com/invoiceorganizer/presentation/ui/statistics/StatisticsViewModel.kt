package com.invoiceorganizer.presentation.ui.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.usecase.SearchInvoices
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.math.BigDecimal

/**
 * ViewModel for StatisticsFragment.
 */
class StatisticsViewModel(
    private val invoiceDao: InvoiceDao
) : ViewModel() {

    private val searchUseCase = SearchInvoices(invoiceDao)

    data class Statistics(
        val totalCount: Int = 0,
        val totalAmount: BigDecimal = BigDecimal.ZERO,
        val averageAmount: BigDecimal = BigDecimal.ZERO,
        val minAmount: BigDecimal = BigDecimal.ZERO,
        val maxAmount: BigDecimal = BigDecimal.ZERO
    )

    private val _statistics = MutableStateFlow(Statistics())
    val statistics: StateFlow<Statistics> = _statistics.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadStatistics()
    }

    /**
     * Load statistics from database.
     */
    private fun loadStatistics() {
        _isLoading.value = true

        viewModelScope.launch {
            searchUseCase.getStatistics().collect { stats ->
                _statistics.value = Statistics(
                    totalCount = stats.totalCount,
                    totalAmount = stats.totalAmount,
                    averageAmount = stats.averageAmount,
                    minAmount = stats.minAmount,
                    maxAmount = stats.maxAmount
                )
                _isLoading.value = false
            }
        }
    }

    /**
     * Refresh statistics.
     */
    fun refreshStatistics() {
        loadStatistics()
    }
}
