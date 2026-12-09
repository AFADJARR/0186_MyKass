package com.example.mykass.repositori

import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.Pembayaran
import java.io.File

interface RepositoryPembayaran {
    suspend fun getPembayaran(
        search: String? = null,
        status: String? = null,
        idIuran: Int? = null,
        idUsers: Int? = null
    ): List<Pembayaran>
    suspend fun getPembayaranById(id: Int): Pembayaran
    suspend fun catatTunai(id: Int): Pembayaran
    suspend fun unggahBukti(id: Int, berkas: File): Pembayaran
    suspend fun verifikasi(id: Int, diterima: Boolean): Pembayaran
    suspend fun hapusPembayaran(id: Int)
}
