# MediTrack - Quick Start Guide

## 🎯 Your App is Backend-Ready!

### Current Status
✅ **Working in Demo Mode** - No backend needed for testing
🔄 **Ready for Backend** - Just flip a switch when ready!

---

## 🚀 Quick Setup (3 Steps)

### **Step 1: Configure Backend URL**
Open `app/src/main/java/com/meditrack/medi1/network/ApiConfig.kt`

```kotlin
const val BASE_URL = "http://YOUR_SERVER_IP:PORT/api/"
```

### **Step 2: Switch to API Mode**
Open `app/src/main/java/com/meditrack/medi1/utils/AuthManager.kt`

```kotlin
var useDemoMode = false  // Change from true to false
```

### **Step 3: Sync & Build**
```bash
./gradlew clean build
```

That's it! Your app will now connect to your backend! 🎉

---

## 📱 Demo Credentials (Demo Mode)

| Role | Email | Password |
|------|-------|----------|
| Farmer | farmer@test.com | 123456 |
| Veterinarian | vet@test.com | 123456 |
| Pharmacist | pharmacist@test.com | 123456 |
| Farm Manager | manager@test.com | 123456 |
| Dairy Management | dairy@test.com | 123456 |

---

## 🔧 What's Included

### ✅ Networking Layer
- **Retrofit** - REST API client
- **OkHttp** - HTTP client with logging
- **Gson** - JSON serialization
- **Coroutines** - Async operations

### ✅ API Services
- Authentication (Login/Register/Logout)
- Animals CRUD
- Treatment Requests CRUD
- Prescriptions CRUD
- Batches CRUD
- Products CRUD
- Bills CRUD

### ✅ Features
- JWT Token authentication
- Automatic token management
- Request/Response logging
- Error handling
- SharedPreferences for persistence

---

## 📚 Files Created

```
network/
├── ApiConfig.kt          # Configuration
├── ApiService.kt         # API endpoints
├── ApiResponse.kt        # Response models
└── RetrofitClient.kt     # HTTP client

repository/
└── MediTrackRepository.kt  # Data layer

utils/
└── AuthManager.kt        # Updated with API support
```

---

## 🔍 Example Usage

### Fetch Data from Backend
```kotlin
lifecycleScope.launch {
    val repository = MediTrackRepository()
    val result = repository.getAnimals()
    
    result.fold(
        onSuccess = { animals ->
            // Use the data
            displayAnimals(animals)
        },
        onFailure = { error ->
            // Handle error
            showError(error.message)
        }
    )
}
```

---

## 📖 Full Documentation

See `BACKEND_INTEGRATION_GUIDE.md` for:
- Complete API endpoint list
- Request/Response examples
- Backend requirements
- Troubleshooting guide
- Advanced usage

---

## ⚡ Quick Commands

### Build Project
```bash
./gradlew build
```

### Clean Build
```bash
./gradlew clean build
```

### Run on Device
```bash
./gradlew installDebug
```

---

## 🎨 App Flow

```
Splash Screen
    ↓
Role Selection (MainActivity)
    ↓
Login Screen (per role)
    ↓
Dashboard (per role)
```

---

## 🐛 Troubleshooting

### "Cannot connect to backend"
1. Check if backend is running
2. Verify BASE_URL is correct
3. For emulator, use `10.0.2.2` not `localhost`

### "ViewBinding errors"
1. Sync Project with Gradle Files
2. Build → Clean Project
3. Build → Rebuild Project

### "Demo mode not working"
- Ensure `useDemoMode = true` in AuthManager.kt
- Use demo credentials listed above

---

## ✅ Ready to Deploy?

Before production:
- [ ] Update BASE_URL to production server
- [ ] Set useDemoMode = false
- [ ] Test all features with real backend
- [ ] Enable ProGuard for release build
- [ ] Test on multiple devices
- [ ] Add crash reporting (Firebase Crashlytics)

---

**Need help? Check BACKEND_INTEGRATION_GUIDE.md for detailed documentation!** 📚
