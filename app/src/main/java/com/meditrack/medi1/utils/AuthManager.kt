package com.meditrack.medi1.utils

import android.content.Context
import android.content.SharedPreferences
import com.meditrack.medi1.models.User
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.network.RetrofitClient
import com.meditrack.medi1.repository.MediTrackRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object AuthManager {
    private const val PREFS_NAME = "MediTrackPrefs"
    private const val KEY_AUTH_TOKEN = "auth_token"
    private const val KEY_USER_ID = "user_id"
    private const val KEY_USER_NAME = "user_name"
    private const val KEY_USER_EMAIL = "user_email"
    private const val KEY_USER_PHONE = "user_phone"
    private const val KEY_USER_ROLE = "user_role"
    
    private lateinit var sharedPreferences: SharedPreferences
    private val repository = MediTrackRepository()
    private var currentUser: User? = null
    
    // Toggle between API and demo mode
    var useDemoMode = true     // Set to true for demo mode, false for API mode

    fun initialize(context: Context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        loadUserFromPrefs()
    }

    private fun loadUserFromPrefs() {
        val token = sharedPreferences.getString(KEY_AUTH_TOKEN, null)
        val userId = sharedPreferences.getString(KEY_USER_ID, null)
        val userName = sharedPreferences.getString(KEY_USER_NAME, null)
        val userEmail = sharedPreferences.getString(KEY_USER_EMAIL, null)
        val userPhone = sharedPreferences.getString(KEY_USER_PHONE, null)
        val userRoleString = sharedPreferences.getString(KEY_USER_ROLE, null)
        
        if (token != null && userId != null && userName != null && userEmail != null && userRoleString != null) {
            RetrofitClient.setAuthToken(token)
            currentUser = User(
                id = userId,
                name = userName,
                email = userEmail,
                phone = userPhone ?: "",
                role = UserRole.valueOf(userRoleString),
                createdAt = ""
            )
        }
    }

    suspend fun loginUser(email: String, password: String): Result<User> = withContext(Dispatchers.IO) {
        try {
            if (useDemoMode) {
                // Demo mode - simulate login
                return@withContext loginDemoUser(email, password)
            }
            
            // API mode - call backend
            val result = repository.login(email, password)
            
            result.fold(
                onSuccess = { authResponse ->
                    // Save token
                    RetrofitClient.setAuthToken(authResponse.token)
                    
                    // Convert DTO to User model
                    val user = User(
                        id = authResponse.user.id,
                        name = authResponse.user.name ?: "User",
                        email = authResponse.user.email,
                        phone = authResponse.user.phone ?: "",
                        role = UserRole.valueOf(authResponse.user.role.uppercase().replace(" ", "_")),
                        createdAt = authResponse.user.createdAt ?: ""
                    )
                    
                    // Save to preferences
                    saveUserToPrefs(authResponse.token, user)
                    currentUser = user
                    
                    Result.success(user)
                },
                onFailure = { exception ->
                    Result.failure(exception)
                }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun registerUser(
        name: String,
        email: String,
        phone: String,
        password: String,
        role: UserRole
    ): Result<User> = withContext(Dispatchers.IO) {
        try {
            if (useDemoMode) {
                // Demo mode - simulate registration
                return@withContext registerDemoUser(name, email, phone, password, role)
            }
            
            // API mode - call backend
            val result = repository.register(name, email, phone, password, role.name)
            
            result.fold(
                onSuccess = { authResponse ->
                    // Save token
                    RetrofitClient.setAuthToken(authResponse.token)
                    
                    // Convert DTO to User model
                    val user = User(
                        id = authResponse.user.id,
                        name = authResponse.user.name ?: "User",
                        email = authResponse.user.email,
                        phone = authResponse.user.phone ?: "",
                        role = UserRole.valueOf(authResponse.user.role.uppercase().replace(" ", "_")),
                        createdAt = authResponse.user.createdAt ?: ""
                    )
                    
                    // Save to preferences
                    saveUserToPrefs(authResponse.token, user)
                    currentUser = user
                    
                    Result.success(user)
                },
                onFailure = { exception ->
                    Result.failure(exception)
                }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun saveUserToPrefs(token: String, user: User) {
        sharedPreferences.edit().apply {
            putString(KEY_AUTH_TOKEN, token)
            putString(KEY_USER_ID, user.id)
            putString(KEY_USER_NAME, user.name)
            putString(KEY_USER_EMAIL, user.email)
            putString(KEY_USER_PHONE, user.phone)
            putString(KEY_USER_ROLE, user.role.name)
            apply()
        }
    }

    fun getCurrentUser(): User? {
        return currentUser
    }

    fun isLoggedIn(): Boolean {
        return currentUser != null
    }

    fun setCurrentUserRole(role: UserRole) {
        currentUser = currentUser?.copy(role = role)
    }

    fun logout() {
        currentUser = null
        RetrofitClient.setAuthToken(null)
        sharedPreferences.edit().clear().apply()
    }

    fun close() {
        // Clean up resources if needed
    }
    
    // ==================== Demo Mode Functions ====================
    private fun loginDemoUser(email: String, password: String): Result<User> {
        // Demo credentials
        val demoUsers = mapOf(
            "farmer@test.com" to Pair("123456", User("1", "John Farmer", "farmer@test.com", "1234567890", UserRole.FARMER, "")),
            "vet@test.com" to Pair("123456", User("2", "Dr. Smith", "vet@test.com", "1234567891", UserRole.VETERINARIAN, "")),
            "pharmacist@test.com" to Pair("123456", User("3", "Jane Pharmacist", "pharmacist@test.com", "1234567892", UserRole.PHARMACIST, "")),
            "manager@test.com" to Pair("123456", User("4", "Mike Manager", "manager@test.com", "1234567893", UserRole.FARM_MANAGER, "")),
            "dairy@test.com" to Pair("123456", User("5", "Sarah Dairy", "dairy@test.com", "1234567894", UserRole.DAIRY_MANAGEMENT, ""))
        )
        
        val userCredentials = demoUsers[email]
        return if (userCredentials != null && userCredentials.first == password) {
            currentUser = userCredentials.second
            saveUserToPrefs("demo_token", userCredentials.second)
            Result.success(userCredentials.second)
        } else {
            Result.failure(Exception("Invalid credentials"))
        }
    }
    
    private fun registerDemoUser(name: String, email: String, phone: String, password: String, role: UserRole): Result<User> {
        val user = User(
            id = System.currentTimeMillis().toString(),
            name = name,
            email = email,
            phone = phone,
            role = role,
            createdAt = ""
        )
        currentUser = user
        saveUserToPrefs("demo_token", user)
        return Result.success(user)
    }
}

