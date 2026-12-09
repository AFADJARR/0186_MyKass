package com.example.mykass.uiicontroller.route

object DestinasiAnggota : DestinasiNavigasi {
    override val route = "anggota"
    override val judul = "Anggota"
}

object DestinasiEntryAnggota : DestinasiNavigasi {
    override val route = "anggota_tambah"
    override val judul = "Tambah Anggota"
}

object DestinasiDetailAnggota : DestinasiNavigasi {
    override val route = "anggota_detail"
    override val judul = "Detail Anggota"
    const val argId = "idAnggota"
    val routeWithArgs = "$route/{$argId}"
}

object DestinasiEditAnggota : DestinasiNavigasi {
    override val route = "anggota_ubah"
    override val judul = "Ubah Anggota"
    const val argId = "idAnggota"
    val routeWithArgs = "$route/{$argId}"
}