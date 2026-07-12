# Product Browser App

A Kotlin Multiplatform Mobile (KMM) application built with Compose Multiplatform that allows users to browse and search products from the DummyJSON API. This project demonstrates clean architecture principles, multiplatform development, and modern Android/iOS development practices.

## Overview

This is a product catalog application that enables users to:
- View a list of products with name, price, and thumbnail
- Tap a product to view detailed information including title, description, brand, price, and rating
- Search products by keyword using API-based search
- Filter products by category using a dropdown menu
- Navigate seamlessly between product list and detail screens

## Architecture

The project follows **Clean Architecture** principles with three distinct layers:

### 1. Data Layer (`data/`)
- **Models**: `ProductDto` with kotlinx.serialization annotations for JSON parsing
- **API**: `DummyJsonApi` - Handles HTTP requests using Ktor Client
- **Repository**: `ProductRepositoryImpl` - Implements data fetching and caching logic
- **Mapper**: Converts DTOs to domain models

### 2. Domain Layer (`domain/`)
- **Models**: Pure Kotlin data classes (`Product`)
- **Use Cases**: Business logic for getting products, searching, and fetching product by ID
- **Repository Interface**: Defines contract for data operations

### 3. Presentation Layer (`presentation/`)
- **ViewModels**: Manages UI state using StateFlow (`ProductListViewModel`, `ProductDetailViewModel`)
- **UI Components**: Composable functions for screens and reusable components
- **Navigation**: Simple state-based navigation using sealed classes

## Technical Stack

- **Kotlin Multiplatform**: Shared business logic and UI across Android and iOS
- **Compose Multiplatform**: Declarative UI framework for both platforms
- **Ktor**: Asynchronous HTTP client for API calls
- **kotlinx.serialization**: JSON serialization/deserialization
- **StateFlow**: Reactive state management
- **Coroutines**: Asynchronous programming

## Project Structure

```
composeApp/src/commonMain/kotlin/com/interview/productbrowserapp/
├── data/
│   ├── api/            # DummyJsonApi - HTTP client
│   ├── mapper/         # ProductMapper - DTO to Domain conversion
│   ├── model/          # ProductDto, ProductsResponseDto
│   └── repository/     # ProductRepositoryImpl
├── domain/
│   ├── model/          # Product domain model
│   ├── repository/     # ProductRepository interface
│   └── usecase/        # GetProductsUseCase, SearchProductsUseCase, GetProductByIdUseCase
└── presentation/
    ├── viewmodel/      # ProductListViewModel, ProductDetailViewModel
    └── ui/
        ├── components/ # ProductCard
        └── screen/     # ProductListScreen, ProductDetailScreen
```

## Building and Running

### Prerequisites

- JDK 11 or higher
- Android Studio (latest version)
- Xcode 14+ (for iOS builds)
- Gradle 8+

### Android

1. Open the project in Android Studio
2. Select an Android device/emulator
3. Click Run or use:
```bash
./gradlew :composeApp:assembleDebug
./gradlew :composeApp:installDebug
```

### iOS

1. Open the project in Android Studio
2. Use the IDE's run configuration for iOS Simulator
3. Or open `iosApp/iosApp.xcodeproj` in Xcode and run from there

#### From Command Line (Android):
```bash
./gradlew :composeApp:assembleDebug
```

#### From Command Line (iOS):
```bash
./gradlew :composeApp:iosSimulatorArm64BinariesEmbedAndSignAppleFrameworkForXcode
```

## Testing

Run unit tests with:
```bash
./gradlew test
```

The project includes unit tests for:
- `GetProductsUseCase` - Tests product fetching functionality
- `SearchProductsUseCase` - Tests search functionality

## Features Implemented

✅ **Product List Screen**
- Displays products with name, price, and thumbnail
- Material 3 design with cards
- Pull-to-refresh functionality (via loading state)
- Error handling with retry option

✅ **Product Detail Screen**
- Shows complete product information
- Displays price, rating, description, brand, category, and stock
- Navigation back to list

✅ **Search Functionality**
- Real-time search using API
- Search bar with clear button
- Empty state handling

✅ **Category Filtering**
- Dropdown menu with all available categories
- Filter products by category using API
- "All" option to show all products
- Clean UI with category selection

✅ **Clean Architecture**
- Separated concerns across layers
- Repository pattern for data abstraction
- Use cases for business logic
- Testable code structure

✅ **Multiplatform Support**
- Works on both Android and iOS
- Shared UI and business logic
- Platform-specific adaptations where needed

## API Used

The app consumes data from [DummyJSON Products API](https://dummyjson.com/docs/products):
- Base URL: `https://dummyjson.com`
- Endpoints:
  - GET `/products` - Fetch all products
  - GET `/products/search?q={query}` - Search products
  - GET `/products/{id}` - Get product by ID

## Trade-offs and Assumptions

### Trade-offs:

1. **Icons**: Used emoji icons (📷, 🔍) instead of Material Icons because the Material Icons library doesn't support iOS targets in Kotlin Multiplatform. For production, consider using custom vector assets or a KMP-compatible icon library.

2. **Price Formatting**: Used simple string interpolation (`\$${product.price}`) instead of `String.format()` which is not available in Kotlin Multiplatform for iOS. For production, implement an expect/actual pattern for platform-specific formatting.

3. **Image Loading**: Used placeholder emoji icons instead of implementing full image loading. In production, add a library like Coil (Android) with expect/actual pattern for iOS image loading.

4. **Navigation**: Implemented simple state-based navigation instead of a full navigation library (like Voyager) to keep dependencies minimal.

5. **No Dependency Injection**: Used manual dependency management with `remember{}` for simplicity. For larger projects, consider Koin.

6. **No Caching**: Implemented direct API calls without local caching. For production, add SQLDelight for cross-platform local database.

7. **Error Handling**: Basic error handling with error messages. Could be enhanced with retry mechanisms and more specific error types.

8. **API Field Handling**: Made the `brand` field optional in the DTO since some products in the DummyJSON API don't have this field. Products without a brand will display "Unknown Brand".

### Assumptions:

1. Network connectivity is required for the app to function
2. API endpoint is stable and always available
3. iOS SDK version 14+ is available for the iOS build
4. Android API level 24+ (Android 7.0) as minimum

## Future Enhancements

- [ ] Add product image loading with Coil/Kamel
- [ ] Implement local caching with Room/Kotlin Multiplatform SQLDelight
- [ ] Add product filtering by category
- [ ] Implement pagination for large product lists
- [ ] Add favorites/bookmark functionality
- [ ] Implement offline mode with cached data
- [ ] Add dependency injection framework
- [ ] Enhanced error handling with specific error types
- [ ] Add UI testing
- [ ] Implement dark mode support

## License

This project is created as a technical assessment and is intended for demonstration purposes.

## Contact

For questions or issues, please create an issue in the repository.
# Product-Browser-App
