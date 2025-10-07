package com.meditrack.medi1.activities

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.meditrack.medi1.databinding.ActivityVetDashboardBinding
import com.meditrack.medi1.models.Animal
import com.meditrack.medi1.models.Medication
import com.meditrack.medi1.models.Prescription
import com.meditrack.medi1.models.TreatmentRequest
import kotlinx.coroutines.launch

class VetDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVetDashboardBinding
    private lateinit var animals: MutableList<Animal>
    private lateinit var treatmentRequests: MutableList<TreatmentRequest>
    private lateinit var prescriptions: MutableList<Prescription>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVetDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get the selected role from intent
        val selectedRole = intent.getStringExtra("USER_ROLE") ?: "Veterinarian"

        // Update welcome message
        binding.welcomeTextView.text = "Welcome, Dr. $selectedRole!"

        // Initialize empty lists
        animals = mutableListOf()
        treatmentRequests = mutableListOf()
        prescriptions = mutableListOf()

        // Load data from backend
        loadDataFromBackend()

        // Update dashboard content
        updateDashboardContent()

        // Set up button click listeners
        setupClickListeners()
    }

    companion object {
        /**
         * Creates an intent for starting VetDashboardActivity
         */
        fun newIntent(context: Context): Intent {
            return Intent(context, VetDashboardActivity::class.java).apply {
                // Add any default extras here if needed
            }
        }
    }

    private fun loadDataFromBackend() {
        val repository = com.meditrack.medi1.repository.MediTrackRepository()
        
        lifecycleScope.launch {
            // Load animals
            try {
                val animalsResult = repository.getAnimals()
                animalsResult.fold(
                    onSuccess = { animalsList ->
                        animals.clear()
                        animals.addAll(animalsList)
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error silently or show message */ }
                )
            } catch (e: Exception) { /* Handle error */ }
            
            // Load treatment requests
            try {
                val treatmentsResult = repository.getTreatmentRequests()
                treatmentsResult.fold(
                    onSuccess = { requestsList ->
                        treatmentRequests.clear()
                        treatmentRequests.addAll(requestsList)
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error silently or show message */ }
                )
            } catch (e: Exception) { /* Handle error */ }
            
            // Load prescriptions
            try {
                val prescriptionsResult = repository.getPrescriptions()
                prescriptionsResult.fold(
                    onSuccess = { prescriptionsList ->
                        prescriptions.clear()
                        prescriptions.addAll(prescriptionsList)
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error silently or show message */ }
                )
            } catch (e: Exception) { /* Handle error */ }
        }
    }

    private fun updateDashboardContent() {
        val content = buildString {
            append("🩺 Veterinarian Dashboard\n\n")
            append("📊 Today's Schedule:\n")
            append("• Pending Cases: ${treatmentRequests.count { it.status == "Pending" }}\n")
            append("• In Progress: ${treatmentRequests.count { it.status == "In Progress" }}\n")
            append("• Active Prescriptions: ${prescriptions.size}\n")
            append("• Animals Under Care: ${animals.count { it.healthStatus == "Under Treatment" }}\n\n")
            append("📋 Priority Cases:\n")
            val urgentCases = treatmentRequests.filter { it.priority == "High" || it.status == "Pending" }
            urgentCases.forEach { request ->
                append("• ${request.animalName}: ${request.symptoms}\n")
            }
        }
        binding.dashboardContentTextView.text = content
    }

    private fun setupClickListeners() {
        // View Cases button
        binding.viewCasesButton.setOnClickListener {
            showTreatmentCases()
        }

        // Create Prescription button
        binding.createPrescriptionButton.setOnClickListener {
            startActivity(Intent(this, PrescriptionActivity::class.java))
        }

        // Animal Records button
        binding.animalRecordsButton.setOnClickListener {
            showAnimalRecords()
        }

        // Treatment History button
        binding.treatmentHistoryButton.setOnClickListener {
            showTreatmentHistory()
        }

    }

    private fun showTreatmentCases() {
        val casesList = treatmentRequests.joinToString("\n") {
            "• ${it.animalName}: ${it.symptoms} (${it.status})"
        }
        Toast.makeText(this, "Treatment Cases:\n$casesList", Toast.LENGTH_LONG).show()
    }

    private fun showAnimalRecords() {
        val recordsList = animals.joinToString("\n") {
            "• ${it.name} (${it.species}): ${it.healthStatus}"
        }
        Toast.makeText(this, "Animal Records:\n$recordsList", Toast.LENGTH_LONG).show()
    }

    private fun showTreatmentHistory() {
        val historyList = prescriptions.joinToString("\n") {
            "• ${it.animalName}: ${it.medications.joinToString { med -> med.name }} - ${it.status}"
        }
        Toast.makeText(this, "Treatment History:\n$historyList", Toast.LENGTH_LONG).show()
    }
}
