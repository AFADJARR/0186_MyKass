package com.mykass.app.repositori

import com.mykass.app.modeldata.KategoriPengeluaran
import kotlinx.coroutines.delay

interface RepositoryKategori {
    suspend fun getKategori(search: String? = null): List<KategoriPengeluaran>
    suspend fun tambahKategori(kategori: KategoriPengeluaran): KategoriPengeluaran
    suspend fun ubahKategori(id: Int, kategori: KategoriPengeluaran): KategoriPengeluaran
    suspend fun hapusKategori(id: Int)
}
