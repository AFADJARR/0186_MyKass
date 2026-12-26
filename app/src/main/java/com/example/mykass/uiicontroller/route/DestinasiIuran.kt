package com.example.mykass.uiicontroller.route

object DestinasiIuran : DestinasiNavigasi {
    override val route = "iuran"
    override val judul = "Iuran"
}

object DestinasiEntryIuran : DestinasiNavigasi {
    override val route = "iuran_tambah"
    override val judul = "Tambah Iuran"
}

object DestinasiDetailIuran : DestinasiNavigasi {
    override val route = "iuran_detail"
    override val judul = "Detail Iuran"
    const val argId = "idIuran"
    val routeWithArgs = "$route/{$argId}"
}

object DestinasiEditIuran : DestinasiNavigasi {
    override val route = "iuran_ubah"
    override val judul = "Ubah Iuran"
    const val argId = "idIuran"
    val routeWithArgs = "$route/{$argId}"
}