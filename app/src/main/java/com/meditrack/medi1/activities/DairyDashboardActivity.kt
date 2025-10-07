package com.meditrack.medi1.activities

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.meditrack.medi1.databinding.ActivityDairyDashboardBinding
import com.meditrack.medi1.models.Animal
import com.meditrack.medi1.models.Batch
import com.meditrack.medi1.models.Bill
import com.meditrack.medi1.models.Product
import kotlinx.coroutines.launch

class DairyDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDairyDashboardBinding
    private lateinit var dairyCows: MutableList<Animal>
    private lateinit var milkBatches: MutableList<Batch>
    private lateinit var dairyProducts: MutableList<Product>
    private lateinit var bills: MutableList<Bill>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDairyDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get the selected role from intent
        val selectedRole = intent.getStringExtra("USER_ROLE") ?: "Dairy Management"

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
         * Creates an intent for starting DairyDashboardActivity
         */
        fun newIntent(context: Context): Intent {
            return Intent(context, DairyDashboardActivity::class.java).apply {
                // Add any default extras here if needed
            }
        }
    }

    private fun initializeDummyData() {
        // Initialize empty lists - data will be loaded from backend
        dairyCows = mutableListOf()
        milkBatches = mutableListOf()
        dairyProducts = mutableListOf()
        bills = mutableListOf()
        
        // Load data from backend
        loadDataFromBackend()
    }
    
    private fun loadDataFromBackend() {
        val repository = com.meditrack.medi1.repository.MediTrackRepository()
        
        lifecycleScope.launch {
            // Load animals (dairy cows)
            try {
                val animalsResult = repository.getAnimals()
                animalsResult.fold(
                    onSuccess = { animalsList ->
                        dairyCows.clear()
                        dairyCows.addAll(animalsList.filter { it.species == "Cow" })
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error */ }
                )
            } catch (e: Exception) { /* Handle error */ }
            
            // Load batches (milk batches)
            try {
                val batchesResult = repository.getBatches()
                batchesResult.fold(
                    onSuccess = { batchesList ->
                        milkBatches.clear()
                        milkBatches.addAll(batchesList)
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error */ }
                )
            } catch (e: Exception) { /* Handle error */ }
            
            // Load products (dairy products)
            try {
                val productsResult = repository.getProducts()
                productsResult.fold(
                    onSuccess = { productsList ->
                        dairyProducts.clear()
                        dairyProducts.addAll(productsList.filter { it.category == "Dairy" })
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error */ }
                )
            } catch (e: Exception) { /* Handle error */ }
            
            // Load bills
            try {
                val billsResult = repository.getBills()
                billsResult.fold(
                    onSuccess = { billsList ->
                        bills.clear()
                        bills.addAll(billsList)
                        updateDashboardContent()
                    },
                    onFailure = { /* Handle error */ }
                )
            } catch (e: Exception) { /* Handle error */ }
        }
    }

    private fun updateDashboardContent() {
        val content = buildString {
            append("🥛 Dairy Management Dashboard\n\n")
            append("🐄 Dairy Herd:\n")
            append("• Total Cows: ${dairyCows.size}\n")
            append("• Healthy: ${dairyCows.count { it.healthStatus == "Healthy" }}\n")
            append("• Pregnant: ${dairyCows.count { it.healthStatus == "Pregnant" }}\n")
            append("• Need Attention: ${dairyCows.count { it.healthStatus != "Healthy" && it.healthStatus != "Pregnant" }}\n\n")
            append("🥛 Production:\n")
            append("• Daily Milk Production: ${milkBatches.sumOf { it.quantity }}L\n")
            append("• Available Products: ${dairyProducts.sumOf { it.stockQuantity }} units\n")
            append("• Pending Orders: ${bills.count { it.status == "Unpaid" }}\n\n")
            append("📈 Today's Highlights:\n")
            append("• Milk quality: Grade A\n")
            append("• Production efficiency: 95%\n")
        }
        binding.dashboardContentTextView.text = content
    }

    private fun setupClickListeners() {
        // Milk Production button
        binding.milkProductionButton.setOnClickListener {
            showMilkProduction()
        }

        // Herd Management button
        binding.herdManagementButton.setOnClickListener {
            showHerdDetails()
        }

        // Product Inventory button
        binding.productInventoryButton.setOnClickListener {
            showDairyProducts()
        }

        // Quality Control button
        binding.qualityControlButton.setOnClickListener {
            Toast.makeText(this, "Quality Control feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showMilkProduction() {
        val productionList = milkBatches.joinToString("\n") {
            "• ${it.name}: ${it.quantity}L (${it.status})"
        }
        Toast.makeText(this, "Milk Production:\n$productionList", Toast.LENGTH_LONG).show()
    }

    private fun showHerdDetails() {
        val herdList = dairyCows.joinToString("\n") {
            "• ${it.name} : ${it.healthStatus}"
        }
        Toast.makeText(this, "Dairy Herd:\n$herdList", Toast.LENGTH_LONG).show()
    }

    private fun showDairyProducts() {
        val productsList = dairyProducts.joinToString("\n") {
            "• ${it.name}: ${it.stockQuantity} units ($${it.unitPrice})"
        }
        Toast.makeText(this, "Dairy Products:\n$productsList", Toast.LENGTH_LONG).show()
    }
}
