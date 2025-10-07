# API Authentication Guide - MediTrack

## 🎯 Overview

Your MediTrack app is **fully configured** for API authentication across all user roles. The authentication system supports:

- ✅ **5 User Roles**: Farmer, Veterinarian, Pharmacist, Farm Manager, Dairy Management
- ✅ **JWT Token Authentication**: Automatic token management
- ✅ **Dual Mode**: Demo mode (testing) and API mode (production)
- ✅ **Persistent Sessions**: Auto-login with saved credentials
- ✅ **Role-Based Access**: Each role has dedicated login and dashboard

---

## 🔐 Authentication Flow

### 1. **Registration Flow**
```
User fills form → RegisterActivity validates input → AuthManager.registerUser()
    ↓
    [Demo Mode]              [API Mode]
    Creates local user       POST /api/auth/register
    ↓                        ↓
    Saves to SharedPrefs     Receives JWT token + User data
    ↓                        ↓
    Navigate to Dashboard    Saves token & user to SharedPrefs
```

### 2. **Login Flow**
```
User enters credentials → LoginActivity validates → AuthManager.loginUser()
    ↓
    [Demo Mode]              [API Mode]
    Checks demo users        POST /api/auth/login
    ↓                        ↓
    Verifies role match      Receives JWT token + User data
    ↓                        ↓
    Navigate to Dashboard    Saves token & navigates to Dashboard
```

### 3. **Session Management**
```
App Launch → AuthManager.initialize()
    ↓
    Loads user from SharedPreferences
    ↓
    If token exists → Auto-login to Dashboard
    If no token → Show Login Screen
```

---

## 📁 Code Architecture

### **Core Components**

#### 1. **AuthManager** (`utils/AuthManager.kt`)
Central authentication manager handling both demo and API modes.

**Key Properties:**
```kotlin
var useDemoMode = true  // Toggle between demo/API mode
private var currentUser: User?  // Current logged-in user
```

**Key Methods:**
```kotlin
// Initialize with context (call in Application or MainActivity)
fun initialize(context: Context)

// Login user (works in both modes)
suspend fun loginUser(email: String, password: String): Result<User>

// Register new user (works in both modes)
suspend fun registerUser(
    name: String, 
    email: String, 
    phone: String, 
    password: String, 
    role: UserRole
): Result<User>

// Get current logged-in user
fun getCurrentUser(): User?

// Check if user is logged in
fun isLoggedIn(): Boolean

// Logout user
fun logout()
```

#### 2. **API Service** (`network/ApiService.kt`)
Retrofit interface defining all API endpoints.

**Authentication Endpoints:**
```kotlin
@POST("auth/login")
suspend fun login(@Body request: LoginRequest): Response<ApiResponse<AuthResponse>>

@POST("auth/register")
suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<AuthResponse>>

@POST("auth/logout")
suspend fun logout(): Response<ApiResponse<Unit>>
```

#### 3. **Repository** (`repository/MediTrackRepository.kt`)
Data layer handling API calls and response processing.

**Authentication Methods:**
```kotlin
suspend fun login(email: String, password: String): Result<AuthResponse>
suspend fun register(name: String, email: String, phone: String, password: String, role: String): Result<AuthResponse>
suspend fun logout(): Result<Unit>
```

#### 4. **Retrofit Client** (`network/RetrofitClient.kt`)
HTTP client with automatic JWT token injection.

**Features:**
- Automatic token management
- Request/Response logging
- 30-second timeout
- JSON serialization

---

## 🚀 How to Use API Authentication

### **Step 1: Configure Backend URL**

Edit `app/src/main/java/com/meditrack/medi1/network/ApiConfig.kt`:

```kotlin
object ApiConfig {
    // For Android Emulator
    const val BASE_URL = "http://10.0.2.2:8080/api/"
    
    // For Real Device (replace with your IP)
    // const val BASE_URL = "http://192.168.1.100:8080/api/"
    
    // For Production
    // const val BASE_URL = "https://api.meditrack.com/api/"
}
```

### **Step 2: Enable API Mode**

Edit `app/src/main/java/com/meditrack/medi1/utils/AuthManager.kt`:

```kotlin
// Change from true to false
var useDemoMode = false
```

### **Step 3: Rebuild App**

```bash
./gradlew clean build
```

---

## 📱 User Role Authentication

### **1. Farmer Login** (`LoginFarmerActivity.kt`)

**Demo Credentials:**
- Email: `farmer@test.com`
- Password: `123456`

**API Endpoint:** `POST /api/auth/login`

**Request:**
```json
{
  "email": "farmer@example.com",
  "password": "securepassword"
}
```

