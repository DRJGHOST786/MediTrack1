package com.meditrack.medi1.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.MainActivity
import com.meditrack.medi1.databinding.ActivitySplashBinding
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.utils.AuthManager

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize AuthManager
        AuthManager.initialize(this)

        // Hide the action bar for splash screen
        supportActionBar?.hide()

        // Navigate to appropriate screen after checking authentication
        Handler(Looper.getMainLooper()).postDelayed({
            checkAuthenticationStatus()
        }, 1000)
    }

    private fun checkAuthenticationStatus() {
        // Go to main activity (role selection screen)
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun navigateToDashboard(role: UserRole) {
        val intent = when (role) {
            UserRole.FARMER -> Intent(this, FarmerDashboardActivity::class.java)
            UserRole.VETERINARIAN -> Intent(this, VetDashboardActivity::class.java)
            UserRole.PHARMACIST -> Intent(this, PharmacistDashboardActivity::class.java)
            UserRole.FARM_MANAGER -> Intent(this, ManagerDashboardActivity::class.java)
            UserRole.DAIRY_MANAGEMENT -> Intent(this, DairyDashboardActivity::class.java)
        }

        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Clean up AuthManager resources
        AuthManager.close()
    }
}
