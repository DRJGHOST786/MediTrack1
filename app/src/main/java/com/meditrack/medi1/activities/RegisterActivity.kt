package com.meditrack.medi1.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.meditrack.medi1.MainActivity
import com.meditrack.medi1.databinding.ActivityRegisterBinding
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.utils.AuthManager
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup role selection spinner
        setupRoleSpinner()

        setupClickListeners()
    }

    private fun setupRoleSpinner() {
        val roles = arrayOf("Select Role", "Farmer", "Veterinarian", "Pharmacist", "Farm Manager", "Dairy Management")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, roles)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.roleSpinner.adapter = adapter
        binding.roleSpinner.setSelection(0) // Set default to "Select Role"
    }

    private fun setupClickListeners() {
        binding.registerButton.setOnClickListener {
            if (validateInputs()) {
                performRegistration()
            }
        }

        binding.loginButton.setOnClickListener {
            finish() // Go back to login
        }
    }

    private fun validateInputs(): Boolean {
        val name = binding.nameEditText.text.toString().trim()
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()
        val confirmPassword = binding.confirmPasswordEditText.text.toString().trim()
        val phone = binding.phoneEditText.text.toString().trim()
        val selectedRole = binding.roleSpinner.selectedItem.toString()

        return when {
            name.isEmpty() -> {
                showError("Please enter full name")
                false
            }
            email.isEmpty() -> {
                showError("Please enter email")
                false
            }
            !isValidEmail(email) -> {
                showError("Please enter a valid email address")
                false
            }
            password.isEmpty() -> {
                showError("Please enter password")
                false
            }
            password.length < 6 -> {
                showError("Password must be at least 6 characters")
                false
            }
            confirmPassword != password -> {
                showError("Passwords do not match")
                false
            }
            phone.isEmpty() -> {
                showError("Please enter phone number")
                false
            }
            phone.length < 10 -> {
                showError("Please enter a valid phone number")
                false
            }
            selectedRole == "Select Role" -> {
                showError("Please select a role")
                false
            }
            else -> true
        }
    }

    private fun performRegistration() {
        val name = binding.nameEditText.text.toString().trim()
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()
        val phone = binding.phoneEditText.text.toString().trim()
        val selectedRole = binding.roleSpinner.selectedItem.toString()

        // Show loading state
        binding.registerButton.isEnabled = false
        binding.registerButton.text = "Registering..."

        lifecycleScope.launch {
            try {
                val userRole = when (selectedRole) {
                    "Farmer" -> UserRole.FARMER
                    "Veterinarian" -> UserRole.VETERINARIAN
                    "Pharmacist" -> UserRole.PHARMACIST
                    "Farm Manager" -> UserRole.FARM_MANAGER
                    "Dairy Management" -> UserRole.DAIRY_MANAGEMENT
                    else -> UserRole.FARMER
                }

                val result = AuthManager.registerUser(name, email, phone, password, userRole)

                result.fold(
                    onSuccess = { user ->
                        Toast.makeText(this@RegisterActivity,
                            "Registration successful! Welcome ${user.name}",
                            Toast.LENGTH_LONG).show()

                        // Navigate to role selection or main screen
                        val intent = Intent(this@RegisterActivity, RoleSelectionActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        finish()
                    },
                    onFailure = { exception ->
                        Toast.makeText(this@RegisterActivity,
                            "Registration failed: ${exception.message}",
                            Toast.LENGTH_LONG).show()
                        binding.registerButton.isEnabled = true
                        binding.registerButton.text = "Register"
                    }
                )
            } catch (e: Exception) {
                Toast.makeText(this@RegisterActivity,
                    "Registration failed: ${e.message}",
                    Toast.LENGTH_LONG).show()
                binding.registerButton.isEnabled = true
                binding.registerButton.text = "Register"
            }
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Clean up AuthManager if needed
    }
}
