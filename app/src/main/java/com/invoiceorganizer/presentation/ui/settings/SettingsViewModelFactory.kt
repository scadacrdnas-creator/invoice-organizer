package com.invoiceorganizer.presentation.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.local.preferences.AppSettings

/**
 * Factory for creating SettingsViewModel with dependency injection.
 */
class SettingsViewModelFactory(
    private val appSettings: AppSettings
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
            return SettingsViewModel(appSettings) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
