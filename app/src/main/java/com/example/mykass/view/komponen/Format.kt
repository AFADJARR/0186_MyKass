package com.example.mykass.view.komponen

import java.text.NumberFormat
import java.util.Locale

fun formatRupiah(nilai: Long): String {
    val format = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
    return if (nilai < 0) "-Rp ${format.format(-nilai)}" else "Rp ${format.format(nilai)}"
}
fun labelStatus(status: String): String = when (status) {
    "belum" -> "Belum bayar"
    "menunggu" -> "Menunggu verifikasi"
    "lunas" -> "Lunas"
    else -> status
}