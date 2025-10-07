package com.meditrack.medi1.models

data class TreatmentRequest(
    val id: String,
    val animalId: String,
    val animalName: String,
    val symptoms: String,
    val priority: String,
    val requestedDate: String,
    val requestedBy: String,
    val status: String,
    val assignedVet: String?,
    val treatmentNotes: String?
)
