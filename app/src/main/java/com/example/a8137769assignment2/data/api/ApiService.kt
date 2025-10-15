package com.example.a8137769assignment2.data.api

import com.example.a8137769assignment2.data.model.AuthRequest
import com.example.a8137769assignment2.data.model.AuthResponse
import com.example.a8137769assignment2.data.model.DashboardResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @POST("sydney/auth")
    suspend fun login(@Body authRequest: AuthRequest): Response<AuthResponse>

    // This tells Retrofit to insert the keypass value into the URL path
    @GET("dashboard/{keypass}")
    suspend fun getDashboardData(@Path("keypass") keypass: String): Response<DashboardResponse>
}