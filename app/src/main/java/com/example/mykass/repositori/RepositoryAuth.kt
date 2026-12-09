package com.example.mykass.repositori

import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.AuthResponse
import com.example.mykass.modeldata.LoginRequest
import com.example.mykass.modeldata.RefreshRequest
import com.example.mykass.modeldata.RegisterRequest
import com.example.mykass.penyimpanan.TokenStorage

interface RepositoryAuth {
    suspend fun login(email: String, password: String): AuthResponse
    suspend fun register(nama: String, email: String, password: String): AuthResponse
    suspend fun logout()
}

class JaringanRepositoryAuth(
    private val service: ServiceApiMyKass,
    private val tokenStorage: TokenStorage
) : RepositoryAuth {

    override suspend fun login(email: String, password: String): AuthResponse {
        val hasil = panggilApi { service.login(LoginRequest(email, password)) }
        tokenStorage.simpanSesi(hasil.accessToken, hasil.refreshToken, hasil.user)
        return hasil
    }

    override suspend fun register(nama: String, email: String, password: String): AuthResponse {
        val hasil = panggilApi { service.register(RegisterRequest(nama, email, password)) }
        tokenStorage.simpanSesi(hasil.accessToken, hasil.refreshToken, hasil.user)
        return hasil
    }

    override suspend fun logout() {
        val refresh = tokenStorage.ambilRefreshToken()
        if (refresh != null) {
            try {
                service.logout(RefreshRequest(refresh))
            } catch (e: Exception) {
            }
        }
        tokenStorage.hapusSesi()
    }
}