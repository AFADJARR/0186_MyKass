package com.example.mykass.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pengeluaran(
    @SerialName("id_pengeluaran") val idPengeluaran: Int = 0,
    @SerialName("id_kategori") val idKategori: Int = 0,
    @SerialName("created_by") val createdBy: Int = 0,
    val judul: String = "",
    val jumlah: Int = 0,
    val tanggal: String = "",
    val catatan: String? = null,
    @SerialName("nama_kategori") val namaKategori: String = ""
)