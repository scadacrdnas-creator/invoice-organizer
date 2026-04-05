package com.invoiceorganizer.test

import android.app.Application
import com.invoiceorganizer.data.local.InvoiceDatabase

/**
 * Test Application class that provides in-memory database for tests.
 */
class TestApplication : Application() {

    val testDatabase: InvoiceDatabase by lazy {
        InvoiceDatabase.inMemoryInstance(applicationContext)
    }

    override fun onCreate() {
        super.onCreate()
        // Initialize any test-specific setup here
    }
}
