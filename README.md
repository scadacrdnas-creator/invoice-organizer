# Invoice Organizer

An Android app for capturing and organizing invoices using camera and OCR technology.

## Features

- **Camera Capture**: Take photos of invoices directly from the app
- **OCR Recognition**: Automatically extract item names and amounts from invoice images
- **Batch Mode**: Capture multiple invoices in sequence
- **Search & Filter**: Find invoices by item name, date range, or amount
- **Statistics**: View summary statistics of all invoices
- **Local Storage**: All data stored locally using Room database

## Architecture

The app follows a clean architecture approach:

```
┌─────────────────────────────────────┐
│         Presentation Layer          │
│  (Fragments, ViewModels, Adapters)  │
├─────────────────────────────────────┤
│          Domain Layer               │
│    (Use Cases, Entities, Models)    │
├─────────────────────────────────────┤
│           Data Layer                │
│   (Repository, DAO, Database)       │
└─────────────────────────────────────┘
```

### Key Components

**Presentation Layer:**
- `CameraFragment`: Camera capture with CameraX
- `PreviewFragment`: Review and edit OCR results before saving
- `InvoicesFragment`: List of all invoices
- `SearchFragment`: Search and filter invoices
- `StatisticsFragment`: Summary statistics

**Domain Layer:**
- `Invoice`: Domain model for invoice data
- `SearchInvoices`: Use case for searching invoices

**Data Layer:**
- `InvoiceEntity`: Room entity
- `InvoiceDao`: Data Access Object
- `InvoiceDatabase`: Room database

## Technologies

- **Kotlin**: Programming language
- **CameraX**: Camera capture
- **Room**: Local database
- **Hilt**: Dependency injection
- **Navigation Component**: In-app navigation
- **ViewModel & LiveData**: UI state management
- **Coroutines**: Asynchronous programming
- **Material Design**: UI components

## Project Structure

```
app/src/main/java/com/invoiceorganizer/
├── MainActivity.kt              # Main activity with bottom navigation
├── InvoiceOrganizerApp.kt       # Application class
├── data/
│   └── local/
│       ├── database/
│       │   └── InvoiceDatabase.kt
│       ├── dao/
│       │   └── InvoiceDao.kt
│       └── entity/
│           └── InvoiceEntity.kt
├── domain/
│   ├── model/
│   │   └── Invoice.kt
│   └── usecase/
│       └── SearchInvoices.kt
├── di/
│   ├── DatabaseModule.kt
│   └── ViewModelModule.kt
├── presentation/
│   ├── ui/
│   │   ├── camera/
│   │   │   ├── CameraFragment.kt
│   │   │   └── CameraViewModel.kt
│   │   ├── invoices/
│   │   │   ├── InvoicesFragment.kt
│   │   │   └── InvoicesViewModel.kt
│   │   ├── search/
│   │   │   ├── SearchFragment.kt
│   │   │   └── SearchViewModel.kt
│   │   ├── statistics/
│   │   │   ├── StatisticsFragment.kt
│   │   │   └── StatisticsViewModel.kt
│   │   ├── preview/
│   │   │   ├── PreviewFragment.kt
│   │   │   └── PreviewViewModel.kt
│   │   └── settings/
│   │       └── SettingsFragment.kt
│   ├── adapter/
│   │   └── InvoiceListAdapter.kt
│   └── viewmodel/
│       └── MainViewModel.kt
└── util/
    ├── PermissionUtils.kt
    └── FileUtils.kt
```

## Setup

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Run on device or emulator

## Building

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease
```

## License

Copyright © 2024
# Test Update
