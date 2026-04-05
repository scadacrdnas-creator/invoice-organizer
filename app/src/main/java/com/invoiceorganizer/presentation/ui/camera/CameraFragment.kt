package com.invoiceorganizer.presentation.ui.camera

import android.Manifest
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.invoiceorganizer.R
import com.invoiceorganizer.databinding.FragmentCameraBinding
import com.invoiceorganizer.util.PermissionUtils
import kotlinx.coroutines.launch
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * Fragment for camera capture.
 */
class CameraFragment : Fragment() {

    private var _binding: FragmentCameraBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CameraViewModel by viewModels()

    private lateinit var previewView: PreviewView
    private lateinit var cameraExecutor: ExecutorService

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (allGranted) {
            startCamera()
        } else {
            showPermissionDeniedDialog()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCameraBinding.inflate(inflater, container, false)
        cameraExecutor = Executors.newSingleThreadExecutor()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        previewView = binding.previewView

        setupUi()
        checkPermissions()
        observeViewModel()
    }

    private fun setupUi() {
        // Capture button
        binding.btnCapture.setOnClickListener {
            viewModel.capturePhoto()
        }

        // Batch mode toggle
        binding.cbBatchMode.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setBatchMode(isChecked)
        }

        // Auto-capture delay slider
        binding.sliderAutoCapture.addOnChangeListener { _, value, _ ->
            viewModel.setAutoCaptureDelay(value.toInt())
        }

        // Update slider label
        binding.tvDelayValue.text = getString(R.string.seconds, viewModel.autoCaptureDelay.value)
    }

    private fun checkPermissions() {
        if (PermissionUtils.hasCameraPermission(requireContext())) {
            startCamera()
        } else {
            showPermissionRequestDialog()
        }
    }

    private fun showPermissionRequestDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.permission_camera_title)
            .setMessage(R.string.permission_camera_message)
            .setPositiveButton(R.string.permission_grant) { _, _ ->
                val permissions = PermissionUtils.getRequiredPermissions(requireContext())
                permissionLauncher.launch(permissions.toTypedArray())
            }
            .setNegativeButton(R.string.permission_deny, null)
            .show()
    }

    private fun showPermissionDeniedDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.permission_camera_title)
            .setMessage("Camera permission is required to use this feature.")
            .setPositiveButton(android.R.string.ok, null)
            .show()
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(requireContext())

        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()

            try {
                // Unbind all use cases before rebinding
                cameraProvider.unbindAll()

                // Get camera monitor
                val cameraMonitor = viewModel.cameraMonitor

                // Set up Preview use case
                val preview = Preview.Builder()
                    .build()
                    .also {
                        it.setSurfaceProvider(previewView.surfaceProvider)
                    }

                // Bind use cases to camera
                cameraProvider.bindToLifecycle(
                    this,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    cameraMonitor
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }, ContextCompat.getMainExecutor(requireContext()))
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.photoCaptureResult.collect { result ->
                    result?.let { (imagePath, itemName, amount) ->
                        navigateToPreview(imagePath, itemName, amount)
                    }
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.autoCaptureDelay.collect { delay ->
                    binding.sliderAutoCapture.value = delay.toFloat()
                    binding.tvDelayValue.text = getString(R.string.seconds, delay)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isProcessingOcr.collect { isProcessing ->
                    binding.btnCapture.isEnabled = !isProcessing
                    binding.progressBar.visibility = if (isProcessing) View.VISIBLE else View.GONE
                }
            }
        }
    }

    private fun navigateToPreview(imagePath: String, itemName: String?, amount: String?) {
        val action = CameraFragmentDirections.actionCameraFragmentToPreviewFragment(
            imagePath = imagePath,
            itemName = itemName,
            amount = amount
        )
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        cameraExecutor.shutdown()
        _binding = null
    }
}
