package com.meditrack.medi1.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.meditrack.medi1.R
import com.meditrack.medi1.models.Treatment
import java.text.SimpleDateFormat
import java.util.*

class TreatmentAdapter(
    private val onItemClick: (Treatment) -> Unit
) : RecyclerView.Adapter<TreatmentAdapter.TreatmentViewHolder>() {

    private val treatments = mutableListOf<Treatment>()
    private val dateFormat = SimpleDateFormat("MMM d, yyyy, hh:mm a", Locale.getDefault())

    fun updateTreatments(newTreatments: List<Treatment>) {
        treatments.clear()
        treatments.addAll(newTreatments)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TreatmentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_treatment, parent, false)
        return TreatmentViewHolder(view)
    }

    override fun onBindViewHolder(holder: TreatmentViewHolder, position: Int) {
        val treatment = treatments[position]
        holder.bind(treatment)
        holder.itemView.setOnClickListener { onItemClick(treatment) }
    }

    override fun getItemCount() = treatments.size

    inner class TreatmentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvAnimalName: TextView = itemView.findViewById(R.id.tvAnimalName)
        private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        private val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        private val tvSymptoms: TextView = itemView.findViewById(R.id.tvSymptoms)
        private val tvVetName: TextView = itemView.findViewById(R.id.tvVetName)
        private val tvPrescription: TextView = itemView.findViewById(R.id.tvPrescription)

        fun bind(treatment: Treatment) {
            tvAnimalName.text = treatment.animalName
            tvStatus.text = treatment.status.replace("_", " ").replaceFirstChar { 
                if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() 
            }
            tvDate.text = dateFormat.format(treatment.updatedAt)
            tvSymptoms.text = "Symptoms: ${treatment.symptoms}"
            tvVetName.text = "Vet: ${treatment.vetName}"
            tvPrescription.text = "Prescription: ${treatment.prescription}"

            // Update status background color
            val statusBg = when (treatment.status) {
                Treatment.STATUS_COMPLETED -> R.drawable.bg_status_completed
                Treatment.STATUS_CANCELLED -> R.drawable.bg_status_cancelled
                Treatment.STATUS_IN_PROGRESS -> R.drawable.bg_status_in_progress
                else -> R.drawable.bg_status_pending
            }
            tvStatus.setBackgroundResource(statusBg)
        }
    }
}
