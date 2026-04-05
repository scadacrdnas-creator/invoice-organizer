package com.invoiceorganizer.presentation.ui.invoices

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.invoiceorganizer.databinding.FragmentInvoicesBinding
import com.invoiceorganizer.presentation.adapter.InvoiceListAdapter
import kotlinx.coroutines.launch

/**
 * Fragment for displaying list of all invoices.
 */
class InvoicesFragment : Fragment() {

    private var _binding: FragmentInvoicesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: InvoicesViewModel by viewModels()
    private lateinit var adapter: InvoiceListAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInvoicesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupUi()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = InvoiceListAdapter { invoice ->
            // Handle item click - navigate to detail or edit
            viewModel.onInvoiceClick(invoice)
        }

        binding.rvInvoices.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@InvoicesFragment.adapter
        }
    }

    private fun setupUi() {
        // Pull to refresh
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refreshInvoices()
        }

        // FAB for adding new invoice
        binding.fabAdd.setOnClickListener {
            viewModel.onAddNewInvoice()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.invoices.collect { invoices ->
                    adapter.submitList(invoices)
                    updateEmptyState(invoices)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isLoading.collect { isLoading ->
                    binding.swipeRefresh.isRefreshing = isLoading
                }
            }
        }
    }

    private fun updateEmptyState(invoices: List<com.invoiceorganizer.domain.model.Invoice>) {
        if (invoices.isEmpty()) {
            binding.emptyStateLayout.visibility = View.VISIBLE
            binding.rvInvoices.visibility = View.GONE
        } else {
            binding.emptyStateLayout.visibility = View.GONE
            binding.rvInvoices.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
