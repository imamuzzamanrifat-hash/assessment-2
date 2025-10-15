package com.example.a8137769assignment2.data.model

// You might need to add this import for SerializedName
import com.google.gson.annotations.SerializedName

data class AuthResponse(
    // Change the variable name to match the server's JSON key
    @SerializedName("keypass")
    val keypass: String
)