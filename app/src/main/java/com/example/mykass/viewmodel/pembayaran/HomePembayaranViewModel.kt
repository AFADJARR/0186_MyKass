package com.example.mykass.viewmodel.pembayaran
import com.example.mykass.modeldata.Pembayaran

sealed interface StatusPembayaran {
    data object Memuat : StatusPembayaran
    data class Sukses(val daftar: List<Pembayaran>) : StatusPembayaran
    data class Gagal(val pesan: String) : StatusPembayaran
}