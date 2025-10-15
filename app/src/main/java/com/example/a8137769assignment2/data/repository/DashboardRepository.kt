package com.example.a8137769assignment2.data.repository

import com.example.a8137769assignment2.data.api.ApiService
import com.example.a8137769assignment2.data.model.DashboardEntity
import com.example.a8137769assignment2.util.Resource
import com.example.a8137769assignment2.util.SessionManager
import javax.inject.Inject

class DashboardRepository @Inject constructor(
    private val apiService: ApiService,
    private val sessionManager: SessionManager // Inject SessionManager
) {

    suspend fun getDashboardData(): Resource<List<DashboardEntity>> {
        val keypass = sessionManager.authToken

        // Safety check: if there's no token, fail immediately.
        if (keypass == null) {
            return Resource.Error("Not authenticated. Please log in again.")
        }

        return try {
            // Pass the keypass into the API call
            val response = apiService.getDashboardData(keypass)

            if (response.isSuccessful && response.body() != null) {
                // Extract the list of entities from the response object
                Resource.Success(response.body()!!.entities)
            } else {
                Resource.Error("API Error: ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("An error occurred: ${e.message}")
        }
    }
}