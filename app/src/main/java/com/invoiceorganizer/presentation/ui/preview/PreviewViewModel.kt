package com.invoiceorganizer.presentation.ui.preview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.math.BigDecimal

/**
 * ViewModel for PreviewFragment.
 */
class PreviewViewModel(
    private val invoiceDao: InvoiceDao
) : ViewModel() {

    private val _itemName = MutableStateFlow<String?>(null)
    val itemName: StateFlow<String?> = _itemName.asStateFlow()

    private val _amount = MutableStateFlow<BigDecimal?>(null)
    val amount: StateFlow<BigDecimal?> = _amount.asStateFlow()

    private val _imagePath = MutableStateFlow("")
    val imagePath: StateFlow<String> = _imagePath.asStateFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    /**
     * Set initial invoice data from OCR.
     */
    fun setInvoiceData(imagePath: String, itemName: String?, amount: String?) {
        _imagePath.value = imagePath
        _itemName.value = itemName
        
        if (!amount.isNullOrEmpty()) {
            try {
                _amount.value = BigDecimal(amount)
            } catch (e: NumberFormatException) {
                _amount.value = null
            }
        }
    }

    /**
     * Save invoice to database.
     */
    fun saveInvoice(itemName: String, amountString: String) {
        _isSaving.value = true

        viewModelScope.launch {
            try {
                val amount = BigDecimal(amountString)
                
                val invoiceEntity = com.invoiceorganizer.data.local.entity.InvoiceEntity(
                    id = 0L, // Auto-generated
                    itemName = itemName,
                    amount = amount,
                    invoiceDate = java.text.SimpleDateFormat(
                        "yyyy-MM-dd",
                        java.util.Locale.getDefault()
                    ).format(java.util.Date())
                )

                invoiceDao.insert(invoiceEntity)
                
                // Navigate back or show success message
                _isSaving.value = false
            } catch (e: Exception) {
                e.printStackTrace()
                _isSaving.value = false
            }
        }
    }

    /**
     * Handle discard action.
     */
    fun onDiscard() {
        // Navigate back without saving
    }
}
