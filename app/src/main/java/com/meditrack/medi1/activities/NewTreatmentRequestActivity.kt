package com.meditrack.medi1.activities

import android.app.AlertDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.databinding.ActivityNewTreatmentRequestBinding
import com.meditrack.medi1.models.TreatmentRequest

class NewTreatmentRequestActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewTreatmentRequestBinding
    private lateinit var treatmentRequests: MutableList<TreatmentRequest>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewTreatmentRequestBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize treatment requests list
        treatmentRequests = mutableListOf()

        // Setup priority spinner
        val priorities = arrayOf("Low", "Medium", "High")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, priorities)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.prioritySpinner.adapter = adapter

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.submitButton.setOnClickListener {
            if (validateInputs()) {
                submitTreatmentRequest()
            }
        }

        binding.cancelButton.setOnClickListener {
            finish()
        }
    }

    private fun validateInputs(): Boolean {
        val animalName = binding.animalNameEditText.text.toString().trim()
        val symptoms = binding.symptomsEditText.text.toString().trim()

        return when {
            animalName.isEmpty() -> {
                showError("Please enter animal name")
                false
            }
            symptoms.isEmpty() -> {
                showError("Please describe the symptoms")
                false
            }
            else -> true
        }
    }

    private fun submitTreatmentRequest() {
        val treatmentRequest = TreatmentRequest(
            id = generateRequestId(),
            animalId = generateAnimalId(),
            animalName = binding.animalNameEditText.text.toString().trim(),
            symptoms = binding.symptomsEditText.text.toString().trim(),
            priority = binding.prioritySpinner.selectedItem.toString(),
            requestedDate = getCurrentDate(),
            requestedBy = "Current User", // In a real app, this would come from user session
            status = "Pending",
            assignedVet = null,
            treatmentNotes = null
        )

        treatmentRequests.add(treatmentRequest)

        // Show success message
        AlertDialog.Builder(this)
            .setTitle("Treatment Request Submitted")
            .setMessage("Your treatment request for '${treatmentRequest.animalName}' has been submitted successfully!\n\nRequest ID: ${treatmentRequest.id}")
            .setPositiveButton("OK") { _, _ ->
                clearForm()
            }
            .show()
    }

    private fun generateRequestId(): String {
        return "REQ_${System.currentTimeMillis()}"
    }

    private fun generateAnimalId(): String {
        return "ANIMAL_${System.currentTimeMillis()}"
    }

    private fun getCurrentDate(): String {
        val calendar = java.util.Calendar.getInstance()
        val year = calendar.get(java.util.Calendar.YEAR)
        val month = calendar.get(java.util.Calendar.MONTH) + 1
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        return "$year-$month-$day"
    }

    private fun clearForm() {
        binding.animalNameEditText.text?.clear()
        binding.symptomsEditText.text?.clear()
        binding.prioritySpinner.setSelection(1) // Medium priority
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
