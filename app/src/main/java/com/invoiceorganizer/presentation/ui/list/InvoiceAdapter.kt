package com.invoiceorganizer.presentation.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.invoiceorganizer.R
import com.invoiceorganizer.domain.model.Invoice
import java.text.NumberFormat
import java.util.Locale

/**
 * RecyclerView Adapter for Invoice list.
 * Uses ListAdapter with DiffUtil for efficient updates.
 */
class InvoiceAdapter(
    private val onItemClick: (Invoice) -> Unit,
    private val onItemLongClick: ((Invoice) -> Unit)? = null
) : ListAdapter<Invoice, InvoiceAdapter.InvoiceViewHolder>(InvoiceDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InvoiceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_invoice_list, parent, false)
        return InvoiceViewHolder(view)
    }

    override fun onBindViewHolder(holder: InvoiceViewHolder, position: Int) {
        holder.bind(getItem(position), onItemClick, onItemLongClick)
    }

    inner class InvoiceViewHolder(
        private val view: com.google.android.material.card.MaterialCardView
    ) : RecyclerView.ViewHolder(view) {

        private val tvItemName = view.findViewById<com.google.android.material.textview.MaterialTextView>(R.id.tvItemName)
        private val tvAmount = view.findViewById<com.google.android.material.textview.MaterialTextView>(R.id.tvAmount)
        private val tvDate = view.findViewById<com.google.android.material.textview.MaterialTextView>(R.id.tvDate)
        private val ivIcon = view.findViewById<androidx.appcompat.widget.AppCompatImageView>(R.id.ivIcon)

        fun bind(
            invoice: Invoice,
            onItemClick: (Invoice) -> Unit,
            onItemLongClick: ((Invoice) -> Unit)?
        ) {
            // Set item name (truncate if too long)
            val itemName = invoice.itemName.take(30) + if (invoice.itemName.length > 30) "..." else ""
            tvItemName.text = itemName

            // Format amount with currency symbol
            val format = NumberFormat.getCurrencyInstance(Locale.US)
            tvAmount.text = format.format(invoice.amount)
            tvAmount.setTextColor(ContextCompat.getColor(view.context, R.color.primary))

            // Format date
            tvDate.text = invoice.invoiceDate
            tvDate.setTextColor(ContextCompat.getColor(view.context, R.color.onSurfaceVariant))

            // Set icon
            ivIcon.setImageResource(R.drawable.ic_receipt)

            // Click listeners
            view.setOnClickListener { onItemClick(invoice) }
            onItemLongClick?.let {
                view.setOnLongClickListener {
                    it(invoice)
                    true
                }
            }
        }
    }

    /**
     * DiffCallback for efficient list updates.
     */
    class InvoiceDiffCallback : DiffUtil.ItemCallback<Invoice>() {
        override fun areItemsTheSame(oldItem: Invoice, newItem: Invoice): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Invoice, newItem: Invoice): Boolean {
            return oldItem == newItem
        }
    }
}
