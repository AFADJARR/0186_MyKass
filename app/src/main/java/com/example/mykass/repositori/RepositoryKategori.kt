package com.mykass.app.repositori

import com.mykass.app.modeldata.KategoriPengeluaran
import kotlinx.coroutines.delay

interface RepositoryKategori {
    suspend fun getKategori(search: String? = null): List<KategoriPengeluaran>
    suspend fun tambahKategori(kategori: KategoriPengeluaran): KategoriPengeluaran
    suspend fun ubahKategori(id: Int, kategori: KategoriPengeluaran): KategoriPengeluaran
    suspend fun hapusKategori(id: Int)
}

class DummyRepositoryKategori : RepositoryKategori {

    private val data = mutableListOf<KategoriPengeluaran>()
    private var idBerikut = 1

    override suspend fun getKategori(search: String?): List<KategoriPengeluaran> {
        delay(300)
        return if (search.isNullOrBlank()) data.toList()
        else data.filter { it.nama.contains(search, ignoreCase = true) }
    }

    override suspend fun tambahKategori(kategori: KategoriPengeluaran): KategoriPengeluaran {
        delay(300)
        val baru = kategori.copy(idKategori = idBerikut++)
        data.add(baru)
        return baru
    }

    override suspend fun ubahKategori(id: Int, kategori: KategoriPengeluaran): KategoriPengeluaran {
        delay(300)
        val index = data.indexOfFirst { it.idKategori == id }
        if (index == -1) throw Exception("Kategori tidak ditemukan")
        val baru = kategori.copy(idKategori = id)
        data[index] = baru
        return baru
    }

    override suspend fun hapusKategori(id: Int) {
        delay(300)
        data.removeAll { it.idKategori == id }
    }
}