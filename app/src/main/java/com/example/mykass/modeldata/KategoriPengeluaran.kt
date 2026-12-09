package com.example.mykass.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class KategoriPengeluaran(
    @SerialName("id_kategori") val idKategori: Int = 0,
    val nama: String = ""
)