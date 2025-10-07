package com.meditrack.medi1.models

import com.meditrack.medi1.R

/**
 * Enum representing the possible statuses of a bill.
 *
 * @property displayName The user-friendly display name for the status
 * @property colorResId The color resource ID for the status background
 * @property textColorResId The color resource ID for the status text
 */
enum class BillStatus(
    val displayName: String,
    val colorResId: Int,
    val textColorResId: Int = android.R.color.white
) {
    PENDING(
        displayName = "Pending",
        colorResId = android.R.color.holo_orange_light,
        textColorResId = android.R.color.black
    ),
    PAID(
        displayName = "Paid",
        colorResId = android.R.color.holo_green_light
    ),
    OVERDUE(
        displayName = "Overdue",
        colorResId = android.R.color.holo_red_light
    ),
    CANCELLED(
        displayName = "Cancelled",
        colorResId = android.R.color.darker_gray
    ),
    REFUNDED(
        displayName = "Refunded",
        colorResId = android.R.color.holo_blue_light,
        textColorResId = android.R.color.black
    );

    companion object {
        /**
         * Returns the [BillStatus] corresponding to the given status string.
         * Case-insensitive comparison is used.
         *
         * @param status The status string to convert
         * @return The matching [BillStatus] or [PENDING] if no match is found
         */
        fun fromString(status: String?): BillStatus {
            return when (status?.uppercase()) {
                PENDING.name -> PENDING
                PAID.name -> PAID
                OVERDUE.name -> OVERDUE
                CANCELLED.name -> CANCELLED
                REFUNDED.name -> REFUNDED
                else -> PENDING // Default to PENDING for unknown statuses
            }
        }

        /**
         * Returns a list of all status display names.
         */
        fun getDisplayNames(): List<String> = values().map { it.displayName }

        /**
         * Returns a list of all status values as strings.
         */
        fun getStatusList(): List<String> = values().map { it.name }
    }

    /**
     * Returns true if this status indicates a completed state.
     */
    fun isCompleted(): Boolean = this in listOf(PAID, CANCELLED, REFUNDED)

    /**
     * Returns true if this status indicates an active state.
     */
    fun isActive(): Boolean = this in listOf(PENDING, OVERDUE)

    override fun toString(): String = name
}
