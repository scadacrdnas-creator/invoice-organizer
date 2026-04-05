package com.invoiceorganizer.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.presentation.ui.camera.CameraViewModel
import com.invoiceorganizer.presentation.ui.invoices.InvoicesViewModel
import com.invoiceorganizer.presentation.ui.preview.PreviewViewModel
import com.invoiceorganizer.presentation.ui.search.SearchViewModel
import com.invoiceorganizer.presentation.ui.statistics.StatisticsViewModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

/**
 * ViewModel module for providing ViewModels with dependencies.
 */
@Module
@InstallIn(ViewModelComponent::class)
object ViewModelModule {

    /**
     * Provide CameraViewModel.
     */
    @Provides
    @ViewModelScoped
    fun provideCameraViewModel(
        invoiceDao: InvoiceDao
    ): CameraViewModel {
        return CameraViewModel(invoiceDao)
    }

    /**
     * Provide InvoicesViewModel.
     */
    @Provides
    @ViewModelScoped
    fun provideInvoicesViewModel(
        invoiceDao: InvoiceDao
    ): InvoicesViewModel {
        return InvoicesViewModel(invoiceDao)
    }

    /**
     * Provide SearchViewModel.
     */
    @Provides
    @ViewModelScoped
    fun provideSearchViewModel(
        invoiceDao: InvoiceDao
    ): SearchViewModel {
        return SearchViewModel(invoiceDao)
    }

    /**
     * Provide StatisticsViewModel.
     */
    @Provides
    @ViewModelScoped
    fun provideStatisticsViewModel(
        invoiceDao: InvoiceDao
    ): StatisticsViewModel {
        return StatisticsViewModel(invoiceDao)
    }

    /**
     * Provide PreviewViewModel.
     */
    @Provides
    @ViewModelScoped
    fun providePreviewViewModel(
        invoiceDao: InvoiceDao
    ): PreviewViewModel {
        return PreviewViewModel(invoiceDao)
    }

    /**
     * Provide ViewModelProvider.Factory.
     */
    @Provides
    @ViewModelScoped
    fun provideViewModelFactory(): ViewModelProvider.Factory {
        return ViewModelProvider.AndroidViewModelFactory.getInstance(
            androidx.fragment.app.FragmentActivity.getActivity().application
        )
    }
}
