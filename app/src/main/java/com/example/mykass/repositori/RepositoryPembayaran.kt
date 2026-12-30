package com.example.mykass.repositori

import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.modeldata.TunaiRequest
import com.example.mykass.modeldata.VerifikasiRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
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
    suspend fun unduhBukti(id: Int, tujuan: File)
}

class JaringanRepositoryPembayaran(private val service: ServiceApiMyKass) : RepositoryPembayaran {
    override suspend fun getPembayaran(
        search: String?, status: String?, idIuran: Int?, idUsers: Int?
    ): List<Pembayaran> = panggilApi {
        service.getPembayaran(search?.takeIf { it.isNotBlank() }, status, idIuran, idUsers)
    }

    override suspend fun getPembayaranById(id: Int): Pembayaran =
        panggilApi { service.getPembayaranById(id) }

    override suspend fun catatTunai(id: Int): Pembayaran = panggilApi {
        val tagihan = service.getPembayaranById(id)
        service.catatTunai(TunaiRequest(tagihan.idUsers, tagihan.idIuran))
    }

    override suspend fun unggahBukti(id: Int, berkas: File): Pembayaran {
        val jenis = if (berkas.extension.equals("png", ignoreCase = true)) "image/png" else "image/jpeg"
        val bagian = MultipartBody.Part.createFormData(
            "bukti", berkas.name, berkas.asRequestBody(jenis.toMediaType())
        )
        return panggilApi { service.unggahBukti(id, bagian) }
    }

    override suspend fun verifikasi(id: Int, diterima: Boolean): Pembayaran =
        panggilApi { service.verifikasi(id, VerifikasiRequest(diterima)) }

    override suspend fun hapusPembayaran(id: Int) =
        panggilHapus { service.hapusPembayaran(id) }

    override suspend fun unduhBukti(id: Int, tujuan: File) {
        val body = panggilApi { service.getBukti(id) }
        withContext(Dispatchers.IO) {
            body.byteStream().use { masuk ->
                tujuan.outputStream().use { keluar -> masuk.copyTo(keluar) }
            }
        }
    }
}