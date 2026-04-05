package com.invoiceorganizer.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.invoiceorganizer.databinding.ItemInvoiceListBinding
import com.invoiceorganizer.domain.model.Invoice
import java.math.BigDecimal
import java.text.NumberFormat

/**
 * Adapter for displaying list of invoices.
 */
class InvoiceListAdapter(
    private val onItemClick: (Invoice) -> Unit
) : ListAdapter<Invoice, InvoiceListAdapter.InvoiceViewHolder>(InvoiceDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InvoiceViewHolder {
        val binding = ItemInvoiceListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return InvoiceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: InvoiceViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class InvoiceViewHolder(
        private val binding: ItemInvoiceListBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(invoice: Invoice) {
            val currencyFormat = NumberFormat.getCurrencyInstance()

            binding.tvItemName.text = invoice.itemName
            binding.tvAmount.text = currencyFormat.format(invoice.amount)
            binding.tvDate.text = invoice.invoiceDate

            // Set background color based on amount (visual indicator)
            val amount = invoice.amount.toDouble()
            binding.root.setBackgroundColor(
                when {
                    amount < 10 -> binding.root.context.getColor(android.R.color.holo_green_light)
                    amount < 50 -> binding.root.context.getColor(android.R.color.holo_blue_light)
                    amount < 100 -> binding.root.context.getColor(android.R.color.holo_orange_light)
                    else -> binding.root.context.getColor(android.R.color.holo_red_light)
                }.withAlpha(0.1f)
            )
        }
    }

    class InvoiceDiffCallback : DiffUtil.ItemCallback<Invoice>() {
        override fun areItemsTheSame(oldItem: Invoice, newItem: Invoice): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Invoice, newItem: Invoice): Boolean {
            return oldItem == newItem
        }
    }
}

/**
 * Extend BigDecimal to support alpha blending for colors.
 */
private fun Int.withAlpha(alpha: Float): Int {
    return when {
        alpha == 1f -> this
        alpha == 0f -> this or 0xFF000000
        else -> this or ((alpha * 255).toInt() shl 24)
    }
}
