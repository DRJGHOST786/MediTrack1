package com.meditrack.medi1.activities

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.meditrack.medi1.activities.base.BaseDashboardActivity
import com.meditrack.medi1.databinding.ActivityManagerDashboardBinding
import com.meditrack.medi1.models.Animal
import com.meditrack.medi1.models.Batch
import com.meditrack.medi1.models.TreatmentRequest
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.repository.MediTrackRepository
import com.meditrack.medi1.utils.AuthManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ManagerDashboardActivity : BaseDashboardActivity() {
    private lateinit var binding: ActivityManagerDashboardBinding
    private lateinit var animals: MutableList<Animal>
    private lateinit var batches: MutableList<Batch>
    private lateinit var treatmentRequests: MutableList<TreatmentRequest>
    
    override val requiredRole: UserRole = UserRole.FARM_MANAGER
    override val dashboardActivityClass: Class<out AppCompatActivity> = ManagerDashboardActivity::class.java as Class<out AppCompatActivity>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityManagerDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get the current user
        val currentUser = AuthManager.getCurrentUser()
        val welcomeMessage = "Welcome, ${currentUser?.name ?: "Farm Manager"}!"
        binding.welcomeTextView.text = welcomeMessage

        // Initialize data
        initializeDummyData()
        updateDashboardContent()
        setupClickListeners()
    }

    private fun initializeDummyData() {
        animals = mutableListOf()
        batches = mutableListOf()
        treatmentRequests = mutableListOf()
        loadDataFromBackend()
    }
    
    private fun loadDataFromBackend() {
        showLoading(true)
        val repository = MediTrackRepository()
        
        lifecycleScope.launch {
            try {
                // Load animals
                val animalsResult = repository.getAnimals()
                animalsResult.fold(
                    onSuccess = { animalsList ->
                        animals = animalsList.toMutableList()
                        // Load other data after animals are loaded
                        loadAdditionalData()
                    },
                    onFailure = { exception ->
                        showError("Failed to load animals: ${exception.message}")
                        showLoading(false)
                    }
                )
            } catch (e: Exception) {
                showError("Error: ${e.message}")
                showLoading(false)
            }
        }
    }
    
    private suspend fun loadAdditionalData() {
        try {
            // Simulate API call for additional data
            delay(1000) // Simulate network delay

            // Dummy data for batches and treatment requests
            batches = mutableListOf(
                Batch(
                    id = "1",
                    name = "Spring 2023",
                    description = "Spring batch",
                    status = "active",
                    animalIds = listOf("1", "2"),
                    animalCount = 2,
                    quantity = 10
                ),
                Batch(
                    id = "2",
                    name = "Summer 2023",
                    description = "Summer batch",
                    status = "active",
                    animalCount = 0,
                    quantity = 20
                )
            )

            treatmentRequests = mutableListOf(
                TreatmentRequest(
                    id = "1",
                    animalId = "1",
                    animalName = "Cow 1",
                    symptoms = "Vaccination needed",
                    priority = "Medium",
                    requestedDate = "2023-10-10",
                    requestedBy = "Manager",
                    status = "Pending",
                    assignedVet = null,
                    treatmentNotes = null
                ),
                TreatmentRequest(
                    id = "2",
                    animalId = "2",
                    animalName = "Cow 2",
                    symptoms = "Deworming",
                    priority = "Low",
                    requestedDate = "2023-10-05",
                    requestedBy = "Manager",
                    status = "Completed",
                    assignedVet = "Dr. Smith",
                    treatmentNotes = "Completed successfully"
                )
            )

            // Update UI on the main thread
            withContext(Dispatchers.Main) {
                updateDashboardContent()
                showLoading(false)
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                showError("Error loading additional data: ${e.message}")
                showLoading(false)
            }
        }
    }

    @SuppressLint("DefaultLocale")
    private fun updateDashboardContent() {
        // The dashboard content is now handled by the XML layout
        // We can update specific UI elements here if needed
        
        // For example, if you want to show the number of pending treatments:
        // binding.someTextView.text = "${treatmentRequests.count { it.status == "Pending" }} Pending"
        
        // Or update the welcome message with dynamic data:
        // binding.welcomeTextView.text = "Welcome, ${AuthManager.getCurrentUser()?.name ?: "Manager"}!"
    }

    private fun setupClickListeners() {
        // Request Treatment
        binding.requestTreatmentButton.setOnClickListener {
            startActivity(Intent(this, NewTreatmentRequestActivity::class.java))
        }

        // Treatment History
        binding.generateReportsButton.setOnClickListener {
            startActivity(Intent(this, TreatmentHistoryActivity::class.java))
        }

        // View Bills
        binding.viewBillsButton.setOnClickListener {
            startActivity(Intent(this, ManagerBillListActivity::class.java))
        }
    }

    override fun showLoading(show: Boolean) {
        // Loading state can be handled with a dialog or progress bar if needed
        // Currently, we're not showing any loading indicator in the XML
        if (show) {
            // Show loading state if needed
        } else {
            // Hide loading state if needed
        }
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
    
    companion object {
        /**
         * Creates an intent for starting ManagerDashboardActivity
         */
        fun newIntent(context: Context): Intent {
            return Intent(context, ManagerDashboardActivity::class.java).apply {
                // Add any default extras here if needed
            }
        }
    }
}
