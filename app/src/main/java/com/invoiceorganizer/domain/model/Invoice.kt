package com.invoiceorganizer.domain.model

import java.math.BigDecimal

/**
 * Domain model representing an invoice.
 */
data class Invoice(
    val id: Long = 0,
    
    val itemName: String,
    
    val amount: BigDecimal,
    
    val invoiceDate: String
) {
    /**
     * Format amount as currency string.
     */
    fun formatAmount(): String {
        return "\$${amount.toString()}"
    }

    override fun toString(): String {
        return "Invoice(id=$id, itemName='$itemName', amount=$amount, invoiceDate='$invoiceDate')"
    }
}
