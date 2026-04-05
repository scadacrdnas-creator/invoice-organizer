package com.invoiceorganizer.domain.usecase

import android.graphics.Bitmap
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.Text
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.tasks.await

/**
 * Use case for recognizing text from invoice images.
 */
class RecognizeInvoiceText {

    /**
     * Result of OCR recognition.
     */
    sealed class OcrResult {
        object Processing : OcrResult()
        data class Success(val text: String, val rawText: Text) : OcrResult()
        data class Error(val message: String) : OcrResult()
    }

    /**
     * Recognize text from an image.
     */
    suspend fun recognize(imagePath: String): OcrResult {
        return try {
            // Load bitmap from file
            val bitmap = Bitmap.decodeFile(imagePath)
            if (bitmap == null) {
                return OcrResult.Error("Failed to load image")
            }

            // Create input image
            val inputImage = InputImage.fromBitmap(bitmap, 0)

            // Get text recognizer
            val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

            // Recognize text
            val visionText = recognizer.process(inputImage).await()

            if (visionText.text.isEmpty()) {
                return OcrResult.Error("No text detected in image")
            }

            OcrResult.Success(visionText.text, visionText)
        } catch (e: Exception) {
            OcrResult.Error(e.message ?: "OCR failed")
        }
    }

    /**
     * Recognize text from a bitmap.
     */
    suspend fun recognize(bitmap: Bitmap): OcrResult {
        return try {
            val inputImage = InputImage.fromBitmap(bitmap, 0)
            val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
            val visionText = recognizer.process(inputImage).await()

            if (visionText.text.isEmpty()) {
                return OcrResult.Error("No text detected in image")
            }

            OcrResult.Success(visionText.text, visionText)
        } catch (e: Exception) {
            OcrResult.Error(e.message ?: "OCR failed")
        }
    }
}
