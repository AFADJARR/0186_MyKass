package com.mykass.app.repositori

import com.mykass.app.modeldata.AuthResponse

interface RepositoryAuth {
    suspend fun login(email: String, password: String): AuthResponse
    suspend fun register(nama: String, email: String, password: String): AuthResponse
    suspend fun logout()
}