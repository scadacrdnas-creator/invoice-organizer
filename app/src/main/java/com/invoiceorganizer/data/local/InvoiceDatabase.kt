package com.invoiceorganizer.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.data.local.entity.InvoiceEntity

/**
 * Room database for the Invoice Organizer app.
 */
@Database(
    entities = [InvoiceEntity::class],
    version = 1,
    exportSchema = false
)
abstract class InvoiceDatabase : RoomDatabase() {

    /**
     * Get DAO for invoices.
     */
    abstract fun invoiceDao(): InvoiceDao

    companion object {
        private const val DATABASE_NAME = "invoice_organizer_db"

        @Volatile
        private var INSTANCE: InvoiceDatabase? = null

        /**
         * Get database instance (singleton).
         */
        fun getDatabase(context: Context): InvoiceDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    InvoiceDatabase::class.java,
                    DATABASE_NAME
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
