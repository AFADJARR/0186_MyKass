package com.example.mykass.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Ringkasan(
    val saldo: Int = 0,
    @SerialName("total_pemasukan") val totalPemasukan: Int = 0,
    @SerialName("total_pengeluaran") val totalPengeluaran: Int = 0
)