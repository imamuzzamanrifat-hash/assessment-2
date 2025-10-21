package com.example.a8137769assignment2.data.model

import com.squareup.moshi.Json

data class AuthResponse(
    @Json(name = "keypass")
    val keypass: String
)
