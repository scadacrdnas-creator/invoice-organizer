# Quick Start Guide

## First Time Setup

### Prerequisites

1. **Android Studio** (latest version recommended)
2. **JDK 17** or higher
3. **Android SDK** with API level 34

### Steps

1. **Open Project**
   ```bash
   # Open in Android Studio
   ./gradlew studio
   ```

2. **Sync Gradle**
   - Wait for Gradle sync to complete
   - Check for any dependency errors

3. **Run on Device/Emulator**
   - Connect Android device or start emulator
   - Click Run button (▶️) in Android Studio

## Common Tasks

### Build Debug APK
```bash
./gradlew assembleDebug
```

### Build Release APK
```bash
./gradlew assembleRelease
```

### Run Tests
```bash
./gradlew test
```

### Clean Build
```bash
./gradlew clean
```

## Project Navigation

### Key Directories

| Directory | Purpose |
|-----------|---------|
| `app/src/main/java/com/invoiceorganizer/` | Source code |
| `app/src/main/res/` | Resources (layouts, strings, colors) |
| `gradle/` | Build configuration |

### Key Files

| File | Purpose |
|------|---------|
| `MainActivity.kt` | Entry point with bottom navigation |
| `build.gradle.kts` (app/) | App dependencies |
| `AndroidManifest.xml` | App configuration |

## Troubleshooting

### Build Errors

**Issue**: Dependency resolution errors
```bash
./gradlew --refresh-dependencies
```

**Issue**: Gradle cache issues
```bash
./gradlew clean build --rerun-tasks
```

### Run Errors

**Issue**: Camera permission not granted
- Check device permissions in Settings > Apps > Invoice Organizer

**Issue**: App crashes on startup
- Check Logcat for error messages
- Verify device has camera hardware

## Next Steps

1. Explore the app features:
   - Camera capture
   - Invoice list
   - Search functionality
   - Statistics

2. Review source code structure
3. Run unit tests
4. Make your first modification

---

For detailed documentation, see [README.md](README.md)
