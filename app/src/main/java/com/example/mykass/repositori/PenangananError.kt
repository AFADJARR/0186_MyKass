package com.example.mykass.repositori

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

@Serializable
private data class ErrorApi(
    val message: String? = null,
    val pesan: String? = null
)
private val jsonError = Json { ignoreUnknownKeys = true }

private fun ambilPesan(isi: String?, kode: Int): String {
    val pesan = try {
        isi?.let {
            val galat = jsonError.decodeFromString<ErrorApi>(it)
            galat.message ?: galat.pesan
        }
    } catch (e: Exception) {
        null
    }
    return pesan ?: "Terjadi kesalahan ($kode)"
}
suspend fun <T> panggilApi(blok: suspend () -> T): T {
    try {
        return blok()
    } catch (e: HttpException) {
        throw Exception(ambilPesan(e.response()?.errorBody()?.string(), e.code()))
    } catch (e: IOException) {
        throw Exception("Koneksi gagal. Periksa jaringan atau coba lagi")
    }
}

suspend fun panggilHapus(blok: suspend () -> Response<Unit>) {
    val hasil = panggilApi(blok)
    if (!hasil.isSuccessful) {
        throw Exception(ambilPesan(hasil.errorBody()?.string(), hasil.code()))
    }
}