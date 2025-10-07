package com.meditrack.medi1.models

data class User(
    val id: String,
    val name: String?,
    val email: String,
    val phone: String?,
    val role: UserRole,
    val createdAt: String?
)
