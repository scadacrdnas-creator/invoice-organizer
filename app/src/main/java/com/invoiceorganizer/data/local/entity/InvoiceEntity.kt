package com.invoiceorganizer.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.invoiceorganizer.domain.model.Invoice
import java.math.BigDecimal

/**
 * Room entity representing an invoice in the database.
 */
@Entity(tableName = "invoices")
data class InvoiceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    val itemName: String,
    
    val amount: BigDecimal,
    
    val invoiceDate: String
) {
    /**
     * Convert entity to domain model.
     */
    fun toDomainModel(): Invoice {
        return Invoice(
            id = id,
            itemName = itemName,
            amount = amount,
            invoiceDate = invoiceDate
        )
    }
}

/**
 * Extension function to convert domain model to entity.
 */
fun Invoice.toEntity(): InvoiceEntity {
    return InvoiceEntity(
        id = id,
        itemName = itemName,
        amount = amount,
        invoiceDate = invoiceDate
    )
}
