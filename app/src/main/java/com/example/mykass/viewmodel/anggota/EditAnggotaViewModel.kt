package com.example.mykass.viewmodel.anggota


data class UIStateEditAnggota(
    val nama: String = "",
    val email: String = "",
    val sedangMemuat: Boolean = true,
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)
