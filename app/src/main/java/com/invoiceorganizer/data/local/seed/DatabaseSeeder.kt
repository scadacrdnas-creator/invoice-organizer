package com.invoiceorganizer.data.local.seed

import android.content.Context
import com.invoiceorganizer.data.local.entity.InvoiceEntity
import java.math.BigDecimal

/**
 * Seeds the database with sample invoice data.
 */
class DatabaseSeeder(private val context: Context) {

    /**
     * Create sample invoices for testing and demo purposes.
     */
    fun createSampleInvoices(): List<InvoiceEntity> {
        return listOf(
            InvoiceEntity(
                itemName = "Amazon Purchase",
                amount = BigDecimal("125.50"),
                invoiceDate = "2024-01-15"
            ),
            InvoiceEntity(
                itemName = "Starbucks Coffee",
                amount = BigDecimal("8.75"),
                invoiceDate = "2024-01-14"
            ),
            InvoiceEntity(
                itemName = "Apple Store - AirPods",
                amount = BigDecimal("199.00"),
                invoiceDate = "2024-01-12"
            ),
            InvoiceEntity(
                itemName = "Whole Foods Market",
                amount = BigDecimal="67.32"),
                invoiceDate = "2024-01-10"
            ),
            InvoiceEntity(
                itemName = "Uber Ride",
                amount = BigDecimal("24.50"),
                invoiceDate = "2024-01-09"
            ),
            InvoiceEntity(
                itemName = "Netflix Subscription",
                amount = BigDecimal("15.99"),
                invoiceDate = "2024-01-08"
            ),
            InvoiceEntity(
                itemName = "Shell Gas Station",
                amount = BigDecimal("45.00"),
                invoiceDate = "2024-01-07"
            ),
            InvoiceEntity(
                itemName = "Target Store",
                amount = BigDecimal("89.99"),
                invoiceDate = "2024-01-05"
            ),
            InvoiceEntity(
                itemName = "McDonald's",
                amount = BigDecimal("12.45"),
                invoiceDate = "2024-01-03"
            ),
            InvoiceEntity(
                itemName = "Spotify Premium",
                amount = BigDecimal("9.99"),
                invoiceDate = "2024-01-01"
            )
        )
    }

    /**
     * Seed database with sample data.
     */
    fun seedDatabase() {
        // Sample implementation - would integrate with DAO in actual app
        val sampleInvoices = createSampleInvoices()
        // In real implementation: invoiceDao.insertAll(sampleInvoices)
    }
}
