package com.example.a8137769assignment2.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DashboardEntity(
    // These now match the JSON from the server
    val name: String,
    val architect: String,
    val location: String,
    val yearCompleted: Int,
    val style: String,
    val height: Int,
    val description: String
) : Parcelable
