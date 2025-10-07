# MediTrack Backend Integration Guide

## 📋 Overview
Your Android app is now ready for backend connection! It includes a complete networking layer with Retrofit, API services, and a repository pattern.

## 🎯 Current Status
- ✅ **Demo Mode**: Currently enabled (works without backend)
- 🔄 **API Mode**: Ready to switch when backend is available

---

## 🏗️ Architecture

### **Network Layer Structure**
```
app/src/main/java/com/meditrack/medi1/
├── network/
│   ├── ApiConfig.kt          # API configuration & endpoints
│   ├── ApiService.kt          # Retrofit API interface
│   ├── ApiResponse.kt         # Response models & DTOs
│   └── RetrofitClient.kt      # Retrofit instance & HTTP client
├── repository/
│   └── MediTrackRepository.kt # Data repository layer
└── utils/
    └── AuthManager.kt         # Authentication manager (updated)
```

---

## 🔧 Configuration

### **1. Update Backend URL**

Edit `ApiConfig.kt`:
```kotlin
const val BASE_URL = "http://YOUR_SERVER_IP:PORT/api/"
```

**Examples:**
- Local development (Emulator): `"http://10.0.2.2:8080/api/"`
- Local development (Real device): `"http://192.168.1.100:8080/api/"`
- Production: `"https://api.meditrack.com/api/"`

### **2. Switch to API Mode**

In `AuthManager.kt`, change:
```kotlin
var useDemoMode = true  // Change to false
```

---

## 📡 API Endpoints

### **Authentication**
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/login` | User login |
| POST | `/auth/register` | User registration |
| POST | `/auth/logout` | User logout |

### **Animals**
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/animals` | Get all animals |
| GET | `/animals/{id}` | Get animal by ID |
| POST | `/animals` | Create new animal |
| PUT | `/animals/{id}` | Update animal |
| DELETE | `/animals/{id}` | Delete animal |

### **Treatment Requests**
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/treatments` | Get all treatments |
| GET | `/treatments/{id}` | Get treatment by ID |
| POST | `/treatments` | Create treatment request |
| PUT | `/treatments/{id}` | Update treatment |
| DELETE | `/treatments/{id}` | Delete treatment |

### **Prescriptions**
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/prescriptions` | Get all prescriptions |
| GET | `/prescriptions/{id}` | Get prescription by ID |
| POST | `/prescriptions` | Create prescription |
| PUT | `/prescriptions/{id}` | Update prescription |
| DELETE | `/prescriptions/{id}` | Delete prescription |

### **Batches, Products, Bills**
Similar CRUD operations available for:
- `/batches`
- `/products`
- `/bills`

---

## 📝 Expected API Response Format

### **Success Response**
```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "error": null
}
```

### **Error Response**
```json
{
  "success": false,
  "message": null,
  "data": null,
  "error": "Error message here"
}
```

### **Login/Register Response**
```json
{
  "success": true,
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIs...",
    "user": {
      "id": "user123",
      "name": "John Doe",
      "email": "john@example.com",
      "phone": "1234567890",
      "role": "FARMER",
      "createdAt": "2024-01-15T10:30:00Z"
    }
  }
}
```

---

## 🔐 Authentication Flow

### **1. Login Request**
```json
POST /auth/login
{
  "email": "farmer@test.com",
  "password": "123456"
}
```

### **2. Backend Returns**
```json
{
  "success": true,
  "data": {
    "token": "JWT_TOKEN_HERE",
    "user": { ... }
  }
}
```

### **3. App Stores Token**
- Token saved in SharedPreferences
- Token automatically added to all subsequent requests as:
  ```
  Authorization: Bearer JWT_TOKEN_HERE
  ```

---

## 💻 Usage Examples

### **Example 1: Fetch Animals**
```kotlin
class FarmerDashboardActivity : AuthenticatedActivity() {
    private val repository = MediTrackRepository()
    
    private fun loadAnimals() {
        lifecycleScope.launch {
            val result = repository.getAnimals()
            result.fold(
                onSuccess = { animals ->
                    // Update UI with animals list
                    displayAnimals(animals)
                },
                onFailure = { exception ->
                    // Show error message
                    Toast.makeText(this@FarmerDashboardActivity, 
                        "Error: ${exception.message}", 
                        Toast.LENGTH_SHORT).show()
                }
            )
        }
    }
}
```

