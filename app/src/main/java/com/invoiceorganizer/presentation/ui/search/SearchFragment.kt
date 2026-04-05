package com.invoiceorganizer.presentation.ui.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.invoiceorganizer.databinding.FragmentSearchBinding
import kotlinx.coroutines.launch

/**
 * Fragment for searching invoices.
 */
class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SearchViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUi()
        observeViewModel()
    }

    private fun setupUi() {
        // Search button click
        binding.etSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH) {
                performSearch()
                true
            } else {
                false
            }
        }

        // Clear button click
        binding.ivClear.setOnClickListener {
            binding.etSearch.text?.clear()
            binding.etSearch.requestFocus()
            viewModel.clearSearch()
        }

        // Sort options
        binding.tvSortAmount.setOnClickListener {
            viewModel.sortByAmount()
        }

        binding.tvSortDate.setOnClickListener {
            viewModel.sortByDate()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.searchResults.collect { invoices ->
                    // Update UI with search results
                    updateSearchResults(invoices)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.searchQuery.collect { query ->
                    binding.etSearch.setText(query)
                }
            }
        }
    }

    private fun performSearch() {
        val query = binding.etSearch.text?.toString()?.trim()
        if (!query.isNullOrEmpty()) {
            viewModel.search(query)
        }
    }

    private fun updateSearchResults(invoices: List<com.invoiceorganizer.domain.model.Invoice>) {
        // Update RecyclerView with results
        // TODO: Implement adapter and display
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
