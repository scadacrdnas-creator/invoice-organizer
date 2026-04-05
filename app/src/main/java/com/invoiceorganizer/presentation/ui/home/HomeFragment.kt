package com.invoiceorganizer.presentation.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.invoiceorganizer.R
import com.invoiceorganizer.databinding.FragmentHomeBinding

/**
 * Fragment for the home screen.
 */
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels { HomeViewModelFactory(requireActivity().applicationClass.get().let { it as com.invoiceorganizer.InvoiceOrganizerApplication }.invoiceDao) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUi()
    }

    private fun setupUi() {
        // FAB click listener - navigate to camera
        binding.fabCapture.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_camera)
        }

        // Settings button click listener
        binding.tvWelcome.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_settings)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
