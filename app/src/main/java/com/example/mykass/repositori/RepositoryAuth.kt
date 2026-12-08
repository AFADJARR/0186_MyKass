package com.mykass.app.repositori

import com.mykass.app.modeldata.AuthResponse
import com.mykass.app.modeldata.User
import kotlinx.coroutines.delay

interface RepositoryAuth {
    suspend fun login(email: String, password: String): AuthResponse
    suspend fun register(nama: String, email: String, password: String): AuthResponse
    suspend fun logout()
}

class DummyRepositoryAuth : RepositoryAuth {

    private val bendahara = User(1, "Bendahara Kelas", "bendahara@mykass.com", "Bendahara")
    private val anggota = User(2, "Anggota Kelas", "anggota@mykass.com", "Anggota")

    override suspend fun login(email: String, password: String): AuthResponse {
        delay(500)
        return when {
            email == bendahara.email && password == "bendahara123" ->
                AuthResponse("token-dummy", "refresh-dummy", bendahara)
            email == anggota.email && password == "anggota123" ->
                AuthResponse("token-dummy", "refresh-dummy", anggota)
            else -> throw Exception("Email atau kata sandi salah")
        }
    }

    override suspend fun register(nama: String, email: String, password: String): AuthResponse {
        delay(500)
        val baru = User(idUsers = 3, nama = nama, email = email, peran = "Anggota")
        return AuthResponse("token-dummy", "refresh-dummy", baru)
    }

    override suspend fun logout() {
        delay(200)
    }
}