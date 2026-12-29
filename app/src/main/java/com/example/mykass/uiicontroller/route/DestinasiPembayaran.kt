package com.example.mykass.uiicontroller.route

object DestinasiPembayaran : DestinasiNavigasi {
    override val route = "pembayaran"
    override val judul = "Pembayaran"
}

object DestinasiDetailPembayaran : DestinasiNavigasi {
    override val route = "pembayaran_detail"
    override val judul = "Detail Pembayaran"
    const val argId = "idPembayaran"
    val routeWithArgs = "$route/{$argId}"
}