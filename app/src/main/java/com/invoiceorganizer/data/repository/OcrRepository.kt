package com.invoiceorganizer.data.repository

import com.invoiceorganizer.domain.usecase.ParseInvoiceData
import com.invoiceorganizer.domain.usecase.RecognizeInvoiceText

/**
 * Repository for OCR operations.
 */
class OcrRepository(
    private val recognizeInvoiceText: RecognizeInvoiceText,
    private val parseInvoiceData: ParseInvoiceData
) {

    /**
     * Result of OCR and parsing.
     */
    sealed class OcrAndParseResult {
        object Processing : OcrAndParseResult()
        data class Success(
            val itemName: String,
            val amount: java.math.BigDecimal,
            val confidence: Float
        ) : OcrAndParseResult()
        data class Error(val message: String) : OcrAndParseResult()
    }

    /**
     * Recognize text and parse invoice data from image.
     */
    suspend fun processInvoiceImage(imagePath: String): OcrAndParseResult {
        // First, recognize text
        val ocrResult = recognizeInvoiceText.recognize(imagePath)

        return when (ocrResult) {
            is RecognizeInvoiceText.OcrResult.Processing -> OcrAndParseResult.Processing
            is RecognizeInvoiceText.OcrResult.Error -> {
                OcrAndParseResult.Error(ocrResult.message)
            }
            is RecognizeInvoiceText.OcrResult.Success -> {
                // Then parse the recognized text
                val parsedInvoice = parseInvoiceData.parse(ocrResult.text)

                if (parsedInvoice == null) {
                    return OcrAndParseResult.Error("Failed to parse invoice data")
                }

                OcrAndParseResult.Success(
                    itemName = parsedInvoice.itemName,
                    amount = parsedInvoice.amount,
                    confidence = parsedInvoice.confidence
                )
            }
        }
    }
}
