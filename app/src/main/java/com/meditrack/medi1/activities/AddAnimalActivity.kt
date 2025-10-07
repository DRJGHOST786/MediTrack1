package com.meditrack.medi1.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.databinding.ActivityAddAnimalBinding
import com.meditrack.medi1.models.Animal

class AddAnimalActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddAnimalBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddAnimalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.submitButton.setOnClickListener {
            if (validateInputs()) {
                saveAnimal()
            }
        }

        binding.cancelButton.setOnClickListener {
            finish()
        }
    }

    private fun validateInputs(): Boolean {
        val name = binding.animalNameEditText.text.toString().trim()
        val species = binding.speciesEditText.text.toString().trim()
        val age = binding.ageEditText.text.toString().trim()
        val weight = binding.weightEditText.text.toString().trim()
        val dateOfBirth = binding.dateOfBirthEditText.text.toString().trim()
        val location = binding.locationEditText.text.toString().trim()
        val owner = binding.ownerEditText.text.toString().trim()

        return when {
            name.isEmpty() -> {
                showError("Please enter animal name")
                false
            }
            species.isEmpty() -> {
                showError("Please enter species")
                false
            }
            age.isEmpty() -> {
                showError("Please enter age")
                false
            }
            age.toIntOrNull() == null || age.toInt() < 0 -> {
                showError("Please enter a valid age")
                false
            }
            weight.isEmpty() -> {
                showError("Please enter weight")
                false
            }
            weight.toDoubleOrNull() == null || weight.toDouble() <= 0 -> {
                showError("Please enter a valid weight")
                false
            }
            dateOfBirth.isEmpty() -> {
                showError("Please enter date of birth")
                false
            }
            location.isEmpty() -> {
                showError("Please enter location")
                false
            }
            owner.isEmpty() -> {
                showError("Please enter owner name")
                false
            }
            else -> true
        }
    }

    private fun saveAnimal() {
        val animal = Animal(
            id = generateAnimalId(),
            name = binding.animalNameEditText.text.toString().trim(),
            species = binding.speciesEditText.text.toString().trim(),
            age = binding.ageEditText.text.toString().toInt(),
            weight = binding.weightEditText.text.toString().toDouble(),
            healthStatus = "Healthy", // Default health status
            dateOfBirth = binding.dateOfBirthEditText.text.toString().trim(),
            location = binding.locationEditText.text.toString().trim(),
            owner = binding.ownerEditText.text.toString().trim()
        )

        // In a real app, save to database
        Toast.makeText(
            this,
            "Animal '${animal.name}' added successfully!",
            Toast.LENGTH_LONG
        ).show()

        finish()
    }

    private fun generateAnimalId(): String {
        return "ANIMAL_${System.currentTimeMillis()}"
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
