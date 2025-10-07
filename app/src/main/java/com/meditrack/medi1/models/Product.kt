package com.meditrack.medi1.models

data class Product(
    val id: String,
    val name: String,
    val category: String,
    val description: String,
    val unitPrice: Double,
    val stockQuantity: Int,
    val manufacturer: String,
    val expiryDate: String?,
    val prescriptionRequired: Boolean
)
