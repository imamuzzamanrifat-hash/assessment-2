package com.example.a8137769assignment2.data.repository

import com.example.a8137769assignment2.data.api.ApiService
import com.example.a8137769assignment2.data.model.AuthRequest
import com.example.a8137769assignment2.data.model.AuthResponse
import com.example.a8137769assignment2.util.Resource
import com.example.a8137769assignment2.util.SessionManager
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val apiService: ApiService,
    private val sessionManager: SessionManager // Injected the SessionManager
) {
    suspend fun login(username: String, password: String): Resource<AuthResponse> {
        return try {
            val response = apiService.login(AuthRequest(username, password))
            if (response.isSuccessful && response.body() != null) {
                // Save the token upon successful login
                sessionManager.authToken = response.body()!!.keypass
                Resource.Success(response.body()!!)
            } else {
                Resource.Error("Authentication failed: ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("An error occurred: ${e.message}")
        }
    }
}