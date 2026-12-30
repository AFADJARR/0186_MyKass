package com.example.mykass.view.beranda

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.mykass.R
import com.example.mykass.uiicontroller.route.DestinasiAnggota
import com.example.mykass.uiicontroller.route.DestinasiIuran
import com.example.mykass.uiicontroller.route.DestinasiKategori
import com.example.mykass.uiicontroller.route.DestinasiPembayaran
import com.example.mykass.uiicontroller.route.DestinasiPengeluaran

data class MenuBeranda(
    @StringRes val judul: Int,
    @StringRes val deskripsi: Int,
    val route: String,
    val ikon: ImageVector
)

fun daftarMenu(peran: String): List<MenuBeranda> =
    if (peran == "Bendahara") {
        listOf(
            MenuBeranda(R.string.menu_anggota, R.string.menu_anggota_desk,
                DestinasiAnggota.route, Icons.Default.Person),
            MenuBeranda(R.string.menu_iuran, R.string.menu_iuran_desk_bendahara,
                DestinasiIuran.route, Icons.Default.DateRange),
            MenuBeranda(R.string.menu_pembayaran, R.string.menu_pembayaran_desk,
                DestinasiPembayaran.route, Icons.Default.CheckCircle),
            MenuBeranda(R.string.menu_kategori, R.string.menu_kategori_desk,
                DestinasiKategori.route, Icons.Default.Menu),
            MenuBeranda(R.string.menu_pengeluaran, R.string.menu_pengeluaran_desk_bendahara,
                DestinasiPengeluaran.route, Icons.Default.ShoppingCart)
        )
    } else {
        listOf(
            MenuBeranda(R.string.menu_tagihan, R.string.menu_tagihan_desk,
                DestinasiPembayaran.route, Icons.Default.Notifications),
            MenuBeranda(R.string.menu_iuran, R.string.menu_iuran_desk_anggota,
                DestinasiIuran.route, Icons.Default.DateRange),
            MenuBeranda(R.string.menu_pengeluaran, R.string.menu_pengeluaran_desk_anggota,
                DestinasiPengeluaran.route, Icons.Default.ShoppingCart)
        )
    }