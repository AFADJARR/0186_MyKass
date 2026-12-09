package com.example.mykass.repositori

import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.Pengeluaran

interface RepositoryPengeluaran {
    suspend fun getPengeluaran(search: String? = null): List<Pengeluaran>
    suspend fun getPengeluaranById(id: Int): Pengeluaran
    suspend fun tambahPengeluaran(pengeluaran: Pengeluaran): Pengeluaran
    suspend fun ubahPengeluaran(id: Int, pengeluaran: Pengeluaran): Pengeluaran
    suspend fun hapusPengeluaran(id: Int)
}

class JaringanRepositoryPengeluaran(private val service: ServiceApiMyKass) : RepositoryPengeluaran {

    override suspend fun getPengeluaran(search: String?): List<Pengeluaran> =
        panggilApi { service.getPengeluaran(search?.takeIf { it.isNotBlank() }) }

    override suspend fun getPengeluaranById(id: Int): Pengeluaran =
        panggilApi { service.getPengeluaranById(id) }

    override suspend fun tambahPengeluaran(pengeluaran: Pengeluaran): Pengeluaran =
        panggilApi { service.tambahPengeluaran(pengeluaran) }

    override suspend fun ubahPengeluaran(id: Int, pengeluaran: Pengeluaran): Pengeluaran =
        panggilApi { service.ubahPengeluaran(id, pengeluaran) }

    override suspend fun hapusPengeluaran(id: Int) =
        panggilHapus { service.hapusPengeluaran(id) }
}