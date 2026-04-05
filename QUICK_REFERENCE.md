# Quick Reference Card

## Database Queries

```kotlin
// Get all invoices
val invoices = invoiceDao.getAllInvoices()

// Get invoice by ID
val invoice = invoiceDao.getInvoiceById(id)

// Insert invoice
val id = invoiceDao.insert(invoiceEntity)

// Update invoice
invoiceDao.update(invoiceEntity)

// Delete invoice
invoiceDao.delete(invoiceEntity)
```

## Navigation Actions

```kotlin
// From Home to Camera
findNavController().navigate(R.id.action_home_to_camera)

// From Home to Settings
findNavController().navigate(R.id.action_home_to_settings)

// From Camera to Preview
findNavController().navigate(R.id.action_camera_to_preview)

// From Camera to Batch Review
findNavController().navigate(R.id.action_camera_to_batch_review)
```

## ViewModel Factories

```kotlin
// HomeViewModel
HomeViewModelFactory(invoiceDao)

// CameraViewModel
CameraViewModelFactory()

// InvoicePreviewViewModel
InvoicePreviewViewModelFactory(invoiceDao)
```

## Creating Fragments

```kotlin
// InvoicePreviewFragment
InvoicePreviewFragment.newInstance(
    itemName = "Item Name",
    amount = BigDecimal("100.00"),
    invoiceDate = "2024-01-15"
)

// BatchReviewFragment
BatchReviewFragment.newInstance(photoPaths)
```

## Camera Operations

```kotlin
// Capture photo
imageCapture.takePicture(outputOptions, executor, callback)

// Create photo file
val file = File(context.externalCacheDir, "invoices/photo_$timestamp.jpg")
```

## OCR Result Types

```kotlin
sealed class OcrResult {
    object Processing : OcrResult()
    data class Success(val invoice: Invoice) : OcrResult()
    data class Error(val message: String) : OcrResult()
}
```

## Save Result Types

```kotlin
sealed class SaveResult {
    data class Success(val id: Long) : SaveResult()
    data class Error(val message: String) : SaveResult()
}
```

## Common Conversions

```kotlin
// Invoice to Entity
val entity = invoice.toEntity()

// Entity to Invoice
val invoice = entity.toDomainModel()
```

## LiveData Observation Pattern

```kotlin
viewLifecycleOwner.lifecycleScope.launch {
    repeatOnLifecycle(Lifecycle.State.STARTED) {
        viewModel.someLiveData.collect { value ->
            // Handle value
        }
    }
}
```

## String Resources Keys

| Key | Value |
|-----|-------|
| app_name | Invoice Organizer |
| home | Home |
| capture | Capture |
| settings | Settings |
| preview_invoice | Preview Invoice |
| review_photos | Review Photos |

## Bottom Navigation IDs

- `R.id.nav_home`
- `R.id.nav_camera`
- `R.id.nav_settings`

## Camera Permissions

```kotlin
Manifest.permission.CAMERA
```

## Request Codes

```kotlin
companion object {
    const val REQUEST_CAMERA_PERMISSION = 1001
}
```
