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
