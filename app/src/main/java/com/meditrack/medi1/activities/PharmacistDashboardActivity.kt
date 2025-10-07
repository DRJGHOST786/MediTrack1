package com.meditrack.medi1.activities

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.meditrack.medi1.databinding.ActivityPharmacistDashboardBinding
import com.meditrack.medi1.models.Batch
import com.meditrack.medi1.models.Prescription
import com.meditrack.medi1.models.Product
import kotlinx.coroutines.launch

class PharmacistDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPharmacistDashboardBinding
    private lateinit var products: MutableList<Product>
    private lateinit var batches: MutableList<Batch>
    private lateinit var prescriptions: MutableList<Prescription>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPharmacistDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get the selected role from intent
        val selectedRole = intent.getStringExtra("USER_ROLE") ?: "Pharmacist"

        // Update welcome message
        binding.welcomeTextView.text = "Welcome, $selectedRole!"

        // Initialize dummy data
        initializeDummyData()

        // Update dashboard content
        updateDashboardContent()

        // Set up button click listeners
        setupClickListeners()
    }

    companion object {
        /**
         * Creates an intent for starting PharmacistDashboardActivity
         */
        fun newIntent(context: Context): Intent {
            return Intent(context, PharmacistDashboardActivity::class.java).apply {
                // Add any default extras here if needed
            }
        }
    }

    private fun initializeDummyData() {
        // Initialize empty lists - data will be loaded from backend
        products = mutableListOf()
        batches = mutableListOf()
        prescriptions = mutableListOf()
        
        // Load data from backend
        loadDataFromBackend()
    }
    
    private fun loadDataFromBackend() {
        val repository = com.meditrack.medi1.repository.MediTrackRepository()
        
        lifecycleScope.launch {
            // Load products
            try {
                val productsResult = repository.getProducts()
                productsResult.fold(
                    onSuccess = { productsList ->
                        products.clear()
                        products.addAll(productsList)
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error */ }
                )
            } catch (e: Exception) { /* Handle error */ }
            
            // Load batches
            try {
                val batchesResult = repository.getBatches()
                batchesResult.fold(
                    onSuccess = { batchesList ->
                        batches.clear()
                        batches.addAll(batchesList)
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error */ }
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
                    onFailure = { /* Handle error */ }
                )
            } catch (e: Exception) { /* Handle error */ }
        }
    }

    private fun updateDashboardContent() {
        val content = buildString {
            append("💊 Pharmacist Dashboard\n\n")
            append("📊 Inventory Status:\n")
            append("• Total Products: ${products.size}\n")
            append("• In Stock: ${products.sumOf { it.stockQuantity }}\n")
            append("• Low Stock Items: ${products.count { it.stockQuantity < 100 }}\n")
            append("• Active Batches: ${batches.size}\n")
            append("• Pending Prescriptions: ${prescriptions.count { it.status == "Active" }}\n\n")
            append("⚠️ Alerts:\n")
            val lowStock = products.filter { it.stockQuantity < 100 }
            if (lowStock.isNotEmpty()) {
                lowStock.forEach { product ->
                    append("• ${product.name}: Only ${product.stockQuantity} left\n")
                }
            } else {
                append("• All items well stocked\n")
            }
        }
        binding.dashboardContentTextView.text = content
    }

    private fun setupClickListeners() {
        // Manage Inventory button
        binding.manageInventoryButton.setOnClickListener {
            showInventory()
        }

        // Process Prescriptions button
        binding.processPrescriptionsButton.setOnClickListener {
            showPrescriptions()
        }

        // Stock Alerts button
        binding.stockAlertsButton.setOnClickListener {
            showStockAlerts()
        }

        // Order Management button
        binding.orderManagementButton.setOnClickListener {
            Toast.makeText(this, "Order Management feature coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Generate Bill button
        binding.generateBillButton.setOnClickListener {
            startActivity(Intent(this, GenerateBillActivity::class.java))
        }
    }

    private fun showInventory() {
        val inventoryList = products.joinToString("\n") {
            "• ${it.name}: ${it.stockQuantity} units ($${it.unitPrice})"
        }
        Toast.makeText(this, "Inventory:\n$inventoryList", Toast.LENGTH_LONG).show()
    }

    private fun showPrescriptions() {
        val prescriptionsList = prescriptions.joinToString("\n") {
            "• ${it.animalName}: ${it.medications.joinToString { med -> med.name }} - ${it.status}"
        }
        Toast.makeText(this, "Prescriptions:\n$prescriptionsList", Toast.LENGTH_LONG).show()
    }

    private fun showStockAlerts() {
        val alertsList = products.filter { it.stockQuantity < 100 }.joinToString("\n") {
            "• ${it.name}: Only ${it.stockQuantity} units remaining"
        }
        Toast.makeText(this, "Stock Alerts:\n$alertsList", Toast.LENGTH_LONG).show()
    }
}
