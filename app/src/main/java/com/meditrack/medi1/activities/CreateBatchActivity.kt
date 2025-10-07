package com.meditrack.medi1.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.meditrack.medi1.R
import com.meditrack.medi1.databinding.ActivityCreateBatchBinding
import com.meditrack.medi1.models.Batch
import com.meditrack.medi1.models.BatchStatus
import com.meditrack.medi1.repository.MediTrackRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class CreateBatchActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCreateBatchBinding
    private val calendar = Calendar.getInstance()
    private val dateFormat = SimpleDateFormat("MMM d, yyyy", Locale.getDefault())
    private val repository = MediTrackRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreateBatchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinners()
        setupDatePickers()
        setupClickListeners()
    }

    private fun setupSpinners() {
        // Status spinner not in current layout
        // Can be added later if needed
    }

    private fun setupDatePickers() {
        val dateSetListener = DatePickerDialog.OnDateSetListener { _, year, month, day ->
            calendar.set(Calendar.YEAR, year)
            calendar.set(Calendar.MONTH, month)
            calendar.set(Calendar.DAY_OF_MONTH, day)
            updateDateInView()
        }

        binding.manufacturingDateEditText.setOnClickListener {
            DatePickerDialog(
                this,
                dateSetListener,
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        binding.expiryDateEditText.setOnClickListener {
            DatePickerDialog(
                this,
                dateSetListener,
                calendar.get(Calendar.YEAR) + 1, // Default to next year for expiry
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).apply {
                datePicker.minDate = System.currentTimeMillis() - 1000
                show()
            }
        }
    }

    private fun updateDateInView() {
        binding.manufacturingDateEditText.setText(dateFormat.format(calendar.time))
        // Set expiry date to 1 year from manufacturing date by default
        val expiryCalendar = calendar.clone() as Calendar
        expiryCalendar.add(Calendar.YEAR, 1)
        binding.expiryDateEditText.setText(dateFormat.format(expiryCalendar.time))
    }

    private fun setupClickListeners() {
        binding.submitButton.setOnClickListener {
            if (validateInputs()) {
                createBatch()
            }
        }
    }

    private fun validateInputs(): Boolean {
        return when {
            binding.batchNameEditText.text.isNullOrEmpty() -> {
                binding.batchNameLayout.error = "Batch name is required"
                false
            }
            binding.manufacturingDateEditText.text.isNullOrEmpty() -> {
                binding.manufacturingDateLayout.error = "Manufacturing date is required"
                false
            }
            binding.expiryDateEditText.text.isNullOrEmpty() -> {
                binding.expiryDateLayout.error = "Expiry date is required"
                false
            }
            else -> true
        }
    }

    private fun createBatch() {
        showLoading(true)
        
        val batch = Batch(
            id = generateBatchId(),
            name = binding.batchNameEditText.text.toString().trim(),
            description = "",
            status = "active",
            manufacturingDate = binding.manufacturingDateEditText.text.toString().trim(),
            expiryDate = binding.expiryDateEditText.text.toString().trim(),
            notes = "",
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis(),
            createdBy = "Current User ID",
            animalIds = emptyList(),
            productId = listOf(binding.productIdEditText.text.toString().trim()),
            quantity = binding.quantityEditText.text.toString().toIntOrNull() ?: 0
        )

        lifecycleScope.launch {
            try {
                val result = repository.createBatch(batch)
                result.fold(
                    onSuccess = {
                        showSuccess("Batch '${batch.name}' created successfully") {
                            setResult(RESULT_OK)
                            finish()
                        }
                    },
                    onFailure = { exception ->
                        showError("Failed to create batch: ${exception.message}")
                    }
                )
            } catch (e: Exception) {
                showError("An error occurred: ${e.message}")
            } finally {
                showLoading(false)
            }
        }
    }

    private fun generateBatchId(): String {
        return "BATCH_${System.currentTimeMillis().toString().takeLast(6)}"
    }

    private fun showLoading(show: Boolean) {
        binding.submitButton.isEnabled = !show
    }

    private fun showError(message: String) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Error")
            .setMessage(message)
            .setPositiveButton(android.R.string.ok, null)
            .show()
    }

    private fun showSuccess(message: String, onDismiss: () -> Unit) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Success")
            .setMessage(message)
            .setPositiveButton(android.R.string.ok) { _, _ -> onDismiss() }
            .setOnDismissListener { onDismiss() }
            .show()
    }
}
