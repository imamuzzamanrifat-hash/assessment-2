package com.example.a8137769assignment2.util


import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionManager @Inject constructor() {
    @Volatile
    var authToken: String? = null
}