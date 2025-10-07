package com.meditrack.medi1.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.meditrack.medi1.R
import com.meditrack.medi1.models.Bill
import com.meditrack.medi1.models.BillStatus
import java.text.SimpleDateFormat
import java.util.*

class BillListAdapter(
    private var bills: List<Bill>,
    private val onBillClick: (Bill) -> Unit
) : RecyclerView.Adapter<BillListAdapter.BillViewHolder>() {
    
    private var isManagerView: Boolean = false
    
    constructor(bills: List<Bill>, onBillClick: (Bill) -> Unit, isManagerView: Boolean) : this(bills, onBillClick) {
        this.isManagerView = isManagerView
    }

    private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    inner class BillViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvBillId: TextView = itemView.findViewById(R.id.tvBillId)
        val tvBillAmount: TextView = itemView.findViewById(R.id.tvBillAmount)
        val tvBillDate: TextView = itemView.findViewById(R.id.tvBillDate)
        val tvBillStatus: TextView = itemView.findViewById(R.id.tvBillStatus)
        val tvBillItemsCount: TextView = itemView.findViewById(R.id.tvBillItemsCount)
        val tvFarmerName: TextView? = itemView.findViewById(R.id.tvFarmerName)
        val tvDueDate: TextView? = itemView.findViewById(R.id.tvDueDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BillViewHolder {
        val layoutRes = if (isManagerView) {
            R.layout.item_bill_list_manager
        } else {
            R.layout.item_bill_list
        }
        val view = LayoutInflater.from(parent.context)
            .inflate(layoutRes, parent, false)
        return BillViewHolder(view)
    }

    override fun onBindViewHolder(holder: BillViewHolder, position: Int) {
        val bill = bills.getOrNull(position) ?: return
        val context = holder.itemView.context

        // Set bill ID
        holder.tvBillId.text = "#${bill.id.takeLast(6).uppercase()}"

        // Set bill amount with null safety
        holder.tvBillAmount.text = String.format("₹%.2f", bill.total ?: 0.0)

        // Set bill date with null safety and better error handling
        holder.tvBillDate.text = try {
            bill.billDate?.let { dateStr ->
                val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
                inputFormat.parse(dateStr)?.let { date ->
                    dateFormat.format(date)
                } ?: dateStr
            } ?: "Date not available"
        } catch (e: Exception) {
            bill.billDate ?: "Date not available"
        }

        // Set bill status with null safety
        val status = bill.status?.uppercase(Locale.getDefault()) ?: "PENDING"
        holder.tvBillStatus.text = status
        updateStatusBackground(holder.tvBillStatus, status, context)

        // Set bill items count with null safety
        val items = bill.items ?: emptyList()
        val itemsCount = items.size
        val medicinesCount = items.count { item ->
            item.description?.contains("medicine", true) == true
        }
        val treatmentsCount = items.count { item ->
            item.description?.contains("treatment", true) == true
        }
        
        val itemsText = when {
            itemsCount == 1 -> "1 item • "
            else -> "$itemsCount items • "
        }
        
        val details = mutableListOf<String>()
        if (medicinesCount > 0) {
            details.add("$medicinesCount ${if (medicinesCount == 1) "medicine" else "medicines"}")
        }
        if (treatmentsCount > 0) {
            details.add("$treatmentsCount ${if (treatmentsCount == 1) "treatment" else "treatments"}")
        }
        
        holder.tvBillItemsCount.text = itemsText + details.joinToString(", ")
        
        // Set additional fields for manager view with null safety
        if (isManagerView) {
            // Set customer name with null safety
            holder.tvFarmerName?.text = bill.customerName ?: context.getString(R.string.unknown_farmer)
            
            // Set due date with color coding and better error handling
            try {
                bill.dueDate?.let { dueDateStr ->
                    val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
                    val dueDate = inputFormat.parse(dueDateStr)
                    
                    dueDate?.let { date ->
                        val formattedDate = dateFormat.format(date)
                        holder.tvDueDate?.text = context.getString(R.string.due_date_format, formattedDate)
                        
                        // Color code based on due date
                        val today = Calendar.getInstance()
                        val due = Calendar.getInstance().apply { time = date }
                        
                        val statusColor = when {
                            bill.status.equals(BillStatus.PAID.name, ignoreCase = true) -> R.color.green_500
                            today.after(due) -> R.color.red_500
                            else -> {
                                val daysUntilDue = ((due.timeInMillis - today.timeInMillis) / (1000 * 60 * 60 * 24)).toInt()
                                when {
                                    daysUntilDue in 0..2 -> R.color.orange_500
                                    else -> R.color.gray_600
                                }
                            }
                        }
                        
                        holder.tvDueDate?.setTextColor(ContextCompat.getColor(context, statusColor))
                        return@let
                    }
                    
                    // If we get here, date parsing failed
                    holder.tvDueDate?.text = context.getString(R.string.due_date_unknown, dueDateStr)
                } ?: run {
                    holder.tvDueDate?.text = context.getString(R.string.no_due_date)
                    holder.tvDueDate?.setTextColor(ContextCompat.getColor(context, R.color.gray_500))
                }
            } catch (e: Exception) {
                holder.tvDueDate?.text = context.getString(R.string.date_error)
                holder.tvDueDate?.setTextColor(ContextCompat.getColor(context, R.color.gray_500))
            }
        }

        // Set click listener
        holder.itemView.setOnClickListener {
            onBillClick(bill)
        }
    }

    private fun updateStatusBackground(textView: TextView, status: String, context: Context) {
        val (bgRes, textColor) = when (BillStatus.fromString(status)) {
            BillStatus.PAID -> 
                R.drawable.bg_status_paid to R.color.white
            BillStatus.CANCELLED -> 
                R.drawable.bg_status_cancelled to R.color.white
            BillStatus.REFUNDED -> 
                R.drawable.bg_status_completed to R.color.white
            BillStatus.OVERDUE ->
                R.drawable.bg_status_cancelled to R.color.white  // Using cancelled style for overdue
            else -> 
                R.drawable.bg_status_pending to R.color.black  // Pending status with black text for better visibility
        }

        textView.setBackgroundResource(bgRes)
        textView.setTextColor(ContextCompat.getColor(context, textColor))
    }

    fun updateBills(newBills: List<Bill>) {
        this.bills = newBills
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = bills.size
}
