package com.example.mykass.view.beranda

import com.example.mykass.uiicontroller.route.DestinasiAnggota
import com.example.mykass.uiicontroller.route.DestinasiIuran
import com.example.mykass.uiicontroller.route.DestinasiKategori

data class MenuBeranda(
    val judul: String,
    val deskripsi: String,
    val route: String,
    val tersedia: Boolean
)

fun daftarMenu(peran: String): List<MenuBeranda> =
    if (peran == "Bendahara") {
        listOf(
            MenuBeranda("Anggota", "Kelola data anggota kelas", DestinasiAnggota.route, true),
            MenuBeranda("Iuran", "Buat dan kelola iuran", DestinasiIuran.route, true),
            MenuBeranda("Pembayaran", "Verifikasi bukti dan catat tunai", "", false),
            MenuBeranda("Kategori Pengeluaran", "Kelola kategori pengeluaran", DestinasiKategori.route, true),
            MenuBeranda("Pengeluaran", "Catat pengeluaran kas", "", false)
        )
    } else {
        listOf(
            MenuBeranda("Tagihan Saya", "Lihat tagihan dan unggah bukti bayar", "", false),
            MenuBeranda("Iuran", "Daftar iuran kelas", DestinasiIuran.route, true),
            MenuBeranda("Pengeluaran", "Lihat pengeluaran kas", "", false)
        )
    }