### **Example 2: Create Animal**
```kotlin
private fun saveAnimal() {
    val animal = Animal(
        id = "",  // Backend will generate ID
        name = binding.nameEditText.text.toString(),
        species = binding.speciesEditText.text.toString(),
        age = binding.ageEditText.text.toString().toInt(),
        weight = binding.weightEditText.text.toString().toDouble(),
        healthStatus = "Healthy",
        dateOfBirth = binding.dateOfBirthEditText.text.toString(),
        location = binding.locationEditText.text.toString(),
        owner = binding.ownerEditText.text.toString()
    )
    
    lifecycleScope.launch {
        val result = repository.createAnimal(animal)
        result.fold(
            onSuccess = { createdAnimal ->
                Toast.makeText(this@AddAnimalActivity, 
                    "Animal created successfully!", 
                    Toast.LENGTH_SHORT).show()
                finish()
            },
            onFailure = { exception ->
                Toast.makeText(this@AddAnimalActivity, 
                    "Error: ${exception.message}", 
                    Toast.LENGTH_SHORT).show()
            }
        )
    }
}
```

---

## 🧪 Testing

### **Demo Mode (Current)**
- Works without backend
- Uses hardcoded demo users:
  - `farmer@test.com` / `123456`
  - `vet@test.com` / `123456`
  - `pharmacist@test.com` / `123456`
  - `manager@test.com` / `123456`
  - `dairy@test.com` / `123456`

### **API Mode Testing**
1. Set `useDemoMode = false` in `AuthManager.kt`
2. Update `BASE_URL` in `ApiConfig.kt`
3. Ensure backend is running
4. Test login with real credentials

---

## 🛠️ Backend Requirements

Your backend should implement:

### **1. Authentication Endpoints**
- POST `/api/auth/login`
- POST `/api/auth/register`
- POST `/api/auth/logout`

### **2. CRUD Endpoints for:**
- Animals
- Treatment Requests
- Prescriptions
- Batches
- Products
- Bills

### **3. Response Format**
All responses should follow the `ApiResponse<T>` format:
```kotlin
{
  "success": boolean,
  "message": string | null,
  "data": T | null,
  "error": string | null
}
```

### **4. Authentication**
- Use JWT tokens
- Accept `Authorization: Bearer <token>` header
- Return token on login/register

---

## 🔍 Debugging

### **Enable Logging**
HTTP requests/responses are logged automatically. Check Logcat for:
```
OkHttp: --> POST /api/auth/login
OkHttp: {"email":"farmer@test.com","password":"123456"}
OkHttp: <-- 200 OK
```

### **Common Issues**

**1. Connection Refused**
- Check if backend is running
- Verify BASE_URL is correct
- For emulator, use `10.0.2.2` instead of `localhost`

**2. 401 Unauthorized**
- Token might be expired
- Check if token is being sent in headers
- Verify backend authentication logic

**3. Timeout**
- Increase timeout in `ApiConfig.kt`
- Check network connection
- Verify backend is responding

---

## 📦 Dependencies Added

```gradle
// Networking
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")
implementation("com.squareup.okhttp3:okhttp:4.12.0")
implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

// Lifecycle
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

// JSON
implementation("com.google.code.gson:gson:2.10.1")
```

---

## ✅ Checklist

Before going live with backend:

- [ ] Update `BASE_URL` in `ApiConfig.kt`
- [ ] Set `useDemoMode = false` in `AuthManager.kt`
- [ ] Test all API endpoints
- [ ] Verify authentication flow
- [ ] Test error handling
- [ ] Add proper loading indicators
- [ ] Handle network errors gracefully
- [ ] Test on real device (not just emulator)
- [ ] Verify HTTPS in production

---

## 🚀 Next Steps

1. **Develop Backend API** matching the endpoints defined
2. **Test with Postman** or similar tool
3. **Update BASE_URL** to your backend
4. **Switch to API Mode** (`useDemoMode = false`)
5. **Test thoroughly** with real data

---

## 📞 Support

For questions about the API integration, check:
- `ApiService.kt` - All available endpoints
- `MediTrackRepository.kt` - How to call APIs
- `AuthManager.kt` - Authentication logic

**Your app is now backend-ready! 🎉**
