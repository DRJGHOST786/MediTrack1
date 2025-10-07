package com.meditrack.medi1.activities

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.meditrack.medi1.adapters.TreatmentAdapter
import com.meditrack.medi1.databinding.ActivityTreatmentHistoryBinding
import com.meditrack.medi1.models.Treatment
import com.meditrack.medi1.repository.MediTrackRepository
import android.widget.Toast
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TreatmentHistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTreatmentHistoryBinding
    private lateinit var treatmentAdapter: TreatmentAdapter
    private val repository = MediTrackRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTreatmentHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupSwipeRefresh()
        loadTreatmentHistory()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }
    }

    private fun setupRecyclerView() {
        treatmentAdapter = TreatmentAdapter { treatment ->
            // Handle treatment item click if needed
            // Example: ViewTreatmentDetailsActivity.start(this, treatment.id)
        }

        binding.rvTreatmentHistory.apply {
            layoutManager = LinearLayoutManager(this@TreatmentHistoryActivity)
            adapter = treatmentAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            loadTreatmentHistory()
        }
    }

    private fun loadTreatmentHistory() {
        showLoading(true)
        binding.tvEmptyState.visibility = View.GONE

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val result = repository.getTreatmentHistory()
                withContext(Dispatchers.Main) {
                    showLoading(false)
                    binding.swipeRefreshLayout.isRefreshing = false

                    result.fold(
                        onSuccess = { treatments ->
                            if (treatments.isEmpty()) {
                                showEmptyState()
                            } else {
                                treatmentAdapter.updateTreatments(treatments.sortedByDescending { it.updatedAt })
                            }
                        },
                        onFailure = { exception ->
                            showError("Failed to load treatment history: ${exception.message}")
                        }
                    )
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    showLoading(false)
                    binding.swipeRefreshLayout.isRefreshing = false
                    showError("An error occurred: ${e.message}")
                }
            }
        }
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
    }

    private fun showEmptyState() {
        binding.tvEmptyState.visibility = View.VISIBLE
        treatmentAdapter.updateTreatments(emptyList())
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    override fun onResume() {
        super.onResume()
        // Refresh data when returning to this activity
        loadTreatmentHistory()
    }
}
