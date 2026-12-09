package com.example.mykass.repositori

import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.RegisterRequest
import com.example.mykass.modeldata.User

interface RepositoryAnggota {
    suspend fun getAnggota(search: String? = null): List<User>
    suspend fun getAnggotaById(id: Int): User
    suspend fun tambahAnggota(request: RegisterRequest): User
    suspend fun ubahAnggota(id: Int, user: User): User
    suspend fun hapusAnggota(id: Int)
}

class JaringanRepositoryAnggota(private val service: ServiceApiMyKass) : RepositoryAnggota {

    override suspend fun getAnggota(search: String?): List<User> =
        panggilApi { service.getAnggota(search?.takeIf { it.isNotBlank() }) }

    override suspend fun getAnggotaById(id: Int): User =
        panggilApi { service.getAnggotaById(id) }

    override suspend fun tambahAnggota(request: RegisterRequest): User =
        panggilApi { service.register(request) }.user

    override suspend fun ubahAnggota(id: Int, user: User): User =
        panggilApi { service.ubahAnggota(id, user) }

    override suspend fun hapusAnggota(id: Int) =
        panggilHapus { service.hapusAnggota(id) }
}