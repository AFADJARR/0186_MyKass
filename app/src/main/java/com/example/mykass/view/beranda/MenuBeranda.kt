package com.example.mykass.view.beranda

import com.example.mykass.uiicontroller.route.DestinasiAnggota
import com.example.mykass.uiicontroller.route.DestinasiIuran
import com.example.mykass.uiicontroller.route.DestinasiKategori
import com.example.mykass.uiicontroller.route.DestinasiPembayaran
import com.example.mykass.uiicontroller.route.DestinasiPengeluaran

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
            MenuBeranda("Pembayaran", "Verifikasi dan catat pembayaran", DestinasiPembayaran.route, true),
            MenuBeranda("Kategori Pengeluaran", "Kelola kategori pengeluaran", DestinasiKategori.route, true),
            MenuBeranda("Pengeluaran", "Catat pengeluaran kas", DestinasiPengeluaran.route, true)
        )
    } else {
        listOf(
            MenuBeranda("Tagihan Saya", "Lihat tagihan dan unggah bukti", DestinasiPembayaran.route, true),
            MenuBeranda("Iuran", "Daftar iuran kelas", DestinasiIuran.route, true),
            MenuBeranda("Pengeluaran", "Lihat pengeluaran kas", DestinasiPengeluaran.route, true)
        )
    }