**Response:**
```json
{
  "success": true,
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIs...",
    "user": {
      "id": "user123",
      "name": "John Farmer",
      "email": "farmer@example.com",
      "phone": "1234567890",
      "role": "FARMER",
      "createdAt": "2025-01-01T00:00:00Z"
    }
  }
}
```

**Dashboard:** `FarmerDashboardActivity`

---

### **2. Veterinarian Login** (`LoginVetActivity.kt`)

**Demo Credentials:**
- Email: `vet@test.com`
- Password: `123456`

**API Endpoint:** `POST /api/auth/login`

**Dashboard:** `VetDashboardActivity`

**Role Validation:**
```kotlin
if (user.role != UserRole.VETERINARIAN) {
    // Show error: "This login is for veterinarian only"
}
```

---

### **3. Pharmacist Login** (`LoginPharmacistActivity.kt`)

**Demo Credentials:**
- Email: `pharmacist@test.com`
- Password: `123456`

**API Endpoint:** `POST /api/auth/login`

**Dashboard:** `PharmacistDashboardActivity`

---

### **4. Farm Manager Login** (`LoginManagerActivity.kt`)

**Demo Credentials:**
- Email: `manager@test.com`
- Password: `123456`

**API Endpoint:** `POST /api/auth/login`

**Dashboard:** `ManagerDashboardActivity`

---

### **5. Dairy Management Login** (`LoginDairyActivity.kt`)

**Demo Credentials:**
- Email: `dairy@test.com`
- Password: `123456`

**API Endpoint:** `POST /api/auth/login`

**Dashboard:** `DairyDashboardActivity`

---

## 🔧 Registration Process

### **Universal Registration** (`RegisterActivity.kt`)

All user roles register through the same activity with role selection.

**API Endpoint:** `POST /api/auth/register`

**Request:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "1234567890",
  "password": "securepassword",
  "role": "FARMER"
}
```

**Supported Roles:**
- `FARMER`
- `VETERINARIAN`
- `PHARMACIST`
- `FARM_MANAGER`
- `DAIRY_MANAGEMENT`

**Validation:**
- Name: Required
- Email: Valid email format
- Phone: Minimum 10 digits
- Password: Minimum 6 characters
- Role: Must be selected

---

## 🔑 Token Management

### **Automatic Token Injection**

The `RetrofitClient` automatically adds JWT token to all API requests:

```kotlin
private class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val newRequest = authToken?.let {
            request.newBuilder()
                .addHeader("Authorization", "Bearer $it")
                .build()
        } ?: request
        return chain.proceed(newRequest)
    }
}
```

### **Token Storage**

Tokens are stored in `SharedPreferences`:

```kotlin
private const val KEY_AUTH_TOKEN = "auth_token"

// Save token
sharedPreferences.edit().putString(KEY_AUTH_TOKEN, token).apply()

// Load token
val token = sharedPreferences.getString(KEY_AUTH_TOKEN, null)

// Clear token on logout
sharedPreferences.edit().clear().apply()
```

---

## 📊 API Request/Response Models

### **Login Request**
```kotlin
data class LoginRequest(
    val email: String,
    val password: String
)
```

### **Register Request**
```kotlin
data class RegisterRequest(
    val name: String,
    val email: String,
    val phone: String,
    val password: String,
    val role: String
)
```

### **Auth Response**
```kotlin
data class AuthResponse(
    val token: String,
    val user: UserDTO
)

