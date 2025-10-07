package com.meditrack.medi1.activities

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.meditrack.medi1.R
import com.meditrack.medi1.adapters.BillListAdapter
import com.meditrack.medi1.databinding.ActivityBillListBinding
import com.meditrack.medi1.models.Bill
import com.meditrack.medi1.models.BillStatus
import com.meditrack.medi1.repository.MediTrackRepository
import kotlinx.coroutines.launch

class ManagerBillListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBillListBinding
    private lateinit var adapter: BillListAdapter
    private val repository = MediTrackRepository()
    private var allBills = listOf<Bill>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBillListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSwipeRefresh()
        loadBills()
    }

    private fun setupRecyclerView() {
        adapter = BillListAdapter(emptyList(), { bill ->
            // Handle bill item click
            val intent = Intent(this, ViewBillActivity::class.java).apply {
                putExtra(ViewBillActivity.EXTRA_BILL_ID, bill.id)
                putExtra(ViewBillActivity.EXTRA_IS_MANAGER_VIEW, true)
            }
            startActivity(intent)
        }, true) // true indicates manager view

        binding.rvBills.apply {
            layoutManager = LinearLayoutManager(this@ManagerBillListActivity)
            this.adapter = this@ManagerBillListActivity.adapter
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
                val result = repository.getBills()
                
                result.fold(
                    onSuccess = { bills ->
                        allBills = bills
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

    private fun filterBills(query: String) {
        val filteredList = if (query.isBlank()) {
            allBills
        } else {
            allBills.filter { bill ->
                bill.customerName.contains(query, ignoreCase = true) ||
                bill.id.contains(query, ignoreCase = true) ||
                bill.status.contains(query, ignoreCase = true)
            }
        }
        updateBillsList(filteredList)
    }

    private fun filterByStatus(status: String) {
        val filteredList = if (status == "ALL") {
            allBills
        } else {
            allBills.filter { it.status.equals(status, ignoreCase = true) }
        }
        updateBillsList(filteredList)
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

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_bill_list, menu)
        
        // Setup search functionality
        val searchItem = menu.findItem(R.id.action_search)
        val searchView = searchItem.actionView as SearchView
        
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterBills(newText ?: "")
                return true
            }
        })
        
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_filter_all -> {
                filterByStatus("ALL")
                true
            }
            R.id.action_filter_pending -> {
                filterByStatus("PENDING")
                true
            }
            R.id.action_filter_paid -> {
                filterByStatus("PAID")
                true
            }
            R.id.action_filter_overdue -> {
                filterByStatus("OVERDUE")
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
