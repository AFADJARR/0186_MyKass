package com.example.mykass.repositori

import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.KategoriPengeluaran

interface RepositoryKategori {
    suspend fun getKategori(search: String? = null): List<KategoriPengeluaran>
    suspend fun tambahKategori(kategori: KategoriPengeluaran): KategoriPengeluaran
    suspend fun ubahKategori(id: Int, kategori: KategoriPengeluaran): KategoriPengeluaran
    suspend fun hapusKategori(id: Int)
}

class JaringanRepositoryKategori(private val service: ServiceApiMyKass) : RepositoryKategori {

    override suspend fun getKategori(search: String?): List<KategoriPengeluaran> =
        panggilApi { service.getKategori(search?.takeIf { it.isNotBlank() }) }

    override suspend fun tambahKategori(kategori: KategoriPengeluaran): KategoriPengeluaran =
        panggilApi { service.tambahKategori(kategori) }

    override suspend fun ubahKategori(id: Int, kategori: KategoriPengeluaran): KategoriPengeluaran =
        panggilApi { service.ubahKategori(id, kategori) }

    override suspend fun hapusKategori(id: Int) =
        panggilHapus { service.hapusKategori(id) }
}