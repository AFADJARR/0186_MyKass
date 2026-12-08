package com.mykass.app.repositori

import com.mykass.app.modeldata.Iuran
import kotlinx.coroutines.delay

interface RepositoryIuran {
    suspend fun getIuran(search: String? = null): List<Iuran>
    suspend fun getIuranById(id: Int): Iuran
    suspend fun tambahIuran(iuran: Iuran): Iuran
    suspend fun ubahIuran(id: Int, iuran: Iuran): Iuran
    suspend fun hapusIuran(id: Int)
}