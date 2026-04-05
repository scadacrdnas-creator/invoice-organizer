package com.invoiceorganizer

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for Invoice Organizer.
 */
@HiltAndroidApp
class InvoiceOrganizerApp : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize any app-wide components here
    }
}
