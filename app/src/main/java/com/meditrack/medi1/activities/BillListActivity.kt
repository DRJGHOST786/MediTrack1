package com.meditrack.medi1.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.meditrack.medi1.R
import com.meditrack.medi1.adapters.BillListAdapter
import com.meditrack.medi1.databinding.ActivityBillListBinding
import com.meditrack.medi1.models.Bill
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.repository.MediTrackRepository
import com.meditrack.medi1.utils.AuthManager
import kotlinx.coroutines.launch

class BillListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBillListBinding
    private lateinit var adapter: BillListAdapter
    private val repository = MediTrackRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBillListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSwipeRefresh()
        loadBills()
    }

    private fun setupRecyclerView() {
        adapter = BillListAdapter(emptyList()) { bill ->
            // Handle bill item click
            val intent = Intent(this, ViewBillActivity::class.java).apply {
                putExtra(ViewBillActivity.EXTRA_BILL_ID, bill.id)
            }
            startActivity(intent)
        }

        binding.rvBills.apply {
            layoutManager = LinearLayoutManager(this@BillListActivity)
            this.adapter = this@BillListActivity.adapter
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            loadBills()
        }
    }

    private fun loadBills() {
        showLoading(true)
        
        lifecycleScope.launch {
            try {
                val currentUser = AuthManager.getCurrentUser()
                if (currentUser == null) {
                    showError("User not logged in")
                    finish()
                    return@launch
                }

                val result = repository.getFarmerBills(currentUser.id)
                
                result.fold(
                    onSuccess = { bills ->
                        updateBillsList(bills)
                    },
                    onFailure = { exception ->
                        showError("Failed to load bills: ${exception.message}")
                    }
                )
            } catch (e: Exception) {
                showError("Error: ${e.message}")
            } finally {
                showLoading(false)
            }
        }
    }

    private fun updateBillsList(bills: List<Bill>) {
        if (bills.isEmpty()) {
            binding.tvNoBills.visibility = View.VISIBLE
            binding.rvBills.visibility = View.GONE
        } else {
            binding.tvNoBills.visibility = View.GONE
            binding.rvBills.visibility = View.VISIBLE
            adapter.updateBills(bills)
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.swipeRefreshLayout.isRefreshing = isLoading
        binding.progressBar.visibility = if (isLoading && !binding.swipeRefreshLayout.isRefreshing) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
