package com.example.mykass.uiicontroller.route

object DestinasiKategori : DestinasiNavigasi {
    override val route = "kategori"
    override val judul = "Kategori Pengeluaran"
}

object DestinasiEntryKategori : DestinasiNavigasi {
    override val route = "kategori_tambah"
    override val judul = "Tambah Kategori"
}

object DestinasiEditKategori : DestinasiNavigasi {
    override val route = "kategori_ubah"
    override val judul = "Ubah Kategori"
    const val argId = "idKategori"
    val routeWithArgs = "$route/{$argId}"
}