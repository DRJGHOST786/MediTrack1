package com.meditrack.medi1.activities

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.databinding.ActivityPrescriptionBinding
import com.meditrack.medi1.models.Medication
import com.meditrack.medi1.models.Prescription

class PrescriptionActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPrescriptionBinding
    private lateinit var prescriptions: MutableList<Prescription>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPrescriptionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize prescriptions list
        prescriptions = mutableListOf()

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.submitButton.setOnClickListener {
            if (validateInputs()) {
                createPrescription()
            }
        }

        binding.cancelButton.setOnClickListener {
            finish()
        }

        binding.addMedicationButton.setOnClickListener {
            addMedicationField()
        }
    }

    private fun validateInputs(): Boolean {
        val animalName = binding.animalNameEditText.text.toString().trim()
        val veterinarian = binding.veterinarianEditText.text.toString().trim()

        return when {
            animalName.isEmpty() -> {
                showError("Please enter animal name")
                false
            }
            veterinarian.isEmpty() -> {
                showError("Please enter veterinarian name")
                false
            }
            else -> true
        }
    }

    private fun createPrescription() {
        val medications = mutableListOf<Medication>()

        // Collect medications from the form (simplified for this example)
        val medicationName = binding.medicationNameEditText.text.toString().trim()
        val dosage = binding.dosageEditText.text.toString().trim()

        if (medicationName.isNotEmpty() && dosage.isNotEmpty()) {
            medications.add(Medication(medicationName, dosage, "As prescribed"))
        }

        val prescription = Prescription(
            id = generatePrescriptionId(),
            animalId = generateAnimalId(),
            animalName = binding.animalNameEditText.text.toString().trim(),
            veterinarian = binding.veterinarianEditText.text.toString().trim(),
            medications = medications,
            dosage = binding.dosageEditText.text.toString().trim(),
            duration = binding.durationEditText.text.toString().trim().ifEmpty { "7 days" },
            instructions = binding.instructionsEditText.text.toString().trim().ifEmpty { "Follow dosage instructions carefully" },
            issuedDate = getCurrentDate(),
            status = "Active"
        )

        prescriptions.add(prescription)

        // Show success message
        AlertDialog.Builder(this)
            .setTitle("Prescription Created")
            .setMessage("Prescription for '${prescription.animalName}' has been created successfully!\n\nPrescription ID: ${prescription.id}")
            .setPositiveButton("OK") { _, _ ->
                clearForm()
            }
            .show()
    }

    private fun addMedicationField() {
        Toast.makeText(this, "Additional medication field would be added here in a full implementation", Toast.LENGTH_SHORT).show()
    }

    private fun generatePrescriptionId(): String {
        return "PRESC_${System.currentTimeMillis()}"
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
        binding.veterinarianEditText.text?.clear()
        binding.medicationNameEditText.text?.clear()
        binding.dosageEditText.text?.clear()
        binding.durationEditText.text?.clear()
        binding.instructionsEditText.text?.clear()
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
