package com.mykass.app.repositori

import com.mykass.app.modeldata.RegisterRequest
import com.mykass.app.modeldata.User
import kotlinx.coroutines.delay

interface RepositoryAnggota {
    suspend fun getAnggota(search: String? = null): List<User>
    suspend fun getAnggotaById(id: Int): User
    suspend fun tambahAnggota(request: RegisterRequest): User
    suspend fun ubahAnggota(id: Int, user: User): User
    suspend fun hapusAnggota(id: Int)
}

class DummyRepositoryAnggota : RepositoryAnggota {

    private val data = mutableListOf<User>()
    private var idBerikut = 2 // id 1 dipakai akun Bendahara

    override suspend fun getAnggota(search: String?): List<User> {
        delay(300)
        return if (search.isNullOrBlank()) data.toList()
        else data.filter {
            it.nama.contains(search, ignoreCase = true) ||
                    it.email.contains(search, ignoreCase = true)
        }
    }

    override suspend fun getAnggotaById(id: Int): User {
        delay(200)
        return data.firstOrNull { it.idUsers == id }
            ?: throw Exception("Anggota tidak ditemukan")
    }

    override suspend fun tambahAnggota(request: RegisterRequest): User {
        delay(300)
        if (data.any { it.email == request.email }) {
            throw Exception("Email sudah terdaftar")
        }
        val baru = User(idBerikut++, request.nama, request.email, "Anggota")
        data.add(baru)
        return baru
    }

    override suspend fun ubahAnggota(id: Int, user: User): User {
        delay(300)
        val index = data.indexOfFirst { it.idUsers == id }
        if (index == -1) throw Exception("Anggota tidak ditemukan")
        val baru = user.copy(idUsers = id, peran = "Anggota")
        data[index] = baru
        return baru
    }

    override suspend fun hapusAnggota(id: Int) {
        delay(300)
        data.removeAll { it.idUsers == id }
    }
}