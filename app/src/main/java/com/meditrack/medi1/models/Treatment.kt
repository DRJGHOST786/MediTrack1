package com.meditrack.medi1.models

import java.util.*

data class Treatment(
    val id: String = "",
    val animalId: String = "",
    val animalName: String = "",
    val symptoms: String = "",
    val diagnosis: String = "",
    val prescription: String = "",
    val vetId: String = "",
    val vetName: String = "",
    val status: String = "pending", // pending, in_progress, completed, cancelled
    val createdAt: Date = Date(),
    val updatedAt: Date = Date()
) {
    companion object {
        const val STATUS_PENDING = "pending"
        const val STATUS_IN_PROGRESS = "in_progress"
        const val STATUS_COMPLETED = "completed"
        const val STATUS_CANCELLED = "cancelled"
    }
}
