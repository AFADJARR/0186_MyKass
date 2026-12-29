package com.example.mykass.uiicontroller.route

object DestinasiPengeluaran : DestinasiNavigasi {
    override val route = "pengeluaran"
    override val judul = "Pengeluaran"
}

object DestinasiEntryPengeluaran : DestinasiNavigasi {
    override val route = "pengeluaran_tambah"
    override val judul = "Tambah Pengeluaran"
}

object DestinasiEditPengeluaran : DestinasiNavigasi {
    override val route = "pengeluaran_ubah"
    override val judul = "Ubah Pengeluaran"
    const val argId = "idPengeluaran"
    val routeWithArgs = "$route/{$argId}"
}