# MediTrack - Livestock Management System

A comprehensive Android application for livestock management built using Kotlin and Android Activities with ViewBinding.

## Overview

MediTrack is a multi-role livestock management system designed for farmers, veterinarians, pharmacists, farm managers, and dairy management professionals. The app provides role-specific dashboards and functionality for managing animals, treatments, inventory, prescriptions, and billing.

## Features

### 🏗️ Architecture
- **Pure Activities-based**: Uses Android Activities (no Fragments, no Compose)
- **ViewBinding**: Modern Android UI binding instead of findViewById
- **ConstraintLayout**: Responsive UI layouts
- **ScrollView/NestedScrollView**: Scrollable content where needed
- **In-memory Data Storage**: No backend, no APIs, no networking

### 👥 User Roles & Dashboards

#### 1. **Farmer Dashboard**
- Manage livestock inventory
- Submit treatment requests
- View animal health records
- Generate bills

#### 2. **Veterinarian Dashboard**
- Review treatment cases
- Create prescriptions
- Manage animal records
- Track treatment history

#### 3. **Pharmacist Dashboard**
- Manage medication inventory
- Process prescriptions
- Monitor stock levels
- Handle pharmaceutical supplies

#### 4. **Farm Manager Dashboard**
- Oversee farm operations
- Manage staff and resources
- Analyze performance data
- Create inventory batches

#### 5. **Dairy Management Dashboard**
- Monitor dairy herd health
- Track milk production
- Manage dairy products
- Handle quality control

### 📋 Form Activities

#### **Add Animal Activity**
- Register new animals
- Record species, breed, age, weight
- Set health status and location

#### **New Treatment Request Activity**
- Submit treatment requests
- Specify symptoms and priority
- Track request status

#### **Create Batch Activity**
- Create new inventory batches
- Set manufacturing and expiry dates
- Assign suppliers

#### **Prescription Activity**
- Create veterinary prescriptions
- Specify medications and dosages
- Set treatment duration

#### **Generate Bill Activity**
- Create customer bills
- Calculate totals and taxes
- Manage payment terms

## 🛠️ Technical Implementation

### Data Models (Kotlin)
```kotlin
data class Animal(
    val id: String,
    val name: String,
    val species: String,
    val breed: String,
    val age: Int,
    val weight: Double,
    val healthStatus: String,
    val dateOfBirth: String,
    val location: String,
    val owner: String
)

data class TreatmentRequest(
    val id: String,
    val animalId: String,
    val animalName: String,
    val symptoms: String,
    val priority: String,
    val requestedDate: String,
    val requestedBy: String,
    val status: String,
    val assignedVet: String?,
    val treatmentNotes: String?
)

data class Prescription(
    val id: String,
    val animalId: String,
    val animalName: String,
    val veterinarian: String,
    val medications: List<Medication>,
    val dosage: String,
    val duration: String,
    val instructions: String,
    val issuedDate: String,
    val status: String
)

data class Batch(
    val id: String,
    val name: String,
    val productId: String,
    val quantity: Int,
    val manufacturingDate: String,
    val expiryDate: String,
    val supplier: String,
    val status: String
)

data class Bill(
    val id: String,
    val customerName: String,
    val customerType: String,
    val items: List<BillItem>,
    val subtotal: Double,
    val tax: Double,
    val total: Double,
    val billDate: String,
    val dueDate: String,
    val status: String,
    val paymentMethod: String?
)
```

### Navigation Pattern
- **Intent-based Navigation**: Activities communicate via explicit Intents
- **Role-based Routing**: RoleSelectionActivity routes to appropriate dashboard
- **Form Submission**: Forms submit data to in-memory lists and show confirmation dialogs

### UI Components Used
- ✅ **CardView**: Role selection cards and form sections
- ✅ **TableLayout**: For displaying data in tabular format (where applicable)
- ✅ **Buttons**: Primary actions and form submissions
- ✅ **TextView**: Labels, titles, and information display
- ✅ **EditText**: User input fields
- ✅ **ImageView**: Placeholder icons for various sections
- ✅ **Roboto/Default Android Fonts**: Consistent typography

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or newer
- Minimum SDK 21 (Android 5.0)
- Target SDK 35 (Android 15)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd medittrack-android
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing Android Studio project"
   - Navigate to the project directory

