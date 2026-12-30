package com.example.mykass.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Ringkasan(
    val saldo: Int = 0,
    @SerialName("total_pemasukan") val totalPemasukan: Int = 0,
    @SerialName("total_pengeluaran") val totalPengeluaran: Int = 0,
    @SerialName("menunggu_verifikasi") val menungguVerifikasi: Int = 0,
    @SerialName("tagihan_belum_lunas") val tagihanBelumLunas: Int = 0,
    @SerialName("total_tagihan_belum_lunas") val totalTagihanBelumLunas: Int = 0
)