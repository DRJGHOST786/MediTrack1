package com.meditrack.medi1.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.meditrack.medi1.databinding.ActivityFarmerDashboardBinding
import com.meditrack.medi1.models.Animal
import com.meditrack.medi1.models.TreatmentRequest
import com.meditrack.medi1.models.UserRole
import kotlinx.coroutines.launch
import android.content.Context

class FarmerDashboardActivity : AuthenticatedActivity() {
    private lateinit var binding: ActivityFarmerDashboardBinding
    private lateinit var animals: MutableList<Animal>
    private lateinit var treatmentRequests: MutableList<TreatmentRequest>

    override val requiredRole: UserRole = UserRole.FARMER
    override val dashboardActivityClass: Class<out AppCompatActivity> =
        FarmerDashboardActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFarmerDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Update welcome message with current user name
        val currentUser = getCurrentUser()
        binding.welcomeTextView.text = "Welcome, ${currentUser.name}!"

        // Initialize empty lists
        animals = mutableListOf()
        treatmentRequests = mutableListOf()

        // Load data from backend
        loadAnimalsFromBackend()
        loadTreatmentRequestsFromBackend()

        // Set up button click listeners
        setupClickListeners()
        
        // Update the UI with the loaded data
        updateDashboardContent()
    }
    
    companion object {
        /**
         * Creates an intent for starting FarmerDashboardActivity
         */
        fun newIntent(context: Context): Intent {
            return Intent(context, FarmerDashboardActivity::class.java).apply {
                // Add any default extras here if needed
            }
        }
    }

    private fun loadAnimalsFromBackend() {
        lifecycleScope.launch {
            try {
                val repository = com.meditrack.medi1.repository.MediTrackRepository()
                val result = repository.getAnimals()

                result.fold(
                    onSuccess = { animalsList ->
                        animals.clear()
                        animals.addAll(animalsList)
                        updateDashboardContent()
                    },
                    onFailure = { exception ->
                        Toast.makeText(
                            this@FarmerDashboardActivity,
                            "Failed to load animals: ${exception.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            } catch (e: Exception) {
                Toast.makeText(
                    this@FarmerDashboardActivity,
                    "Error loading animals: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun loadTreatmentRequestsFromBackend() {
        lifecycleScope.launch {
            try {
                val repository = com.meditrack.medi1.repository.MediTrackRepository()
                val result = repository.getTreatmentRequests()

                result.fold(
                    onSuccess = { requestsList ->
                        treatmentRequests.clear()
                        treatmentRequests.addAll(requestsList)
                        updateDashboardContent()
                    },
                    onFailure = { exception ->
                        Toast.makeText(
                            this@FarmerDashboardActivity,
                            "Failed to load treatments: ${exception.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            } catch (e: Exception) {
                Toast.makeText(
                    this@FarmerDashboardActivity,
                    "Error loading treatments: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun updateDashboardContent() {
        val content = buildString {
            append("🐄 Farmer Dashboard\n\n")
            append("📊 Summary:\n")
            append("• Total Animals: ${animals.size}\n")
            append("• Healthy: ${animals.count { it.healthStatus == "Healthy" }}\n")
            append("• Need Attention: ${animals.count { it.healthStatus != "Healthy" }}\n")
            append("• Pending Treatments: ${treatmentRequests.count { it.status == "Pending" }}\n\n")
            append("🚨 Recent Activities:\n")
            append("• ${treatmentRequests.size} treatment requests submitted\n")
        }
        binding.dashboardContentTextView.text = content
    }

    fun setupClickListeners() {
        // Add any button click listeners here
        binding.addAnimalButton.setOnClickListener {
            // Navigate to add animal screen
            startActivity(Intent(this, AddAnimalActivity::class.java))
        }

        binding.viewAnimalsButton.setOnClickListener {
            // Navigate to animal list screen
            startActivity(Intent(this, AnimalListActivity::class.java))
        }

        binding.requestTreatmentButton.setOnClickListener {
            // Navigate to request treatment screen
            startActivity(Intent(this, NewTreatmentRequestActivity::class.java))
        }

        binding.viewTreatmentsButton.setOnClickListener {
            // Navigate to treatment history screen
            startActivity(Intent(this, TreatmentHistoryActivity::class.java))
        }

        binding.viewBillsButton.setOnClickListener {
            // Navigate to bill list screen
            startActivity(Intent(this, BillListActivity::class.java))
        }
    }
}
