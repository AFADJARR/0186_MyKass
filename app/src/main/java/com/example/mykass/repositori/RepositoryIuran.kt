package com.example.mykass.repositori

import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.Iuran

interface RepositoryIuran {
    suspend fun getIuran(search: String? = null): List<Iuran>
    suspend fun getIuranById(id: Int): Iuran
    suspend fun tambahIuran(iuran: Iuran): Iuran
    suspend fun ubahIuran(id: Int, iuran: Iuran): Iuran
    suspend fun hapusIuran(id: Int)
}

class JaringanRepositoryIuran(private val service: ServiceApiMyKass) : RepositoryIuran {

    override suspend fun getIuran(search: String?): List<Iuran> =
        panggilApi { service.getIuran(search?.takeIf { it.isNotBlank() }) }

    override suspend fun getIuranById(id: Int): Iuran =
        panggilApi { service.getIuranById(id) }

    override suspend fun tambahIuran(iuran: Iuran): Iuran =
        panggilApi { service.tambahIuran(iuran) }

    override suspend fun ubahIuran(id: Int, iuran: Iuran): Iuran =
        panggilApi { service.ubahIuran(id, iuran) }

    override suspend fun hapusIuran(id: Int) =
        panggilHapus { service.hapusIuran(id) }
}