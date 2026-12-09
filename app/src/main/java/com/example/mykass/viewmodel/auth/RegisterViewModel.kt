package com.example.mykass.viewmodel.auth

data class UIStateRegister(
    val nama: String = "",
    val email: String = "",
    val password: String = "",
    val konfirmasi: String = "",
    val sedangMemuat: Boolean = false,
    val pesanError: String? = null
)
