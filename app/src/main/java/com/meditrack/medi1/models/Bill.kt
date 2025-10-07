package com.meditrack.medi1.models

data class Bill(
    val id: String,
    val customerName: String,
    val customerType: String, // Farmer, Farm Manager, etc.
    val items: List<BillItem>,
    val subtotal: Double,
    val tax: Double,
    val total: Double,
    val billDate: String,
    val dueDate: String,
    val status: String,
    val paymentMethod: String?
)

data class BillItem(
    val description: String,
    val quantity: Int,
    val unitPrice: Double,
    val totalPrice: Double
)
