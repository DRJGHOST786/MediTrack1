package com.meditrack.medi1.activities

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.meditrack.medi1.R
import com.meditrack.medi1.adapters.BillItemAdapter
import com.meditrack.medi1.databinding.ActivityViewBillBinding
import com.meditrack.medi1.models.Bill
import com.meditrack.medi1.models.BillItem
import com.meditrack.medi1.repository.MediTrackRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class ViewBillActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewBillBinding
    private val billItemAdapter = BillItemAdapter(emptyList())
    private val repository = MediTrackRepository()
    private var billId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewBillBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get bill ID from intent
        billId = intent.getStringExtra(EXTRA_BILL_ID)
        if (billId == null) {
            showError("Bill ID not provided")
            finish()
            return
        }

        setupRecyclerView()
        loadBill()
    }

    private fun setupRecyclerView() {
        binding.rvBillItems.apply {
            layoutManager = LinearLayoutManager(this@ViewBillActivity)
            adapter = billItemAdapter
            setHasFixedSize(true)
        }
    }

    private fun loadBill() {
        showLoading(true)
        
        lifecycleScope.launch {
            try {
                val result = repository.getBillById(billId!!)
                
                result.fold(
                    onSuccess = { bill ->
                        updateUI(bill)
                    },
                    onFailure = { exception ->
                        showError("Failed to load bill: ${exception.message}")
                    }
                )
            } catch (e: Exception) {
                showError("Error: ${e.message}")
            } finally {
                showLoading(false)
            }
        }
    }

    private fun updateUI(bill: Bill) {
        binding.apply {
            tvBillId.text = bill.id
            tvBillDate.text = formatDate(bill.billDate)
            tvBillStatus.text = bill.status
            tvTotalAmount.text = String.format("₹%.2f", bill.total)
            
            // Update bill items
            billItemAdapter.items = bill.items
            billItemAdapter.notifyDataSetChanged()
            
            // Show/hide empty state
            if (bill.items.isEmpty()) {
                rvBillItems.visibility = View.GONE
                tvNoBills.visibility = View.VISIBLE
            } else {
                rvBillItems.visibility = View.VISIBLE
                tvNoBills.visibility = View.GONE
            }
        }
    }

    private fun formatDate(dateString: String): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
            val outputFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
            val date = inputFormat.parse(dateString)
            outputFormat.format(date!!)
        } catch (e: Exception) {
            dateString
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    companion object {
        const val EXTRA_BILL_ID = "extra_bill_id"
        const val EXTRA_IS_MANAGER_VIEW = "extra_is_manager_view"
    }
}
