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

    private data class Akun(val user: User, val password: String)
    private val daftarAkun = mutableListOf(
        Akun(User(1, "Bendahara Kelas", "bendahara@mykass.com", "Bendahara"), "bendahara123")
    )
    private var idBerikut = 2

    override suspend fun login(email: String, password: String): AuthResponse {
        delay(500)
        val akun = daftarAkun.firstOrNull { it.user.email == email && it.password == password }
            ?: throw Exception("Email atau kata sandi salah")
        return AuthResponse("token-dummy", "refresh-dummy", akun.user)
    }

    override suspend fun register(nama: String, email: String, password: String): AuthResponse {
        delay(500)
        if (daftarAkun.any { it.user.email == email }) {
            throw Exception("Email sudah terdaftar")
        }
        val baru = User(idBerikut++, nama, email, "Anggota")
        daftarAkun.add(Akun(baru, password))
        return AuthResponse("token-dummy", "refresh-dummy", baru)
    }

    override suspend fun logout() {
        delay(200)
    }
}