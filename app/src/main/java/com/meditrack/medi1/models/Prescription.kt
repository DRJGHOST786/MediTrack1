package com.meditrack.medi1.models

data class Prescription(
    val id: String,
    val animalId: String,
    val animalName: String,
    val veterinarian: String,
    val medications: List<Medication>,
    val dosage: String,
    val duration: String,
    val instructions: String,
    val issuedDate: String,
    val status: String
)

data class Medication(
    val name: String,
    val quantity: String,
    val frequency: String
)
