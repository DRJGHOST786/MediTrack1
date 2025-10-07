package com.meditrack.medi1.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.models.User
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.utils.AuthManager

/**
 * Base activity for all dashboard screens
 * No authentication required - simplified for direct access
 */
abstract class AuthenticatedActivity : AppCompatActivity() {
    
    // Subclasses must define their required role
    protected abstract val requiredRole: UserRole
    
    // Subclasses must define their dashboard activity class
    protected abstract val dashboardActivityClass: Class<out AppCompatActivity>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Set the user role for this session
        AuthManager.setCurrentUserRole(requiredRole)
    }

    protected fun getCurrentUser(): User {
        return AuthManager.getCurrentUser() 
            ?: User("default", "Test User", "test@meditrack.com", "1234567890", requiredRole, "")
    }

    protected fun logout() {
        AuthManager.logout()
    }
}
