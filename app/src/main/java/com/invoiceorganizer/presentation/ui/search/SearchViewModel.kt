package com.invoiceorganizer.presentation.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.usecase.SearchInvoices
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel for SearchFragment.
 */
class SearchViewModel(
    private val invoiceDao: InvoiceDao
) : ViewModel() {

    private val searchUseCase = SearchInvoices(invoiceDao)

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<com.invoiceorganizer.domain.model.Invoice>>(emptyList())
    val searchResults: StateFlow<List<com.invoiceorganizer.domain.model.Invoice>> = _searchResults.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    private val _sortBy = MutableStateFlow<SortOption>(SortOption.DEFAULT)
    val sortBy: StateFlow<SortOption> = _sortBy.asStateFlow()

    /**
     * Sort options.
     */
    enum class SortOption {
        DEFAULT,  // Date descending (newest first)
        DATE_ASC,   // Date ascending (oldest first)
        DATE_DESC,  // Date descending (newest first)
        AMOUNT_ASC, // Amount ascending (lowest first)
        AMOUNT_DESC // Amount descending (highest first)
    }

    /**
     * Search invoices by query.
     */
    fun search(query: String) {
        _searchQuery.update { query }
        _isSearching.value = true

        viewModelScope.launch {
            searchUseCase.searchByName(query).collect { invoices ->
                _searchResults.value = invoices
                _isSearching.value = false
            }
        }
    }

    /**
     * Clear search query and results.
     */
    fun clearSearch() {
        _searchQuery.update { "" }
        _searchResults.value = emptyList()
    }

    /**
     * Sort by amount (descending).
     */
    fun sortByAmount() {
        _sortBy.update { SortOption.AMOUNT_DESC }
        viewModelScope.launch {
            searchUseCase.getInvoicesSortedByAmount().collect { invoices ->
                _searchResults.value = invoices
            }
        }
    }

    /**
     * Sort by date (descending).
     */
    fun sortByDate() {
        _sortBy.update { SortOption.DATE_DESC }
        viewModelScope.launch {
            searchUseCase.getInvoicesSortedByDate().collect { invoices ->
                _searchResults.value = invoices
            }
        }
    }

    /**
     * Get recent invoices.
     */
    fun getRecentInvoices(limit: Int = 20) {
        viewModelScope.launch {
            searchUseCase.getRecentInvoices(limit).collect { invoices ->
                _searchResults.value = invoices
            }
        }
    }
}
