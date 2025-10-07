package com.meditrack.medi1.activities

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.meditrack.medi1.R
import com.meditrack.medi1.activities.base.BaseDashboardActivity
import com.meditrack.medi1.databinding.ActivityBatchListBinding
import com.meditrack.medi1.models.Batch
import com.meditrack.medi1.models.UserRole
import com.meditrack.medi1.repository.MediTrackRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class BatchListActivity : BaseDashboardActivity() {
    private lateinit var binding: ActivityBatchListBinding
    private lateinit var batchAdapter: BatchAdapter
    private val batches = mutableListOf<Batch>()
    
    override val requiredRole: UserRole = UserRole.FARM_MANAGER
    override val dashboardActivityClass: Class<out AppCompatActivity> = ManagerDashboardActivity::class.java as Class<out AppCompatActivity>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBatchListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupClickListeners()
        loadBatches()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Manage Batches"
            setDisplayHomeAsUpEnabled(true)
        }
        binding.toolbar.setNavigationOnClickListener { onBackPressed() }
    }

    private fun setupRecyclerView() {
        batchAdapter = BatchAdapter(batches) { batch ->
            // Handle batch click - TODO: Implement BatchDetailActivity
            showError("Batch details: ${batch.name}")
        }
        
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@BatchListActivity)
            adapter = batchAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupClickListeners() {
        binding.fabAddBatch.setOnClickListener {
            startActivity(Intent(this, CreateBatchActivity::class.java))
        }
    }

    private fun loadBatches() {
        showLoading(true)
        val repository = MediTrackRepository()
        
        lifecycleScope.launch {
            try {
                val result = repository.getBatches()
                result.fold(
                    onSuccess = { batchList ->
                        batches.clear()
                        batches.addAll(batchList)
                        batchAdapter.notifyDataSetChanged()
                        
                        if (batchList.isEmpty()) {
                            binding.emptyState.root.visibility = View.VISIBLE
                            binding.recyclerView.visibility = View.GONE
                        } else {
                            binding.emptyState.root.visibility = View.GONE
                            binding.recyclerView.visibility = View.VISIBLE
                        }
                    },
                    onFailure = { exception ->
                        showError("Failed to load batches: ${exception.message}")
                        binding.emptyState.root.visibility = View.VISIBLE
                        binding.recyclerView.visibility = View.GONE
                    }
                )
            } catch (e: Exception) {
                showError("An error occurred: ${e.message}")
                binding.emptyState.root.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
            } finally {
                showLoading(false)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        loadBatches() // Refresh data when returning to this activity
    }

    private inner class BatchAdapter(
        private val items: List<Batch>,
        private val onItemClick: (Batch) -> Unit
    ) : RecyclerView.Adapter<BatchAdapter.BatchViewHolder>() {

        private val dateFormat = SimpleDateFormat("MMM d, yyyy", Locale.getDefault())

        inner class BatchViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val name: TextView = view.findViewById(R.id.tvBatchName)
            val animalCount: TextView = view.findViewById(R.id.tvAnimalCount)
            val status: TextView = view.findViewById(R.id.tvStatus)
            val createdDate: TextView = view.findViewById(R.id.tvCreatedDate)
            val root: View = view
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BatchViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_batch, parent, false)
            return BatchViewHolder(view)
        }

        override fun onBindViewHolder(holder: BatchViewHolder, position: Int) {
            val batch = items[position]
            
            holder.name.text = batch.name
            holder.animalCount.text = "${batch.animalCount} animals"
            holder.status.text = batch.status.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
            
            // Format the date
            val formattedDate = try {
                dateFormat.format(batch.createdAt)
            } catch (e: Exception) {
                "N/A"
            }
            holder.createdDate.text = "Created: $formattedDate"
            
            // Set status color
            val (statusColor, bgColor) = when (batch.status.lowercase()) {
                "active" -> R.color.green_500 to R.drawable.bg_status_active
                "inactive" -> R.color.gray_500 to R.drawable.bg_status_inactive
                "quarantined" -> R.color.red_500 to R.drawable.bg_status_quarantined
                else -> R.color.blue_500 to R.drawable.bg_status_default
            }
            
            holder.status.setTextColor(ContextCompat.getColor(holder.itemView.context, statusColor))
            holder.status.background = ContextCompat.getDrawable(holder.itemView.context, bgColor)
            
            holder.root.setOnClickListener { onItemClick(batch) }
        }

        override fun getItemCount() = items.size
    }
    
    override fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        if (show) {
            binding.recyclerView.visibility = View.GONE
            binding.emptyState.root.visibility = View.GONE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
        }
    }
}
