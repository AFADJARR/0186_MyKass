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

class DummyRepositoryIuran : RepositoryIuran {

    private val data = mutableListOf<Iuran>()
    private var idBerikut = 1

    override suspend fun getIuran(search: String?): List<Iuran> {
        delay(300)
        return if (search.isNullOrBlank()) data.toList()
        else data.filter { it.nama.contains(search, ignoreCase = true) }
    }

    override suspend fun getIuranById(id: Int): Iuran {
        delay(200)
        return data.firstOrNull { it.idIuran == id }
            ?: throw Exception("Iuran tidak ditemukan")
    }

    override suspend fun tambahIuran(iuran: Iuran): Iuran {
        delay(300)
        val baru = iuran.copy(idIuran = idBerikut++, createdBy = 1)
        data.add(baru)
        return baru
    }

    override suspend fun ubahIuran(id: Int, iuran: Iuran): Iuran {
        delay(300)
        val index = data.indexOfFirst { it.idIuran == id }
        if (index == -1) throw Exception("Iuran tidak ditemukan")
        val baru = iuran.copy(idIuran = id, createdBy = data[index].createdBy)
        data[index] = baru
        return baru
    }

    override suspend fun hapusIuran(id: Int) {
        delay(300)
        data.removeAll { it.idIuran == id }
    }
}