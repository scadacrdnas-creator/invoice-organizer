package com.invoiceorganizer.presentation.ui.preview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.invoiceorganizer.databinding.FragmentPreviewBinding
import kotlinx.coroutines.launch
import java.text.NumberFormat

/**
 * Fragment for previewing and editing invoice before saving.
 */
class PreviewFragment : Fragment() {

    companion object {
        const val ARG_IMAGE_PATH = "image_path"
        const val ARG_ITEM_NAME = "item_name"
        const val ARG_AMOUNT = "amount"

        fun newInstance(imagePath: String, itemName: String?, amount: String?): PreviewFragment {
            return PreviewFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_IMAGE_PATH, imagePath)
                    putString(ARG_ITEM_NAME, itemName)
                    putString(ARG_AMOUNT, amount)
                }
            }
        }
    }

    private var _binding: FragmentPreviewBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PreviewViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPreviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get arguments
        val imagePath = requireArguments().getString(ARG_IMAGE_PATH, "")
        val itemName = requireArguments().getString(ARG_ITEM_NAME)
        val amount = requireArguments().getString(ARG_AMOUNT)

        // Set initial data
        viewModel.setInvoiceData(imagePath, itemName, amount)

        setupUi()
        observeViewModel()
    }

    private fun setupUi() {
        // Item name input
        binding.etItemName.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_NEXT) {
                binding.etAmount.requestFocus()
                true
            } else {
                false
            }
        }

        // Amount input
        binding.etAmount.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                saveInvoice()
                true
            } else {
                false
            }
        }

        // Save button
        binding.btnSave.setOnClickListener {
            saveInvoice()
        }

        // Discard button
        binding.btnDiscard.setOnClickListener {
            viewModel.onDiscard()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.itemName.collect { name ->
                    binding.etItemName.setText(name ?: "")
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.amount.collect { amount ->
                    if (amount != null) {
                        val currencyFormat = NumberFormat.getCurrencyInstance()
                        binding.etAmount.setText(currencyFormat.format(amount))
                    } else {
                        binding.etAmount.setText("")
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
    }

    private fun saveInvoice() {
        val itemName = binding.etItemName.text?.toString()?.trim()
        val amountText = binding.etAmount.text?.toString()?.trim()

        if (itemName.isNullOrEmpty()) {
            binding.tilItemName.error = "Item name is required"
            binding.etItemName.requestFocus()
            return
        }

        if (amountText.isNullOrEmpty()) {
            binding.tilAmount.error = "Amount is required"
            binding.etAmount.requestFocus()
            return
        }

        // Remove currency symbol and commas for parsing
        val cleanedAmount = amountText.replace("\\$".toRegex(), "")
            .replace(",", "")

        viewModel.saveInvoice(itemName, cleanedAmount)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
