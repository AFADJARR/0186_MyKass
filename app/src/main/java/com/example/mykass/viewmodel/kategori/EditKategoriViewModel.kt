package com.example.mykass.viewmodel.kategori


data class UIStateEditKategori(
    val nama: String = "",
    val sedangMemuat: Boolean = true,
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)
