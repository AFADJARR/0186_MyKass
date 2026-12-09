package com.example.mykass.view.beranda

data class MenuBeranda(
    val judul: String,
    val deskripsi: String,
    val route: String,
    val tersedia: Boolean
)

fun daftarMenu(peran: String): List<MenuBeranda> =
    if (peran == "Bendahara") {
        listOf(
            MenuBeranda("Anggota", "Kelola data anggota kelas", "", false),
            MenuBeranda("Iuran", "Buat dan kelola iuran", "", false),
            MenuBeranda("Pembayaran", "Verifikasi bukti dan catat tunai", "", false),
            MenuBeranda("Kategori Pengeluaran", "Kelola kategori pengeluaran", "", false),
            MenuBeranda("Pengeluaran", "Catat pengeluaran kas", "", false)
        )
    } else {
        listOf(
            MenuBeranda("Tagihan Saya", "Lihat tagihan dan unggah bukti bayar", "", false),
            MenuBeranda("Iuran", "Daftar iuran kelas", "", false),
            MenuBeranda("Pengeluaran", "Lihat pengeluaran kas", "", false)
        )
    }