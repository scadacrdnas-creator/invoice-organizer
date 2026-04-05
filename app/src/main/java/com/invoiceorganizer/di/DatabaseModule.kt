package com.invoiceorganizer.di

import android.content.Context
import androidx.room.Room
import com.invoiceorganizer.data.local.dao.InvoiceDao
import com.invoiceorganizer.data.local.database.InvoiceDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Database module for providing Room database and DAOs.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DATABASE_NAME = "invoice_database"

    /**
     * Provide InvoiceDatabase instance.
     */
    @Provides
    @Singleton
    fun provideInvoiceDatabase(
        @ApplicationContext context: Context
    ): InvoiceDatabase {
        return Room.databaseBuilder(
            context,
            InvoiceDatabase::class.java,
            DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    /**
     * Provide InvoiceDao instance.
     */
    @Provides
    @Singleton
    fun provideInvoiceDao(database: InvoiceDatabase): InvoiceDao {
        return database.invoiceDao()
    }
}
