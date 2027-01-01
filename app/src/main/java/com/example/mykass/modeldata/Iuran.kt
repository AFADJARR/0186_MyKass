package com.example.mykass.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Iuran(
    @SerialName("id_iuran") val idIuran: Int = 0,
    val nama: String = "",
    val nominal: Int = 0,
    @SerialName("jatuh_tempo") val jatuhTempo: String? = null,
    @SerialName("created_by") val createdBy: Int = 0,
    @SerialName("jumlah_lunas") val jumlahLunas: Int = 0,
    @SerialName("total_tagihan") val totalTagihan: Int = 0
)