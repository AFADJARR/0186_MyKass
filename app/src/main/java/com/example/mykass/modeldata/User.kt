package com.example.mykass.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    @SerialName("id_users") val idUsers: Int = 0,
    val nama: String = "",
    val email: String = "",
    val peran: String = "Anggota"
)