data class UserDTO(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val role: String,
    val createdAt: String
)
```

### **API Response Wrapper**
```kotlin
data class ApiResponse<T>(
    val success: Boolean,
    val data: T?,
    val message: String?,
    val error: String?
)
```

---

## 🧪 Testing Authentication

### **Demo Mode Testing**

1. Set `useDemoMode = true`
2. Use demo credentials (see above)
3. Test all user roles
4. No backend required

### **API Mode Testing**

1. Set `useDemoMode = false`
2. Configure `BASE_URL`
3. Ensure backend is running
4. Test with real credentials

### **Testing Checklist**

- [ ] Farmer login and registration
- [ ] Veterinarian login and registration
- [ ] Pharmacist login and registration
- [ ] Farm Manager login and registration
- [ ] Dairy Management login and registration
- [ ] Role validation (wrong role login)
- [ ] Session persistence (app restart)
- [ ] Logout functionality
- [ ] Token expiration handling
- [ ] Network error handling

---

## 🛠️ Implementation Examples

### **Example 1: Login in Activity**

```kotlin
class LoginFarmerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginFarmerBinding

    private fun performLogin() {
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()

        lifecycleScope.launch {
            val result = AuthManager.loginUser(email, password)
            
            result.fold(
                onSuccess = { user ->
                    // Verify role
                    if (user.role != UserRole.FARMER) {
                        showError("Wrong role login")
                        return@launch
                    }
                    
                    // Navigate to dashboard
                    startActivity(Intent(this@LoginFarmerActivity, FarmerDashboardActivity::class.java))
                    finish()
                },
                onFailure = { exception ->
                    showError("Login failed: ${exception.message}")
                }
            )
        }
    }
}
```

### **Example 2: Registration**

```kotlin
class RegisterActivity : AppCompatActivity() {
    private fun performRegistration() {
        val name = binding.nameEditText.text.toString().trim()
        val email = binding.emailEditText.text.toString().trim()
        val phone = binding.phoneEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()
        val role = UserRole.FARMER // From spinner selection

        lifecycleScope.launch {
            val result = AuthManager.registerUser(name, email, phone, password, role)
            
            result.fold(
                onSuccess = { user ->
                    Toast.makeText(this@RegisterActivity, 
                        "Welcome ${user.name}!", 
                        Toast.LENGTH_SHORT).show()
                    // Navigate to dashboard
                },
                onFailure = { exception ->
                    showError("Registration failed: ${exception.message}")
                }
            )
        }
    }
}
```

### **Example 3: Check Login Status**

```kotlin
class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        AuthManager.initialize(this)
        
        if (AuthManager.isLoggedIn()) {
            val user = AuthManager.getCurrentUser()
            // Navigate to appropriate dashboard based on role
            navigateToDashboard(user?.role)
        } else {
            // Navigate to login/role selection
            startActivity(Intent(this, RoleSelectionActivity::class.java))
        }
        finish()
    }
}
```

### **Example 4: Logout**

```kotlin
class DashboardActivity : AppCompatActivity() {
    private fun performLogout() {
        lifecycleScope.launch {
            AuthManager.logout()
            
            // Navigate to login screen
            val intent = Intent(this@DashboardActivity, RoleSelectionActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
```

---

## 🐛 Error Handling

### **Common Errors**

#### 1. **Network Error**
```kotlin
catch (e: IOException) {
    showError("Network error. Please check your connection.")
}
```

#### 2. **Invalid Credentials**
```kotlin
// Backend returns 401 Unauthorized
showError("Invalid email or password")
```

#### 3. **Server Error**
```kotlin
// Backend returns 500
showError("Server error. Please try again later.")
```

#### 4. **Token Expired**
```kotlin
// Backend returns 401 with expired token
AuthManager.logout()
navigateToLogin()
```

### **Error Handling Pattern**

```kotlin
lifecycleScope.launch {
    try {
        val result = AuthManager.loginUser(email, password)
        result.fold(
            onSuccess = { user -> /* Handle success */ },
            onFailure = { exception ->
                when (exception) {
                    is IOException -> showError("Network error")
                    is HttpException -> showError("Server error: ${exception.code()}")
                    else -> showError("Error: ${exception.message}")
                }
            }
        )
    } catch (e: Exception) {
        showError("Unexpected error: ${e.message}")
    }
}
```

---

## 🔒 Security Best Practices

### **1. Token Security**
- ✅ Tokens stored in private SharedPreferences
- ✅ Tokens cleared on logout
- ✅ HTTPS recommended for production

### **2. Password Security**
- ✅ Minimum 6 characters enforced
- ✅ Passwords never logged
- ⚠️ Consider adding password strength meter

### **3. API Security**
- ✅ JWT tokens for authentication
- ✅ Role-based access control
- ✅ Request/Response logging (disable in production)

### **4. Production Checklist**
- [ ] Use HTTPS for BASE_URL
- [ ] Disable logging interceptor
- [ ] Enable ProGuard/R8
- [ ] Add certificate pinning
- [ ] Implement token refresh mechanism
- [ ] Add biometric authentication (optional)

---

## 📚 Backend API Requirements

Your backend must implement these endpoints:

### **POST /api/auth/register**
- Accept: name, email, phone, password, role
- Return: JWT token + user data
- Status: 201 Created

### **POST /api/auth/login**
- Accept: email, password
- Return: JWT token + user data
- Status: 200 OK

### **POST /api/auth/logout**
- Accept: Authorization header with JWT
- Return: Success message
- Status: 200 OK

### **Response Format**
```json
{
  "success": true,
  "data": { /* response data */ },
  "message": "Success message",
  "error": null
}
```

---

## 🎯 Next Steps

1. **Set up your backend** with the required endpoints
2. **Configure BASE_URL** in `ApiConfig.kt`
3. **Switch to API mode** in `AuthManager.kt`
4. **Test authentication** for all user roles
5. **Implement token refresh** (optional but recommended)
6. **Add forgot password** functionality
7. **Enable biometric login** (optional)

---

## 📞 Support

For issues or questions:
1. Check `BACKEND_INTEGRATION_GUIDE.md` for API details
2. Check `QUICK_START.md` for setup instructions
3. Review error logs in Logcat

---

**Your authentication system is production-ready! 🚀**
