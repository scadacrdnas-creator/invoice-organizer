package com.invoiceorganizer.presentation.ui.export

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.invoiceorganizer.R
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.databinding.FragmentExportBinding
import kotlinx.coroutines.launch
import java.io.File

/**
 * Fragment for exporting invoices to CSV.
 * Supports date range filtering and share via Android Share Intent.
 */
class ExportFragment : Fragment() {

    private var _binding: FragmentExportBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ExportViewModel by viewModels {
        ExportViewModelFactory(requireActivity().applicationClass.get())
    }

    // Date picker launchers
    private val startDatePickerLauncher = registerForActivityResult(
        ActivityResultContracts.PickDate()
    ) { dateMillis ->
        dateMillis?.let { 
            val date = java.util.Date(it)
            val formattedDate = android.text.format.DateFormat.format("yyyy-MM-dd", date).toString()
            viewModel.setStartDate(formattedDate)
            binding.etStartDate.setText(formattedDate)
        }
    }

    private val endDatePickerLauncher = registerForActivityResult(
        ActivityResultContracts.PickDate()
    ) { dateMillis ->
        dateMillis?.let { 
            val date = java.util.Date(it)
            val formattedDate = android.text.format.DateFormat.format("yyyy-MM-dd", date).toString()
            viewModel.setEndDate(formattedDate)
            binding.etEndDate.setText(formattedDate)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUi()
        observeViewModel()
    }

    private fun setupUi() {
        // Set up date pickers
        binding.etStartDate.setOnClickListener {
            val now = System.currentTimeMillis()
            startDatePickerLauncher.launch(now)
        }

        binding.etEndDate.setOnClickListener {
            val now = System.currentTimeMillis()
            endDatePickerLauncher.launch(now)
        }

        // Filter button
        binding.btnFilter.setOnClickListener {
            viewModel.filterInvoicesByDateRange()
        }

        // Export button
        binding.btnExport.setOnClickListener {
            viewModel.exportToCsv()
        }

        // Set initial date values in text fields
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.startDate.collect { date ->
                    date?.let { binding.etStartDate.setText(it) }
                }
            }
            
            viewModel.endDate.collect { date ->
                date?.let { binding.etEndDate.setText(it) }
            }
        }
    }

    private fun observeViewModel() {
        // Observe filtered invoices count
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.filteredInvoices.collect { invoiceList ->
                    val count = invoiceList.size
                    binding.tvInvoiceCount.text = "$count invoice(s) found"
                    
                    // Enable/disable export button
                    binding.btnExport.isEnabled = count > 0
                    if (count == 0) {
                        binding.btnExport.alpha = 0.5f
                    } else {
                        binding.btnExport.alpha = 1.0f
                    }
                }
            }
        }

        // Observe export state
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isExporting.collect { isExporting ->
                    binding.btnExport.isEnabled = !isExporting
                    binding.progressBar.visibility = if (isExporting) View.VISIBLE else View.GONE
                }
            }
        }

        // Observe export result
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.exportResult.collect { result ->
                    when (result) {
                        is ExportResult.Success -> {
                            onExportSuccess(result.filePath, result.invoiceCount)
                        }
                        is ExportResult.Error -> {
                            onExportError(result.message)
                        }
                    }
                }
            }
        }
    }

    private fun onExportSuccess(filePath: String, invoiceCount: Int) {
        Toast.makeText(
            requireContext(),
            "Exported $invoiceCount invoice(s) to CSV",
            Toast.LENGTH_LONG
        ).show()

        // Show share dialog
        showShareDialog(filePath, invoiceCount)
    }

    private fun onExportError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show()
    }

    private fun showShareDialog(filePath: String, invoiceCount: Int) {
        AlertDialog.Builder(requireContext())
            .setTitle("Export Complete")
            .setMessage("$invoiceCount invoice(s) exported to Downloads folder.")
            .setPositiveButton("Share") { _, _ ->
                shareFile(filePath)
            }
            .setNegativeButton("Done", null)
            .show()
    }

    private fun shareFile(filePath: String) {
        val file = File(filePath)
        
        // Create URI using FileProvider
        val fileUri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.fileprovider",
            file
        )
        
        // Create share intent
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, fileUri)
            putExtra(Intent.EXTRA_SUBJECT, "Invoices Export")
            putExtra(Intent.EXTRA_TEXT, "Please find the attached invoice export.")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        
        try {
            startActivity(Intent.createChooser(shareIntent, "Share CSV file"))
        } catch (e: android.content.ActivityNotFoundException) {
            Toast.makeText(requireContext(), "No app available to share", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
