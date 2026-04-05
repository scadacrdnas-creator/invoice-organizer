# Invoice Organizer - Project Summary

## Overview

Invoice Organizer is an Android application designed to help users capture, organize, and manage their invoices digitally. The app uses the device camera to take photos of invoices, processes them with OCR (Optical Character Recognition) to extract text, and stores the invoice data locally using Room database.

## Key Features

### 1. Camera Capture
- Live camera preview using CameraX
- High-quality photo capture
- Automatic file management

### 2. OCR Processing
- Automatic text extraction from invoice images
- Performance tracking for OCR operations
- User-friendly processing indicators

### 3. Batch Mode
- Capture multiple invoices in one session
- Review all photos before saving
- Flexible save/discard options

### 4. Invoice Preview & Edit
- Review extracted data before saving
- Edit item name, amount, and date
- Save to local database

### 5. Local Storage
- Room database for persistent storage
- Efficient data access with DAOs
- Database seeder for sample data

## Architecture

### Clean Architecture Layers

```
┌─────────────────────────────────────────┐
│           Presentation Layer            │
│  Fragments, ViewModels, Adapters        │
├─────────────────────────────────────────┤
│             Domain Layer                │
│     Models, Use Cases, Interfaces       │
├─────────────────────────────────────────┤
│              Data Layer                 │
│   Repository, DAOs, Entities, Database  │
└─────────────────────────────────────────┘
```

### Design Patterns Used

1. **MVVM (Model-View-ViewModel)**
   - Separation of UI logic from business logic
   - LiveData for reactive UI updates
   - ViewModel for UI state management

2. **Repository Pattern**
   - Single source of truth for data
   - Abstracts data sources from the rest of the app

3. **Dependency Injection**
   - Manual DI with ViewModel factories
   - Application class as DI container

4. **Singleton Pattern**
   - Database instance
   - Application class

## Technology Stack

| Category | Technology | Purpose |
|----------|------------|---------|
| Language | Kotlin | Primary programming language |
| UI Framework | Android Views | Traditional XML-based UI |
| Design System | Material Design 3 | Modern Material You guidelines |
| Database | Room | SQLite-based local persistence |
| Camera | CameraX | Modern camera API |
| Navigation | Jetpack Navigation | In-app navigation |
| Image Loading | Glide | Efficient image loading/caching |
| Async Programming | Kotlin Coroutines | Non-blocking async operations |
| Reactive Programming | LiveData, StateFlow | Observable data streams |

## Project Structure

```
invoice-organizer/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/invoiceorganizer/
│   │   │   │   ├── data/           # Data layer
│   │   │   │   │   ├── local/      # Room database
│   │   │   │   │   └── repository/ # Repositories
│   │   │   │   ├── domain/         # Domain layer
│   │   │   │   │   └── model/      # Domain models
│   │   │   │   ├── presentation/   # Presentation layer
│   │   │   │   │   └── ui/         # Screens
│   │   │   │   ├── util/           # Utilities
│   │   │   │   └── InvoiceOrganizerApplication.kt
│   │   │   └── res/                # Resources
│   │   ├── test/                   # Unit tests
│   │   └── androidTest/            # Instrumentation tests
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## Screens Navigation Flow

```
                    ┌─────────────┐
                    │  Home       │◄──────┐
                    │  (nav_home) │        │
                    └──────┬──────┘        │
                           │               │
            ┌──────────────┼──────────────┐│
            │              │              ││
            ▼              ▼              ▼│
    ┌─────────────┐  ┌─────────────┐  ┌─────────────┐
    │  Camera     │  │  Settings   │  │  (back)     │
    │(nav_camera) │  │(nav_settings)│ │             │
    └──────┬──────┘  └─────────────┘  └─────────────┘
           │
    ┌──────┴──────┐
    │             │
    ▼             ▼
┌─────────────┐ ┌─────────────┐
│Invoice      │ │Batch        │
│Preview      │ │Review       │
│(nav_invoice_ │ │(nav_batch_) │
│preview)     │ │review)      │
└─────────────┘ └─────────────┘
```

## Key Classes Overview

### Data Layer
- **InvoiceDatabase**: Room database singleton
- **InvoiceDao**: Data Access Object for invoice operations
- **InvoiceEntity**: Room entity representing invoice table
- **InvoiceRepository**: Repository providing invoice data
- **DatabaseSeeder**: Creates sample invoice data

### Domain Layer
- **Invoice**: Domain model with business properties

### Presentation Layer
- **MainActivity**: Main activity hosting navigation
- **HomeFragment**: Home screen with welcome message
- **CameraFragment**: Camera screen for photo capture
- **InvoicePreviewFragment**: Preview and edit invoice
- **BatchReviewFragment**: Review multiple photos
- **SettingsFragment**: App settings

### Utilities
- **OcrPerformanceTracker**: Tracks OCR processing time
- **MemoryMonitor**: Monitors app memory usage

## Testing Strategy

### Unit Tests
- Entity tests (InvoiceEntityTest)
- Model tests (InvoiceTest)
- Seeder tests (DatabaseSeederTest)
- Utility tests (OcrPerformanceTrackerTest)
- ViewModel tests (CameraViewModelTest, InvoicePreviewViewModelTest)

### Test Coverage Areas
1. Data layer: Entity conversion, DAO operations
2. Domain layer: Model equality, properties
3. Presentation layer: ViewModel state management
4. Utilities: Performance tracking, memory monitoring

## Future Enhancements

1. **ML Kit Integration**: Replace simulated OCR with Google ML Kit
2. **Cloud Sync**: Optional cloud backup of invoices
3. **Search & Filter**: Find invoices by date, amount, or item
4. **Categories**: Organize invoices by category
5. **Export**: Export invoices to PDF, CSV, or Excel
6. **Gallery Selection**: Select existing photos from gallery
7. **Edit Saved Invoices**: Modify invoices after saving
8. **Delete Invoices**: Remove unwanted invoices
9. **Statistics**: View spending summaries
10. **Dark Theme**: Full dark mode support

## Build Configuration

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34
- **Java Version**: 17
- **Kotlin Version**: 1.9.20

## Dependencies Highlights

- AndroidX Core KTX
- Material Components
- Room Database
- CameraX
- Navigation Component
- Glide (Image Loading)
- Kotlin Coroutines
- Mockito (Testing)

## Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17
- Android SDK with API 34

### Steps
1. Open project in Android Studio
2. Wait for Gradle sync to complete
3. Connect device or start emulator
4. Run the app

## License

Copyright © 2024
