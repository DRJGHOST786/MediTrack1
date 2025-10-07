package com.meditrack.medi1.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.meditrack.medi1.R
import com.meditrack.medi1.models.BillItem

class BillItemAdapter(
    var items: List<BillItem>
) : RecyclerView.Adapter<BillItemAdapter.BillItemViewHolder>() {

    inner class BillItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        val tvUnitPrice: TextView = itemView.findViewById(R.id.tvUnitPrice)
        val tvTotalPrice: TextView = itemView.findViewById(R.id.tvTotalPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BillItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_bill, parent, false)
        return BillItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: BillItemViewHolder, position: Int) {
        val item = items[position]
        
        holder.tvDescription.text = item.description
        holder.tvQuantity.text = item.quantity.toString()
        holder.tvUnitPrice.text = String.format("₹%.2f", item.unitPrice)
        holder.tvTotalPrice.text = String.format("₹%.2f", item.totalPrice)
    }

    override fun getItemCount(): Int = items.size
}
