# Developer Guide - Invoice Organizer

## Quick Start

### Run the App
```bash
# Open in Android Studio and run on emulator/device
# Or use gradle:
./gradlew assembleDebug
```

### Run Tests
```bash
./gradlew test                    # Unit tests
./gradlew connectedAndroidTest    # Instrumented tests
```

## Project Structure

```
app/src/main/java/com/invoiceorganizer/
├── InvoiceOrganizerApplication.kt      # Application class
├── data/                               # Data layer
│   ├── local/                          # Local data source
│   │   ├── entity/                     # Room entities
│   │   ├── dao/                        # Data Access Objects
│   │   └── seed/                       # Sample data
│   └── repository/                     # Repositories
├── domain/                             # Domain layer
│   ├── model/                          # Domain models
│   └── usecase/                        # Business logic
└── presentation/                       # UI layer
    ├── ui/                             # Screens
    │   ├── home/
    │   ├── camera/
    │   ├── preview/
    │   └── settings/
    └── adapter/                        # RecyclerView adapters
```

## Adding a New Screen

### 1. Create Fragment
```kotlin
class NewFragment : Fragment() {
    private var _binding: FragmentNewBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(...) {
        _binding = FragmentNewBinding.inflate(...)
        return binding.root
    }
}
```

### 2. Create Layout XML
```xml
<LinearLayout xmlns:android="...">
    <!-- Your views here -->
</LinearLayout>
```

### 3. Add to Navigation Graph
```xml
<fragment android:id="@+id/newFragment"
    android:name="...NewFragment"
    android:label="@string/new_label" />
```

### 4. Add String Resource
```xml
<string name="new_label">New Screen</string>
```

## Adding a New Entity

### 1. Create Entity
```kotlin
@Entity(tableName = "items")
data class ItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String
)
```

### 2. Add to Database
```kotlin
@Database(entities = [InvoiceEntity::class, ItemEntity::class], version = 2)
abstract class InvoiceDatabase : RoomDatabase() {
    abstract fun invoiceDao(): InvoiceDao
    abstract fun itemDao(): ItemDao
}
```

### 3. Create DAO
```kotlin
@Dao
interface ItemDao {
    @Query("SELECT * FROM items")
    fun getAllItems(): Flow<List<ItemEntity>>
    
    @Insert
    suspend fun insert(item: ItemEntity): Long
}
```

## Common Operations

### Database Queries
```kotlin
// Get all invoices
val invoices = invoiceDao.getAllInvoices()

// Insert invoice
val id = invoiceDao.insert(invoiceEntity)

// Update invoice
invoiceDao.update(invoiceEntity)

// Delete invoice
invoiceDao.delete(invoiceEntity)
```

### Navigation
```kotlin
// Navigate to camera
findNavController().navigate(R.id.action_home_to_camera)

// Navigate with arguments
val bundle = Bundle().apply {
    putString("key", "value")
}
findNavController().navigate(R.id.destination, bundle)
```

### ViewModel Observation
```kotlin
viewLifecycleOwner.lifecycleScope.launch {
    repeatOnLifecycle(Lifecycle.State.STARTED) {
        viewModel.someStateFlow.collect { value ->
            // Handle value
        }
    }
}
```

## Build Variants

- **Debug**: `./gradlew assembleDebug`
- **Release**: `./gradlew assembleRelease`

## Dependencies Overview

| Dependency | Version | Purpose |
|------------|---------|--------|
| core-ktx | 1.13.1 | Kotlin extensions |
| appcompat | 1.7.0 | Compatibility library |
| material | 1.12.0 | Material Design components |
| room-runtime | 2.6.1 | Local database |
| navigation-fragment-ktx | 2.7.7 | Navigation |
| camera-camera2 | 1.3.4 | Camera functionality |
| text-recognition | 16.0.0 | ML Kit OCR |

## Testing Tips

### Unit Test
```kotlin
@Test
fun exampleTest() {
    // Arrange
    val viewModel = MyViewModel()
    
    // Act
    viewModel.doSomething()
    
    // Assert
    assertEquals(expected, actual)
}
```

### Instrumented Test
```kotlin
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun useExampleContext() {
        val context = ApplicationProvider.getApplicationContext()
        assertNotNull(context)
    }
}
```

## Troubleshooting

### Camera Not Working
- Check camera permission in AndroidManifest.xml
- Verify permission granted at runtime

### Navigation Issues
- Check nav_graph.xml for correct IDs
- Verify bottom_navigation_menu.xml IDs match

### Database Errors
- Check version number in @Database annotation
- Ensure all entities are listed

## Useful Commands

```bash
# Clean build
./gradlew clean

# Assemble debug APK
./gradlew assembleDebug

# Run all tests
./gradlew test

# Generate documentation
./gradlew dokkaHtml
```
