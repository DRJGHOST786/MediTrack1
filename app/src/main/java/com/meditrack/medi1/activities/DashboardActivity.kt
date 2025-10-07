package com.meditrack.medi1.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get the selected role from intent
        val selectedRole = intent.getStringExtra("USER_ROLE") ?: "Unknown"

        // Update welcome message based on selected role
        binding.welcomeTextView.text = "Welcome, $selectedRole!"

        // Update dashboard content based on role
        val dashboardContent = when (selectedRole) {
            "Farmer" -> "Farmer Dashboard: Manage your livestock, track health records, and monitor farm activities."
            "Veterinarian" -> "Veterinarian Dashboard: Access animal health records, schedule treatments, and manage medical inventory."
            "Pharmacist" -> "Pharmacist Dashboard: Manage medication inventory, track prescriptions, and handle pharmaceutical supplies."
            "Farm Manager" -> "Farm Manager Dashboard: Oversee farm operations, manage staff, and analyze farm performance data."
            else -> "Dashboard: Role-specific content will be displayed here."
        }

        binding.dashboardContentTextView.text = dashboardContent
    }
}
