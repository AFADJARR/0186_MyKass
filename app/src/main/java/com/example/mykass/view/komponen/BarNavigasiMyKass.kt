package com.example.mykass.view.komponen

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import com.example.mykass.R
import com.example.mykass.uiicontroller.route.DestinasiBeranda
import com.example.mykass.uiicontroller.route.DestinasiIuran
import com.example.mykass.uiicontroller.route.DestinasiPembayaran
import com.example.mykass.uiicontroller.route.DestinasiPengeluaran
import com.example.mykass.uiicontroller.route.DestinasiProfil
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp

private data class ItemNavigasi(
    val route: String,
    @StringRes val label: Int,
    val ikon: ImageVector
)

val ruteUtama = setOf(
    DestinasiBeranda.route,
    DestinasiIuran.route,
    DestinasiPembayaran.route,
    DestinasiPengeluaran.route,
    DestinasiProfil.route
)

private fun daftarItem(bendahara: Boolean) = listOf(
    ItemNavigasi(DestinasiBeranda.route, R.string.nav_beranda, Icons.Default.Home),
    ItemNavigasi(DestinasiIuran.route, R.string.menu_iuran, Icons.Default.DateRange),
    if (bendahara)
        ItemNavigasi(DestinasiPembayaran.route, R.string.menu_pembayaran, Icons.Default.CheckCircle)
    else
        ItemNavigasi(DestinasiPembayaran.route, R.string.menu_tagihan, Icons.Default.Notifications),
    ItemNavigasi(DestinasiPengeluaran.route, R.string.menu_pengeluaran, Icons.Default.ShoppingCart),
    ItemNavigasi(DestinasiProfil.route, R.string.nav_profil, Icons.Default.Person)
)

@Composable
fun BarNavigasiMyKass(
    bendahara: Boolean,
    ruteSaatIni: String?,
    onPilih: (String) -> Unit
) {
    NavigationBar(containerColor = colorResource(R.color.mykass_navy)) {
        daftarItem(bendahara).forEach { item ->
            NavigationBarItem(
                selected = ruteSaatIni == item.route,
                onClick = { onPilih(item.route) },
                icon = { Icon(item.ikon, contentDescription = null) },
                label = {
                    Text(
                        text = stringResource(item.label),
                        fontSize = 10.sp,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Clip
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = colorResource(R.color.mykass_navy),
                    selectedTextColor = colorResource(R.color.mykass_emas),
                    indicatorColor = colorResource(R.color.mykass_emas),
                    unselectedIconColor = colorResource(R.color.mykass_lavender),
                    unselectedTextColor = colorResource(R.color.mykass_lavender)
                )
            )
        }
    }
}