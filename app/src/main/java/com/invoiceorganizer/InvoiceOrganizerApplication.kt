package com.invoiceorganizer

import android.app.Application
import com.invoiceorganizer.data.local.InvoiceDatabase

/**
 * Application class for Invoice Organizer.
 */
class InvoiceOrganizerApplication : Application() {

    /**
     * Lazy-initialized database instance.
     */
    val database: InvoiceDatabase by lazy {
        InvoiceDatabase.getDatabase(this)
    }

    /**
     * Get DAO for invoices.
     */
    val invoiceDao: com.invoiceorganizer.data.local.dao.InvoiceDao
        get() = database.invoiceDao()

    override fun onCreate() {
        super.onCreate()
        
        // Initialize database
        initDatabase()
    }

    /**
     * Initialize database and perform any setup tasks.
     */
    private fun initDatabase() {
        // Database is initialized lazily
        // Can add migration logic here if needed
    }
}
