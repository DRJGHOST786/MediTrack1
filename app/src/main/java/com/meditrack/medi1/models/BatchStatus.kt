package com.meditrack.medi1.models

enum class BatchStatus(val displayName: String) {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    QUARANTINED("Quarantined"),
    COMPLETED("Completed"),
    PENDING("Pending");

    companion object {
        fun fromDisplayName(displayName: String): String {
            return values().find { it.displayName.equals(displayName, ignoreCase = true) }?.name?.lowercase() ?: "active"
        }
    }
}
