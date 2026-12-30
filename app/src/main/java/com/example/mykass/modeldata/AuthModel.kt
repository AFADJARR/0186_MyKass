package com.example.mykass.modeldata

import com.example.mykass.modeldata.User
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String
)

@Serializable
data class RefreshRequest(
    @SerialName("refresh_token") val refreshToken: String
)

@Serializable
data class AuthResponse(
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String,
    val user: User
)


@Serializable
data class TambahAnggotaRequest(
    val nama: String,
    val email: String,
    val password: String,
    val peran: String
)

@Serializable
data class UbahAnggotaRequest(
    val nama: String,
    val email: String,
    val peran: String,
    val password: String? = null
)