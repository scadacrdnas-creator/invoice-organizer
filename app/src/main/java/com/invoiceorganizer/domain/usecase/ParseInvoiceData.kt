package com.invoiceorganizer.domain.usecase

import com.google.mlkit.vision.text.Text
import java.math.BigDecimal
import java.util.regex.Pattern

/**
 * Use case for parsing invoice data from OCR text.
 */
class ParseInvoiceData {

    /**
     * Parsed invoice data.
     */
    data class ParsedInvoice(
        val itemName: String,
        val amount: BigDecimal,
        val confidence: Float = 1.0f
    )

    companion object {
        // Pattern for currency amounts ($123.45 or 123.45)
        private val AMOUNT_PATTERN = Pattern.compile("\\\$?(\\d+(?:\\.\\d{2})?)")
        
        // Pattern for dates (MM/DD/YYYY, MM-DD-YYYY, etc.)
        private val DATE_PATTERN = Pattern.compile("(\\d{1,2}[/\\-]\\d{1,2}[/\\-]\\d{4}|\\d{4}[/\\-]\\d{1,2}[/\\-]\\d{1,2})")
    }

    /**
     * Parse invoice data from OCR text.
     */
    fun parse(text: String): ParsedInvoice? {
        // Find amount
        val amountMatcher = AMOUNT_PATTERN.matcher(text)
        if (!amountMatcher.find()) {
            return null
        }

        val amountStr = amountMatcher.group(1)
        val amount = try {
            BigDecimal(amountStr)
        } catch (e: NumberFormatException) {
            return null
        }

        // Extract item name (first line or before amount)
        val itemName = extractItemName(text, amountStr)

        if (itemName.isBlank()) {
            return null
        }

        return ParsedInvoice(
            itemName = itemName.trim(),
            amount = amount,
            confidence = calculateConfidence(text, amountStr)
        )
    }

    /**
     * Parse invoice data from ML Kit Text result.
     */
    fun parseFromText(text: Text): ParsedInvoice? {
        val fullText = text.text
        return parse(fullText)
    }

    /**
     * Extract item name from OCR text.
     */
    private fun extractItemName(text: String, amountStr: String): String {
        // Split by newlines and take first non-empty line
        val lines = text.split("\n")
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        if (lines.isEmpty()) {
            return ""
        }

        // If first line contains amount, try to extract name before it
        val firstLine = lines.first()
        if (firstLine.contains(amountStr)) {
            val parts = firstLine.split(amountStr)
            if (parts.size > 1) {
                return parts[0].trimEnd(" /\\s")
            }
        }

        // Return first line as item name
        return firstLine
    }

    /**
     * Calculate confidence score for parsed data.
     */
    private fun calculateConfidence(text: String, amountStr: String): Float {
        var confidence = 1.0f

        // Check if text contains common invoice indicators
        val hasStoreName = text.containsAny(
            "store", "market", "shop", "cafe", "restaurant",
            "amazon", "apple", "target", "walmart"
        )
        
        if (!hasStoreName) {
            confidence -= 0.1f
        }

        // Check text length (too short might be incomplete)
        if (text.length < 10) {
            confidence -= 0.2f
        }

        return maxOf(0.5f, confidence)
    }

    /**
     * Check if string contains any of the given substrings (case-insensitive).
     */
    private fun String.containsAny(vararg substrings: String): Boolean {
        val lowerText = lowercase()
        return substrings.any { lowerText.contains(it.lowercase()) }
    }
}
