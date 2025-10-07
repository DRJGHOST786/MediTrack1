package com.meditrack.medi1.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Animal(
    val id: String,
    val name: String,
    val species: String,
    val age: Int,
    val weight: Double,
    val healthStatus: String,
    val dateOfBirth: String,
    val location: String,
    val owner: String
) : Parcelable
