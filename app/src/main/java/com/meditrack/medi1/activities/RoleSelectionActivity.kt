package com.meditrack.medi1.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.databinding.ActivityRoleSelectionBinding

class RoleSelectionActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRoleSelectionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRoleSelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up click listeners for role selection buttons - navigate directly to dashboards
        binding.farmerButton.setOnClickListener {
            startActivity(Intent(this, FarmerDashboardActivity::class.java))
        }

        binding.vetButton.setOnClickListener {
            startActivity(Intent(this, VetDashboardActivity::class.java))
        }

        binding.pharmacistButton.setOnClickListener {
            startActivity(Intent(this, PharmacistDashboardActivity::class.java))
        }

        binding.farmManagerButton.setOnClickListener {
            startActivity(Intent(this, ManagerDashboardActivity::class.java))
        }

        binding.dairyManagementButton.setOnClickListener {
            startActivity(Intent(this, DairyDashboardActivity::class.java))
        }
    }
}
