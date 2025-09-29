package com.farmmanagementsystem.data.model

data class Prescription(
    val id: String,
    val treatmentRequestId: String,
    val date: String,
    val medication: String,
    val dosage: String
)
