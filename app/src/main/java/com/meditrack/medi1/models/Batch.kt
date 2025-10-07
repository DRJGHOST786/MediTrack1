package com.meditrack.medi1.models

data class Batch(
    val id: String,
    val name: String,
    val description: String = "",
    val status: String = "active",
    val manufacturingDate: String = "",
    val expiryDate: String = "",
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val createdBy: String = "",
    val animalIds: List<String> = emptyList(),
    val animalCount: Int = 0,
    val productId: List<String> = emptyList(),
    val quantity: Int = 0
)
