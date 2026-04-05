package com.invoiceorganizer.data.local.migration

import androidx.room.migration.Migration
import android.database.sqlite.SQLiteDatabase

/**
 * Database migrations for InvoiceDatabase.
 * 
 * Migration history:
 * - Version 1: Initial schema with invoices table
 * - Version 2: Added indexes for date range queries and sorting
 */
object Migrations {

    /**
     * Migration from version 1 to version 2.
     * Adds indexes for better query performance:
     * - Index on invoice_date for date range filtering
     * - Composite index on (invoice_date, id) for sorted queries
     */
    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SQLiteDatabase) {
            // Create index on invoice_date for faster date range queries
            database.execSQL(
                "CREATE INDEX IF NOT EXISTS idx_invoices_date " +
                "ON invoices (invoice_date)"
            )

            // Create composite index for sorted queries (date DESC, id DESC)
            database.execSQL(
                "CREATE INDEX IF NOT EXISTS idx_invoices_date_id " +
                "ON invoices (invoice_date DESC, id DESC)"
            )

            // Verify indexes were created
            val indexInfo = database.rawQuery(
                "SELECT name FROM sqlite_indexes WHERE tbl_name = 'invoices'",
                null
            )
            
            indexInfo.use {
                var count = 0
                while (it.moveToNext()) {
                    count++
                }
                // Should have 2 indexes now
                if (count != 2) {
                    throw RuntimeException("Expected 2 indexes, got $count")
                }
            }
        }
    }

    /**
     * List of all migrations.
     */
    val ALL = listOf(MIGRATION_1_2)
}
