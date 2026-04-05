package com.invoiceorganizer.presentation.ui.preview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.invoiceorganizer.R
import com.invoiceorganizer.databinding.FragmentBatchReviewBinding
import com.invoiceorganizer.presentation.ui.preview.adapter.BatchPhotoAdapter

/**
 * Fragment for reviewing multiple photos in batch mode.
 */
class BatchReviewFragment : Fragment() {

    private var _binding: FragmentBatchReviewBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: BatchPhotoAdapter

    companion object {
        private const val ARG_PHOTO_PATHS = "photo_paths"

        fun newInstance(photoPaths: List<String>): BatchReviewFragment {
            return BatchReviewFragment().apply {
                arguments = Bundle().apply {
                    putStringArrayList(ARG_PHOTO_PATHS, ArrayList(photoPaths))
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBatchReviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadPhotos()
        setupActionButtons()
    }

    private fun setupRecyclerView() {
        adapter = BatchPhotoAdapter(
            onItemClick = { position ->
                val photoPaths = arguments?.getStringArrayList(ARG_PHOTO_PATHS) ?: return@BatchPhotoAdapter
                if (position in photoPaths.indices) {
                    navigateToPhotoPreview(photoPaths[position], position)
                }
            }
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@BatchReviewFragment.adapter
        }
    }

    private fun loadPhotos() {
        val photoPaths = arguments?.getStringArrayList(ARG_PHOTO_PATHS) ?: emptyList()
        adapter.submitList(photoPaths)
    }

    private fun setupActionButtons() {
        binding.btnDiscard.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnSaveAll.setOnClickListener {
            val photoPaths = arguments?.getStringArrayList(ARG_PHOTO_PATHS) ?: emptyList()
            if (photoPaths.isNotEmpty()) {
                navigateToPhotoPreview(photoPaths[0], 0)
            }
        }
    }

    private fun navigateToPhotoPreview(photoPath: String, position: Int) {
        val fragment = InvoicePreviewFragment.newInstance(
            itemName = "Photo ${position + 1}",
            amount = java.math.BigDecimal("0.00"),
            invoiceDate = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date()),
            photoPath = photoPath
        )

        childFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
