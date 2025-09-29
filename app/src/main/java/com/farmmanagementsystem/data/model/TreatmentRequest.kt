package com.farmmanagementsystem.data.model

data class TreatmentRequest(
    val id: String,
    val animalId: String,
    val requestDate: String,
    val status: String,
    val description: String
)
