package com.invoiceorganizer.presentation.ui.preview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.invoiceorganizer.R
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.databinding.FragmentInvoicePreviewBinding
import com.invoiceorganizer.domain.model.Invoice
import kotlinx.coroutines.launch
import java.math.BigDecimal

/**
 * Fragment for previewing and editing invoice before saving.
 */
class InvoicePreviewFragment : Fragment() {

    private var _binding: FragmentInvoicePreviewBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: InvoicePreviewViewModel

    companion object {
        private const val ARG_ITEM_NAME = "item_name"
        private const val ARG_AMOUNT = "amount"
        private const val ARG_INVOICE_DATE = "invoice_date"
        private const val ARG_PHOTO_PATH = "photo_path"

        fun newInstance(
            itemName: String,
            amount: BigDecimal,
            invoiceDate: String,
            photoPath: String? = null
        ): InvoicePreviewFragment {
            return InvoicePreviewFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_ITEM_NAME, itemName)
                    putString(ARG_AMOUNT, amount.toString())
                    putString(ARG_INVOICE_DATE, invoiceDate)
                    photoPath?.let { putString(ARG_PHOTO_PATH, it) }
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInvoicePreviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize ViewModel with dependency injection
        val invoiceDao = (requireActivity().applicationClass.get()) as com.invoiceorganizer.InvoiceOrganizerApplication
        viewModel = InvoicePreviewViewModel(invoiceDao.invoiceDao)

        // Get data from arguments
        arguments?.let {
            val itemName = it.getString(ARG_ITEM_NAME) ?: "New Invoice"
            val amountStr = it.getString(ARG_AMOUNT) ?: "0.00"
            val invoiceDate = it.getString(ARG_INVOICE_DATE) ?: SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
            
            val invoice = Invoice(
                id = 0,
                itemName = itemName,
                amount = BigDecimal(amountStr),
                invoiceDate = invoiceDate
            )
            viewModel.setInvoice(invoice)
        }

        setupUi()
        observeViewModel()
    }

    private fun setupUi() {
        binding.btnSave.setOnClickListener {
            viewModel.saveInvoice()
        }

        binding.btnCancel.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.currentInvoice.collect { invoice ->
                    invoice?.let {
                        binding.etItemName.setText(it.itemName)
                        binding.etAmount.setText(it.amount.toString())
                        binding.etInvoiceDate.setText(it.invoiceDate)
                    }
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isSaving.collect { isSaving ->
                    binding.btnSave.isEnabled = !isSaving
                    binding.progressBar.visibility = if (isSaving) View.VISIBLE else View.GONE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.saveResult.collect { result ->
                    when (result) {
                        is SaveResult.Success -> {
                            Toast.makeText(
                                requireContext(),
                                "@string/invoice_saved",
                                Toast.LENGTH_SHORT
                            ).show()
                            findNavController().popBackStack()
                        }
                        is SaveResult.Error -> {
                            Toast.makeText(
                                requireContext(),
                                result.message,
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

import java.text.SimpleDateFormat
import java.util.*
