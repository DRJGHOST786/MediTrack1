package com.meditrack.medi1.activities.base

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.MainActivity

/**
 * Base activity for all dashboard activities.
 * Provides common functionality and enforces role-based access control.
 */
abstract class BaseDashboardActivity : AppCompatActivity() {
    
    // Abstract properties to be implemented by subclasses
    abstract val requiredRole: UserRole
    abstract val dashboardActivityClass: Class<out AppCompatActivity>
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        checkUserRole()
    }
    
    /**
     * Verifies that the current user has the required role to access this dashboard.
     * If not, the user will be redirected to the appropriate dashboard or login screen.
     */
    private fun checkUserRole() {
        val currentUser = com.meditrack.medi1.utils.AuthManager.getCurrentUser()
        
        if (currentUser == null) {
            // No user is logged in, redirect to login
            startActivity(com.meditrack.medi1.MainActivity.newIntent(this))
            finish()
            return
        }
        
        if (currentUser.role != requiredRole) {
            // User doesn't have the required role, redirect to their dashboard
            val intent = when (currentUser.role) {
                UserRole.FARMER -> com.meditrack.medi1.activities.FarmerDashboardActivity.newIntent(this)
                UserRole.FARM_MANAGER -> com.meditrack.medi1.activities.ManagerDashboardActivity.newIntent(this)
                UserRole.VETERINARIAN -> com.meditrack.medi1.activities.VetDashboardActivity.newIntent(this)
                UserRole.PHARMACIST -> com.meditrack.medi1.activities.PharmacistDashboardActivity.newIntent(this)
                UserRole.DAIRY_MANAGEMENT-> com.meditrack.medi1.activities.DairyDashboardActivity.newIntent(this)
                else -> com.meditrack.medi1.MainActivity.newIntent(this)
            }
            startActivity(intent)
            finish()
        }
    }
    
    /**
     * Shows a loading indicator
     */
    protected open fun showLoading(show: Boolean) {
        // To be implemented by subclasses with their own loading indicators
    }
    
    /**
     * Shows an error message
     */
    protected open fun showError(message: String) {
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_LONG).show()
    }

    companion object {
        /**
         * Creates an intent for starting a dashboard activity
         */
        inline fun <reified T : BaseDashboardActivity> newIntent(context: android.content.Context): android.content.Intent {
            return android.content.Intent(context, T::class.java).apply {
                flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
        }
    }
}
