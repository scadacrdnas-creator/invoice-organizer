package com.invoiceorganizer.presentation.ui.export

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * ViewModel for Export screen.
 * Manages date range filtering and CSV export functionality.
 */
class ExportViewModel(
    private val invoiceDao: InvoiceDao
) : ViewModel() {

    // Date range selection
    private val _startDate = MutableLiveData<String>()
    val startDate: LiveData<String> = _startDate

    private val _endDate = MutableLiveData<String>()
    val endDate: LiveData<String> = _endDate

    // Filtered invoices
    private val _filteredInvoices = MutableLiveData<List<Invoice>>()
    val filteredInvoices: LiveData<List<Invoice>> = _filteredInvoices

    // Export state
    private val _isExporting = MutableLiveData(false)
    val isExporting: LiveData<Boolean> = _isExporting

    private val _exportResult = MutableLiveData<ExportResult>()
    val exportResult: LiveData<ExportResult> = _exportResult

    init {
        // Set default date range (last 30 days)
        setDefaultDateRange()
    }

    /**
     * Set default date range to last 30 days.
     */
    private fun setDefaultDateRange() {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val today = Date()
        val thirtyDaysAgo = Date(today.time - (30L * 24 * 60 * 60 * 1000))
        
        _endDate.value = dateFormat.format(today)
        _startDate.value = dateFormat.format(thirtyDaysAgo)
    }

    /**
     * Set start date.
     */
    fun setStartDate(date: String) {
        _startDate.value = date
    }

    /**
     * Set end date.
     */
    fun setEndDate(date: String) {
        _endDate.value = date
    }

    /**
     * Filter invoices by date range.
     */
    fun filterInvoicesByDateRange() {
        val startDate = _startDate.value ?: return
        val endDate = _endDate.value ?: return
        
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val invoices = invoiceDao.getInvoicesByDateRange(startDate, endDate)
                // Convert Entity to Domain model
                val invoiceList = invoices.map { it.toDomainModel() }
                _filteredInvoices.postValue(invoiceList)
            } catch (e: Exception) {
                _filteredInvoices.postValue(emptyList())
            }
        }
    }

    /**
     * Export filtered invoices to CSV file.
     * @return File path of the exported CSV file, or null on failure.
     */
    fun exportToCsv(): String? {
        val invoices = _filteredInvoices.value ?: return null
        
        if (invoices.isEmpty()) {
            _exportResult.value = ExportResult.Error("No invoices in selected date range")
            return null
        }

        viewModelScope.launch(Dispatchers.IO) {
            _isExporting.value = true
            
            try {
                // Generate CSV content
                val csvContent = generateCsvContent(invoices)
                
                // Create file in Downloads folder
                val file = saveCsvFile(csvContent)
                
                if (file != null && file.exists()) {
                    _exportResult.value = ExportResult.Success(file.absolutePath, invoices.size)
                } else {
                    _exportResult.value = ExportResult.Error("Failed to create CSV file")
                }
            } catch (e: Exception) {
                _exportResult.value = ExportResult.Error(e.message ?: "Export failed")
            } finally {
                _isExporting.value = false
            }
        }
        
        return null // Will be updated via LiveData
    }

    /**
     * Generate CSV content from invoices.
     */
    private fun generateCsvContent(invoices: List<Invoice>): String {
        val sb = StringBuilder()
        
        // Header row
        sb.appendLine("Item Name,Amount,Invoice Date,ID")
        
        // Data rows
        for (invoice in invoices) {
            // Escape commas and quotes in item name
            val escapedName = escapeCsvField(invoice.itemName)
            sb.appendLine("$escapedName,${invoice.amount},${invoice.invoiceDate},${invoice.id}")
        }
        
        return sb.toString()
    }

    /**
     * Escape a CSV field (handle commas, quotes, newlines).
     */
    private fun escapeCsvField(field: String): String {
        // If field contains comma, quote, or newline, wrap in quotes and escape internal quotes
        if (field.contains(',') || field.contains('"') || field.contains('\n')) {
            return "\"${field.replace("\"", "\"\"")}\""
        }
        return field
    }

    /**
     * Save CSV content to Downloads folder.
     */
    private fun saveCsvFile(content: String): File? {
        val dateFormat = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US)
        val timestamp = dateFormat.format(Date())
        val filename = "invoices_${timestamp}.csv"
        
        // Get Downloads directory
        val downloadsDir = getDownloadsDirectory()
        if (downloadsDir == null) return null
        
        val file = File(downloadsDir, filename)
        
        try {
            FileWriter(file).use { writer ->
                writer.write(content)
            }
            return file
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    /**
     * Get Downloads directory path.
     */
    private fun getDownloadsDirectory(): File? {
        // Try Environment.DIRECTORY_DOWNLOADS first
        val downloadsDir = android.os.Environment.getExternalStoragePublicDirectory(
            android.os.Environment.DIRECTORY_DOWNLOADS
        )
        
        return if (downloadsDir != null && downloadsDir.exists()) {
            downloadsDir
        } else {
            // Fallback to app's external files directory
            null // Will be handled by caller with context
        }
    }

    /**
     * Get filtered invoice count.
     */
    fun getFilteredInvoiceCount(): Int {
        return _filteredInvoices.value?.size ?: 0
    }
}

/**
 * Sealed class representing export result.
 */
sealed class ExportResult {
    data class Success(val filePath: String, val invoiceCount: Int) : ExportResult()
    data class Error(val message: String) : ExportResult()
}
