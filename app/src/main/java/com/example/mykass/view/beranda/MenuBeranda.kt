package com.example.mykass.view.beranda

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.mykass.R
import com.example.mykass.uiicontroller.route.DestinasiAnggota
import com.example.mykass.uiicontroller.route.DestinasiKategori

data class MenuBeranda(
    @StringRes val judul: Int,
    @StringRes val deskripsi: Int,
    val route: String,
    val ikon: ImageVector
)

// Menu utama (Iuran, Pembayaran/Tagihan, Pengeluaran) sudah ada di bottom bar.
// Di Beranda hanya menu khusus Bendahara yang tidak ada di bottom bar.
fun daftarMenu(peran: String): List<MenuBeranda> =
    if (peran == "Bendahara") {
        listOf(
            MenuBeranda(R.string.menu_anggota, R.string.menu_anggota_desk,
                DestinasiAnggota.route, Icons.Default.Person),
            MenuBeranda(R.string.menu_kategori, R.string.menu_kategori_desk,
                DestinasiKategori.route, Icons.Default.Menu)
        )
    } else {
        emptyList()
    }