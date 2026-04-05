package com.invoiceorganizer.presentation.ui.list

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
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.progressindicator.LinearProgressIndicator
import com.invoiceorganizer.R
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.domain.model.Invoice
import com.invoiceorganizer.databinding.FragmentInvoiceListBinding
import kotlinx.coroutines.launch

/**
 * Fragment displaying the list of all saved invoices.
 * Supports pull-to-refresh and shows invoices sorted by date (newest first).
 */
class InvoiceListFragment : Fragment() {

    private var _binding: FragmentInvoiceListBinding? = null
    private val binding get() = _binding!!

    private val adapter: InvoiceAdapter by lazy {
        InvoiceAdapter(
            onItemClick = { invoice -> onInvoiceClick(invoice) },
            onItemLongClick = { invoice -> onInvoiceLongClick(invoice) }
        )
    }

    private val viewModel: InvoiceListViewModel by viewModels {
        InvoiceListViewModelFactory(requireActivity().applicationClass.get())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInvoiceListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupPullToRefresh()
        observeInvoices()
    }

    private fun setupRecyclerView() {
        binding.rvInvoices.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@InvoiceListFragment.adapter
            setHasFixedSize(true)
        }

        // Show empty state when list is empty
        binding.rvInvoices.setItemAnimator(
            androidx.recyclerview.widget.DefaultItemAnimator().apply {
                addsEnabled = true
                removesEnabled = true
            }
        )
    }

    private fun setupPullToRefresh() {
        binding.swipeRefresh.apply {
            setOnRefreshListener {
                viewModel.refreshInvoices()
            }
        }
    }

    private fun observeInvoices() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.invoices.collect { invoiceList ->
                    // Update adapter
                    adapter.submitList(invoiceList)

                    // Show/hide empty state
                    if (invoiceList.isEmpty()) {
                        binding.emptyState.visibility = View.VISIBLE
                        binding.rvInvoices.visibility = View.GONE
                        binding.pbLoading.visibility = View.GONE
                    } else {
                        binding.emptyState.visibility = View.GONE
                        binding.rvInvoices.visibility = View.VISIBLE
                        binding.pbLoading.visibility = View.GONE
                    }
                }
            }
        }

        // Observe loading state
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isLoading.collect { isLoading ->
                    binding.pbLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
                }
            }
        }

        // Observe refreshing state
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isRefreshing.collect { isRefreshing ->
                    binding.swipeRefresh.isRefreshing = isRefreshing
                }
            }
        }
    }

    private fun onInvoiceClick(invoice: Invoice) {
        // Navigate to invoice detail (future feature)
        Toast.makeText(requireContext(), "Viewing: ${invoice.itemName}", Toast.LENGTH_SHORT).show()
    }

    private fun onInvoiceLongClick(invoice: Invoice) {
        // Show delete confirmation (future feature)
        Toast.makeText(requireContext(), "Long press: ${invoice.itemName}", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
