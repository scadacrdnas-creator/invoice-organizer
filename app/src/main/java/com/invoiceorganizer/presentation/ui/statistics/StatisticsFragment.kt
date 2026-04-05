package com.invoiceorganizer.presentation.ui.statistics

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.invoiceorganizer.databinding.FragmentStatisticsBinding
import kotlinx.coroutines.launch
import java.math.BigDecimal
import java.text.NumberFormat

/**
 * Fragment for displaying invoice statistics.
 */
class StatisticsFragment : Fragment() {

    private var _binding: FragmentStatisticsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: StatisticsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatisticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUi()
        observeViewModel()
    }

    private fun setupUi() {
        // Refresh button
        binding.fabRefresh.setOnClickListener {
            viewModel.refreshStatistics()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.statistics.collect { stats ->
                    updateStatisticsView(stats)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isLoading.collect { isLoading ->
                    binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
                }
            }
        }
    }

    private fun updateStatisticsView(stats: StatisticsViewModel.Statistics) {
        val currencyFormat = NumberFormat.getCurrencyInstance()

        // Total count
        binding.tvTotalCount.text = stats.totalCount.toString()

        // Total amount
        binding.tvTotalAmount.text = currencyFormat.format(stats.totalAmount)

        // Average amount
        binding.tvAverageAmount.text = currencyFormat.format(stats.averageAmount)

        // Min amount
        binding.tvMinAmount.text = currencyFormat.format(stats.minAmount)

        // Max amount
        binding.tvMaxAmount.text = currencyFormat(stats.maxAmount)

        // Update visibility based on data
        if (stats.totalCount == 0) {
            binding.emptyStateLayout.visibility = View.VISIBLE
            binding.statisticsContent.visibility = View.GONE
        } else {
            binding.emptyStateLayout.visibility = View.GONE
            binding.statisticsContent.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
