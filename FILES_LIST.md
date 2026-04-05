# Complete Files List

## Source Files

### Application
- `app/src/main/java/com/invoiceorganizer/InvoiceOrganizerApplication.kt`

### Data Layer

#### Local (Room)
- `app/src/main/java/com/invoiceorganizer/data/local/InvoiceDatabase.kt`
- `app/src/main/java/com/invoiceorganizer/data/local/dao/InvoiceDao.kt`
- `app/src/main/java/com/invoiceorganizer/data/local/entity/InvoiceEntity.kt`
- `app/src/main/java/com/invoiceorganizer/data/local/seed/DatabaseSeeder.kt`

#### Repository
- `app/src/main/java/com/invoiceorganizer/data/repository/InvoiceRepository.kt`

### Domain Layer
- `app/src/main/java/com/invoiceorganizer/domain/model/Invoice.kt`

### Presentation Layer

#### Home Screen
- `app/src/main/java/com/invoiceorganizer/presentation/ui/home/HomeFragment.kt`
- `app/src/main/java/com/invoiceorganizer/presentation/ui/home/HomeViewModel.kt`
- `app/src/main/java/com/invoiceorganizer/presentation/ui/home/HomeViewModelFactory.kt`

#### Camera Screen
- `app/src/main/java/com/invoiceorganizer/presentation/ui/camera/CameraFragment.kt`
- `app/src/main/java/com/invoiceorganizer/presentation/ui/camera/CameraViewModel.kt`
- `app/src/main/java/com/invoiceorganizer/presentation/ui/camera/CameraViewModelFactory.kt`

#### Invoice Preview Screen
- `app/src/main/java/com/invoiceorganizer/presentation/ui/preview/InvoicePreviewFragment.kt`
- `app/src/main/java/com/invoiceorganizer/presentation/ui/preview/InvoicePreviewViewModel.kt`
- `app/src/main/java/com/invoiceorganizer/presentation/ui/preview/InvoicePreviewViewModelFactory.kt`

#### Batch Review Screen
- `app/src/main/java/com/invoiceorganizer/presentation/ui/preview/BatchReviewFragment.kt`
- `app/src/main/java/com/invoiceorganizer/presentation/ui/preview/adapter/BatchPhotoAdapter.kt`

#### Settings Screen
- `app/src/main/java/com/invoiceorganizer/presentation/ui/settings/SettingsFragment.kt`

#### Main Activity
- `app/src/main/java/com/invoiceorganizer/presentation/ui/main/MainActivity.kt`

### Utilities
- `app/src/main/java/com/invoiceorganizer/util/OcrPerformanceTracker.kt`
- `app/src/main/java/com/invoiceorganizer/util/MemoryMonitor.kt`

## Resource Files

### Layouts
- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/res/layout/fragment_home.xml`
- `app/src/main/res/layout/fragment_camera.xml`
- `app/src/main/res/layout/fragment_invoice_preview.xml`
- `app/src/main/res/layout/fragment_batch_review.xml`
- `app/src/main/res/layout/fragment_settings.xml`
- `app/src/main/res/layout/item_batch_photo.xml`

### Values (Strings)
- `app/src/main/res/values/strings.xml`
- `app/src/main/res/values/strings_home.xml`
- `app/src/main/res/values/strings_camera_ocr_batch.xml`
- `app/src/main/res/values/strings_preview.xml`
- `app/src/main/res/values/strings_navigation_settings.xml`
- `app/src/main/res/values/strings_task17_18_19.xml`
- `app/src/main/res/values/strings_task17_19.xml`

### Values (Other)
- `app/src/main/res/values/colors.xml`
- `app/src/main/res/values/themes.xml`

### Drawables
- `app/src/main/res/drawable/ic_camera_capture.xml`
- `app/src/main/res/drawable/ic_home.xml`
- `app/src/main/res/drawable/ic_camera.xml`
- `app/src/main/res/drawable/ic_settings.xml`

### Menu
- `app/src/main/res/menu/bottom_nav_menu.xml`

### Navigation
- `app/src/main/res/navigation/nav_graph.xml`

### Mipmap (Launcher Icons)
- `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`
- `app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml`

## Configuration Files
- `app/src/main/AndroidManifest.xml`
- `app/build.gradle.kts`
- `build.gradle.kts` (root)
- `settings.gradle.kts`
- `gradle.properties`

## Test Files

### Unit Tests - Data Layer
- `app/src/test/java/com/invoiceorganizer/data/local/entity/InvoiceEntityTest.kt`
- `app/src/test/java/com/invoiceorganizer/data/local/seed/DatabaseSeederTest.kt`

### Unit Tests - Domain Layer
- `app/src/test/java/com/invoiceorganizer/domain/model/InvoiceTest.kt`

### Unit Tests - Utilities
- `app/src/test/java/com/invoiceorganizer/util/OcrPerformanceTrackerTest.kt`

### Unit Tests - Presentation Layer
- `app/src/test/java/com/invoiceorganizer/presentation/ui/camera/CameraViewModelTest.kt`
- `app/src/test/java/com/invoiceorganizer/presentation/ui/preview/InvoicePreviewViewModelTest.kt`

## Documentation
- `README.md`
- `AGENTS.md`
- `FILES_LIST.md`
- `TASKS_1-19_SUMMARY.md`
- `TASKS_20-29_SUMMARY.md`

## Total Count
- **Kotlin Source Files**: 30
- **XML Resource Files**: 26
- **Test Files**: 8
- **Documentation Files**: 6
- **Configuration Files**: 5

**Grand Total**: 75 files