3. **Build and Run**
   - Connect an Android device or start an emulator
   - Click "Run" or press Shift+F10
   - Select your target device

### Project Structure
```
app/
├── src/main/
│   ├── java/com/meditrack/medi1/
│   │   ├── MainActivity.kt
│   │   ├── activities/
│   │   │   ├── RoleSelectionActivity.kt
│   │   │   ├── DashboardActivity.kt
│   │   │   ├── FarmerDashboardActivity.kt
│   │   │   ├── ManagerDashboardActivity.kt
│   │   │   ├── VetDashboardActivity.kt
│   │   │   ├── PharmacistDashboardActivity.kt
│   │   │   ├── DairyDashboardActivity.kt
│   │   │   ├── AddAnimalActivity.kt
│   │   │   ├── NewTreatmentRequestActivity.kt
│   │   │   ├── CreateBatchActivity.kt
│   │   │   ├── PrescriptionActivity.kt
│   │   │   └── GenerateBillActivity.kt
│   │   ├── models/
│   │   │   ├── Animal.kt
│   │   │   ├── Batch.kt
│   │   │   ├── TreatmentRequest.kt
│   │   │   ├── Prescription.kt
│   │   │   ├── Bill.kt
│   │   │   └── Product.kt
│   ├── res/
│   │   ├── drawable/
│   │   ├── layout/
│   │   │   ├── activity_role_selection.xml
│   │   │   ├── activity_dashboard.xml
│   │   │   ├── activity_add_animal.xml
│   │   │   ├── activity_new_treatment_request.xml
│   │   │   ├── activity_create_batch.xml
│   │   │   ├── activity_prescription.xml
│   │   │   └── activity_generate_bill.xml
│   │   ├── values/
│   │   └── xml/
│   └── AndroidManifest.xml
└── build.gradle.kts
```

## 📱 Usage Guide

### 1. **Role Selection**
- Launch the app to see the role selection screen
- Choose from: Farmer, Veterinarian, Pharmacist, Farm Manager, Dairy Management
- Each role leads to its dedicated dashboard

### 2. **Dashboard Navigation**
- Each dashboard provides role-specific functionality
- Use action buttons to access forms and features
- Data is stored in-memory for demonstration

### 3. **Form Operations**
- Fill out forms with appropriate data
- Submit to add records to in-memory storage
- Receive confirmation dialogs on successful submission

### 4. **Data Management**
- All data is stored in mutable lists within activities
- No persistence - data resets on app restart
- Demonstrates CRUD operations for each entity type

## 🔧 Configuration

### Dependencies (build.gradle.kts)
```kotlin
dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
}
```

### Key Settings
- **ViewBinding**: Enabled in build.gradle.kts
- **Namespace**: com.meditrack.medi1
- **Min SDK**: 21
- **Target SDK**: 35

## 🎯 Design Decisions

### Why Activities Instead of Compose/Fragments?
- **Educational Purpose**: Demonstrates traditional Android development
- **Simplicity**: Easier to understand for beginners
- **Compatibility**: Works with older Android versions

### Why In-Memory Storage?
- **No Backend Required**: Completely offline functionality
- **Focus on UI/UX**: Emphasizes user interface design
- **Simplicity**: No complex data persistence setup

### Why ViewBinding?
- **Type Safety**: Compile-time view reference validation
- **Performance**: No runtime view lookups
- **Modern Practice**: Recommended by Android team

## 🚧 Limitations

- **No Data Persistence**: Data lost on app restart
- **No Real API Integration**: Mock data only
- **No User Authentication**: Single-user demo
- **No Offline Sync**: No data synchronization
- **Limited Error Handling**: Basic validation only

## 🔮 Future Enhancements

- [ ] **Room Database**: Replace in-memory storage with SQLite
- [ ] **Retrofit Integration**: Connect to REST APIs
- [ ] **Firebase Authentication**: Multi-user support
- [ ] **RecyclerView**: Better list displays
- [ ] **Navigation Component**: Modern navigation patterns
- [ ] **Jetpack Compose**: Modern UI toolkit migration

## 📄 License

This project is created for educational purposes and is available under the MIT License.

## 👨‍💻 Author

MediTrack Android Application
Built with ❤️ using Kotlin and Android Development best practices
