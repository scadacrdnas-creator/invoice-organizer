package com.invoiceorganizer.presentation.ui.camera

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

/**
 * Factory for creating CameraViewModel instances.
 */
class CameraViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CameraViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CameraViewModel() as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
