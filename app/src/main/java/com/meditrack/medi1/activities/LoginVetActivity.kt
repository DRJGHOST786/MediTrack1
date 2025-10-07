package com.meditrack.medi1.activities

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.meditrack.medi1.databinding.ActivityLoginVetBinding
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.utils.AuthManager
import kotlinx.coroutines.launch

class LoginVetActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginVetBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginVetBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.loginButton.setOnClickListener {
            if (validateInputs()) {
                performLogin()
            }
        }

        binding.registerButton.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        binding.forgotPasswordButton.setOnClickListener {
            Toast.makeText(this, "Forgot Password feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validateInputs(): Boolean {
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()

        return when {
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
            else -> true
        }
    }

    private fun performLogin() {
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()

        // Show loading state
        binding.loginButton.isEnabled = false
        binding.loginButton.text = "Logging in..."

        lifecycleScope.launch {
            try {
                val result = AuthManager.loginUser(email, password)

                result.fold(
                    onSuccess = { user ->
                        // Verify user is a veterinarian
                        if (user.role != UserRole.VETERINARIAN) {
                            Toast.makeText(this@LoginVetActivity,
                                "This login is for veterinarian only. Please use the correct role login.",
                                Toast.LENGTH_LONG).show()
                            binding.loginButton.isEnabled = true
                            binding.loginButton.text = "Login"
                            return@launch
                        }

                        Toast.makeText(this@LoginVetActivity,
                            "Welcome back, ${user.name}!",
                            Toast.LENGTH_SHORT).show()

                        // Navigate to vet dashboard
                        val intent = Intent(this@LoginVetActivity, VetDashboardActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        finish()
                    },
                    onFailure = { exception ->
                        Toast.makeText(this@LoginVetActivity,
                            "Login failed: ${exception.message}",
                            Toast.LENGTH_LONG).show()
                        binding.loginButton.isEnabled = true
                        binding.loginButton.text = "Login"
                    }
                )
            } catch (e: Exception) {
                Toast.makeText(this@LoginVetActivity,
                    "Login failed: ${e.message}",
                    Toast.LENGTH_LONG).show()
                binding.loginButton.isEnabled = true
                binding.loginButton.text = "Login"
            }
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Clean up AuthManager if needed
    }
}
