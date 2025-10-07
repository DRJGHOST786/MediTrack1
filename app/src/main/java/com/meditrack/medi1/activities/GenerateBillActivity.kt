package com.meditrack.medi1.activities

import android.app.AlertDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.meditrack.medi1.databinding.ActivityGenerateBillBinding
import com.meditrack.medi1.models.Bill
import com.meditrack.medi1.models.BillItem

class GenerateBillActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGenerateBillBinding
    private lateinit var bills: MutableList<Bill>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGenerateBillBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize bills list
        bills = mutableListOf()

        // Setup customer type spinner
        val customerTypes = arrayOf("Farmer", "Veterinarian", "Pharmacist", "Farm Manager", "Dairy Management", "Business")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, customerTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.customerTypeSpinner.adapter = adapter

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.submitButton.setOnClickListener {
            if (validateInputs()) {
                generateBill()
            }
        }

        binding.cancelButton.setOnClickListener {
            finish()
        }

        binding.addItemButton.setOnClickListener {
            addBillItem()
        }

        binding.calculateButton.setOnClickListener {
            calculateTotal()
        }
    }

    private fun validateInputs(): Boolean {
        val customerName = binding.customerNameEditText.text.toString().trim()

        return when {
            customerName.isEmpty() -> {
                showError("Please enter customer name")
                false
            }
            else -> true
        }
    }

    private fun generateBill() {
        val items = mutableListOf<BillItem>()

        // Add bill items (simplified for this example)
        val itemDescription = binding.itemDescriptionEditText.text.toString().trim()
        val itemQuantity = binding.itemQuantityEditText.text.toString().toIntOrNull() ?: 1
        val itemPrice = binding.itemPriceEditText.text.toString().toDoubleOrNull() ?: 0.0

        if (itemDescription.isNotEmpty()) {
            items.add(BillItem(itemDescription, itemQuantity, itemPrice, itemQuantity * itemPrice))
        }

        val subtotal = items.sumOf { it.totalPrice }
        val tax = subtotal * 0.1 // 10% tax
        val total = subtotal + tax

        val bill = Bill(
            id = generateBillId(),
            customerName = binding.customerNameEditText.text.toString().trim(),
            customerType = binding.customerTypeSpinner.selectedItem.toString(),
            items = items,
            subtotal = subtotal,
            tax = tax,
            total = total,
            billDate = getCurrentDate(),
            dueDate = getDueDate(),
            status = "Unpaid",
            paymentMethod = null
        )

        bills.add(bill)

        // Show bill summary
        showBillSummary(bill)
    }

    private fun addBillItem() {
        Toast.makeText(this, "Additional item field would be added here in a full implementation", Toast.LENGTH_SHORT).show()
    }

    private fun calculateTotal() {
        val subtotalText = binding.subtotalEditText.text.toString().toDoubleOrNull() ?: 0.0
        val tax = subtotalText * 0.1
        val total = subtotalText + tax

        binding.taxEditText.setText(String.format("%.2f", tax))
        binding.totalEditText.setText(String.format("%.2f", total))
    }

    private fun showBillSummary(bill: Bill) {
        val summary = buildString {
            append("Bill Generated Successfully!\n\n")
            append("Bill ID: ${bill.id}\n")
            append("Customer: ${bill.customerName}\n")
            append("Date: ${bill.billDate}\n")
            append("Due Date: ${bill.dueDate}\n\n")
            append("Items:\n")
            bill.items.forEach { item ->
                append("• ${item.description}: $${String.format("%.2f", item.totalPrice)}\n")
            }
            append("\nSubtotal: $${String.format("%.2f", bill.subtotal)}\n")
            append("Tax: $${String.format("%.2f", bill.tax)}\n")
            append("Total: $${String.format("%.2f", bill.total)}\n")
        }

        AlertDialog.Builder(this)
            .setTitle("Bill Summary")
            .setMessage(summary)
            .setPositiveButton("OK") { _, _ ->
                clearForm()
            }
            .show()
    }

    private fun generateBillId(): String {
        return "BILL_${System.currentTimeMillis()}"
    }

    private fun getCurrentDate(): String {
        val calendar = java.util.Calendar.getInstance()
        val year = calendar.get(java.util.Calendar.YEAR)
        val month = calendar.get(java.util.Calendar.MONTH) + 1
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        return "$year-$month-$day"
    }

    private fun getDueDate(): String {
        val calendar = java.util.Calendar.getInstance()
        calendar.add(java.util.Calendar.DAY_OF_MONTH, 30) // 30 days payment term
        val year = calendar.get(java.util.Calendar.YEAR)
        val month = calendar.get(java.util.Calendar.MONTH) + 1
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        return "$year-$month-$day"
    }

    private fun clearForm() {
        binding.customerNameEditText.text?.clear()
        binding.itemDescriptionEditText.text?.clear()
        binding.itemQuantityEditText.text?.clear()
        binding.itemPriceEditText.text?.clear()
        binding.subtotalEditText.text?.clear()
        binding.taxEditText.text?.clear()
        binding.totalEditText.text?.clear()
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
