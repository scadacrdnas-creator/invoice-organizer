package com.invoiceorganizer.presentation.ui.preview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.data.local.entity.InvoiceEntity
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.math.BigDecimal

/**
 * ViewModel for InvoicePreviewFragment.
 */
class InvoicePreviewViewModel(
    private val invoiceDao: InvoiceDao
) : ViewModel() {

    sealed class SaveResult {
        data class Success(val id: Long) : SaveResult()
        data class Error(val message: String) : SaveResult()
    }

    private val _currentInvoice = MutableStateFlow<Invoice?>(null)
    val currentInvoice: StateFlow<Invoice?> = _currentInvoice.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    private val _saveResult = MutableStateFlow<SaveResult?>(null)
    val saveResult: StateFlow<SaveResult?> = _saveResult.asStateFlow()

    /**
     * Set the current invoice for preview/editing.
     */
    fun setInvoice(invoice: Invoice) {
        _currentInvoice.value = invoice
    }

    /**
     * Update invoice field.
     */
    fun updateItemName(itemName: String) {
        _currentInvoice.value?.let { invoice ->
            _currentInvoice.value = invoice.copy(itemName = itemName)
        }
    }

    fun updateAmount(amount: BigDecimal) {
        _currentInvoice.value?.let { invoice ->
            _currentInvoice.value = invoice.copy(amount = amount)
        }
    }

    fun updateInvoiceDate(invoiceDate: String) {
        _currentInvoice.value?.let { invoice ->
            _currentInvoice.value = invoice.copy(invoiceDate = invoiceDate)
        }
    }

    /**
     * Save the current invoice to database.
     */
    fun saveInvoice() {
        val invoice = _currentInvoice.value ?: return

        viewModelScope.launch {
            _isSaving.value = true

            try {
                // Validate invoice data
                if (invoice.itemName.isBlank()) {
                    _saveResult.value = SaveResult.Error("Item name cannot be empty")
                    _isSaving.value = false
                    return@launch
                }

                if (invoice.amount.compareTo(BigDecimal.ZERO) <= 0) {
                    _saveResult.value = SaveResult.Error("Amount must be greater than zero")
                    _isSaving.value = false
                    return@launch
                }

                if (invoice.invoiceDate.isBlank()) {
                    _saveResult.value = SaveResult.Error("Invoice date cannot be empty")
                    _isSaving.value = false
                    return@launch
                }

                // Convert to entity and save
                val entity = invoice.toEntity()
                val id = invoiceDao.insert(entity)

                _saveResult.value = SaveResult.Success(id)
            } catch (e: Exception) {
                _saveResult.value = SaveResult.Error(e.message ?: "Failed to save invoice")
            } finally {
                _isSaving.value = false
            }
        }
    }

    /**
     * Clear save result.
     */
    fun clearSaveResult() {
        _saveResult.value = null
    }
}
