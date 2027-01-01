package com.example.mykass.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pembayaran(
    @SerialName("id_pembayaran") val idPembayaran: Int = 0,
    @SerialName("id_users") val idUsers: Int = 0,
    @SerialName("id_iuran") val idIuran: Int = 0,
    val status: String = "belum",
    @SerialName("tanggal_bayar") val tanggalBayar: String? = null,
    val bukti: String? = null,
    @SerialName("nama_anggota") val namaAnggota: String = "",
    @SerialName("nama_iuran") val namaIuran: String = "",
    val nominal: Int = 0,
    @SerialName("jatuh_tempo") val jatuhTempo: String? = null
)

@Serializable
data class VerifikasiRequest(
    val diterima: Boolean
)

@Serializable
data class TunaiRequest(
    @SerialName("id_users") val idUsers: Int,
    @SerialName("id_iuran") val idIuran: Int
)