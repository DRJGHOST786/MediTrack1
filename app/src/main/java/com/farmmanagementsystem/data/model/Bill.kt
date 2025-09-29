package com.farmmanagementsystem.data.model

data class Bill(
    val id: String,
    val date: String,
    val amount: Double,
    val description: String,
    val status: String
)
