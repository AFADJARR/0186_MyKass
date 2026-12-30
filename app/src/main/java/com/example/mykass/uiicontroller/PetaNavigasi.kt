package com.example.mykass.uiicontroller

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mykass.modeldata.User
import com.example.mykass.penyimpanan.TokenStorage
import com.example.mykass.uiicontroller.route.DestinasiAnggota
import com.example.mykass.uiicontroller.route.DestinasiBeranda
import com.example.mykass.uiicontroller.route.DestinasiDetailAnggota
import com.example.mykass.uiicontroller.route.DestinasiDetailIuran
import com.example.mykass.uiicontroller.route.DestinasiDetailPembayaran
import com.example.mykass.uiicontroller.route.DestinasiEditAnggota
import com.example.mykass.uiicontroller.route.DestinasiEditIuran
import com.example.mykass.uiicontroller.route.DestinasiEditKategori
import com.example.mykass.uiicontroller.route.DestinasiEditPengeluaran
import com.example.mykass.uiicontroller.route.DestinasiEntryAnggota
import com.example.mykass.uiicontroller.route.DestinasiEntryIuran
import com.example.mykass.uiicontroller.route.DestinasiEntryKategori
import com.example.mykass.uiicontroller.route.DestinasiEntryPengeluaran
import com.example.mykass.uiicontroller.route.DestinasiIuran
import com.example.mykass.uiicontroller.route.DestinasiKategori
import com.example.mykass.uiicontroller.route.DestinasiLogin
import com.example.mykass.uiicontroller.route.DestinasiPembayaran
import com.example.mykass.uiicontroller.route.DestinasiPengeluaran
import com.example.mykass.uiicontroller.route.DestinasiProfil
import com.example.mykass.uiicontroller.route.DestinasiRegister
import com.example.mykass.view.anggota.DetailAnggotaScreen
import com.example.mykass.view.anggota.EditAnggotaScreen
import com.example.mykass.view.anggota.EntryAnggotaScreen
import com.example.mykass.view.anggota.HomeAnggotaScreen
import com.example.mykass.view.auth.LoginScreen
import com.example.mykass.view.auth.RegisterScreen
import com.example.mykass.view.beranda.BerandaScreen
import com.example.mykass.view.iuran.DetailIuranScreen
import com.example.mykass.view.iuran.EditIuranScreen
import com.example.mykass.view.iuran.EntryIuranScreen
import com.example.mykass.view.iuran.HomeIuranScreen
import com.example.mykass.view.kategori.EditKategoriScreen
import com.example.mykass.view.kategori.EntryKategoriScreen
import com.example.mykass.view.kategori.HomeKategoriScreen
import com.example.mykass.view.komponen.BarNavigasiMyKass
import com.example.mykass.view.komponen.ruteUtama
import com.example.mykass.view.pembayaran.DetailPembayaranScreen
import com.example.mykass.view.pembayaran.HomePembayaranScreen
import com.example.mykass.view.pengeluaran.EditPengeluaranScreen
import com.example.mykass.view.pengeluaran.EntryPengeluaranScreen
import com.example.mykass.view.pengeluaran.HomePengeluaranScreen
import com.example.mykass.view.profil.ProfilScreen

@Composable
fun PetaNavigasi(
    tokenStorage: TokenStorage,
    penggunaAwal: User?,
    navController: NavHostController = rememberNavController()
) {
    val pengguna by tokenStorage.pengguna.collectAsState(initial = penggunaAwal)

    LaunchedEffect(pengguna) {
        if (pengguna == null) {
            val rute = navController.currentDestination?.route
            if (rute != null && rute != DestinasiLogin.route && rute != DestinasiRegister.route) {
                navController.navigate(DestinasiLogin.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
        }
    }

    val entriSaatIni by navController.currentBackStackEntryAsState()
    val ruteSaatIni = entriSaatIni?.destination?.route

    Scaffold(
        bottomBar = {
            if (pengguna != null && ruteSaatIni in ruteUtama) {
                BarNavigasiMyKass(
                    bendahara = pengguna?.peran == "Bendahara",
                    ruteSaatIni = ruteSaatIni,
                    onPilih = { rute ->
                        navController.navigate(rute) {
                            popUpTo(DestinasiBeranda.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()),
            startDestination = if (penggunaAwal != null) DestinasiBeranda.route else DestinasiLogin.route
        ) {
            composable(DestinasiLogin.route) {
                LoginScreen(
                    onBerhasil = {
                        navController.navigate(DestinasiBeranda.route) {
                            popUpTo(DestinasiLogin.route) { inclusive = true }
                        }
                    },
                    onKeRegister = { navController.navigate(DestinasiRegister.route) }
                )
            }
            composable(DestinasiRegister.route) {
                RegisterScreen(
                    onBerhasil = {
                        navController.navigate(DestinasiBeranda.route) {
                            popUpTo(DestinasiLogin.route) { inclusive = true }
                        }
                    },
                    onKeLogin = { navController.popBackStack() }
                )
            }
            composable(DestinasiBeranda.route) {
                BerandaScreen(
                    pengguna = pengguna,
                    onMenuKlik = { navController.navigate(it) }
                )
            }
            composable(DestinasiProfil.route) {
                ProfilScreen(pengguna = pengguna)
            }
            composable(DestinasiKategori.route) {
                HomeKategoriScreen(
                    onKembali = { navController.popBackStack() },
                    onTambah = { navController.navigate(DestinasiEntryKategori.route) },
                    onUbah = { id -> navController.navigate("${DestinasiEditKategori.route}/$id") }
                )
            }
            composable(DestinasiEntryKategori.route) {
                EntryKategoriScreen(onKembali = { navController.popBackStack() })
            }
            composable(
                route = DestinasiEditKategori.routeWithArgs,
                arguments = listOf(navArgument(DestinasiEditKategori.argId) { type = NavType.IntType })
            ) {
                EditKategoriScreen(onKembali = { navController.popBackStack() })
            }
            composable(DestinasiAnggota.route) {
                HomeAnggotaScreen(
                    onKembali = { navController.popBackStack() },
                    onTambah = { navController.navigate(DestinasiEntryAnggota.route) },
                    onDetail = { id -> navController.navigate("${DestinasiDetailAnggota.route}/$id") }
                )
            }
            composable(DestinasiEntryAnggota.route) {
                EntryAnggotaScreen(onKembali = { navController.popBackStack() })
            }
            composable(
                route = DestinasiDetailAnggota.routeWithArgs,
                arguments = listOf(navArgument(DestinasiDetailAnggota.argId) { type = NavType.IntType })
            ) {
                DetailAnggotaScreen(
                    onKembali = { navController.popBackStack() },
                    onUbah = { id -> navController.navigate("${DestinasiEditAnggota.route}/$id") }
                )
            }
            composable(
                route = DestinasiEditAnggota.routeWithArgs,
                arguments = listOf(navArgument(DestinasiEditAnggota.argId) { type = NavType.IntType })
            ) {
                EditAnggotaScreen(onKembali = { navController.popBackStack() })
            }
            composable(DestinasiIuran.route) {
                HomeIuranScreen(
                    bisaKelola = pengguna?.peran == "Bendahara",
                    onKembali = { navController.popBackStack() },
                    onTambah = { navController.navigate(DestinasiEntryIuran.route) },
                    onDetail = { id -> navController.navigate("${DestinasiDetailIuran.route}/$id") }
                )
            }
            composable(DestinasiEntryIuran.route) {
                EntryIuranScreen(onKembali = { navController.popBackStack() })
            }
            composable(
                route = DestinasiDetailIuran.routeWithArgs,
                arguments = listOf(navArgument(DestinasiDetailIuran.argId) { type = NavType.IntType })
            ) {
                DetailIuranScreen(
                    bisaKelola = pengguna?.peran == "Bendahara",
                    onKembali = { navController.popBackStack() },
                    onUbah = { id -> navController.navigate("${DestinasiEditIuran.route}/$id") }
                )
            }
            composable(
                route = DestinasiEditIuran.routeWithArgs,
                arguments = listOf(navArgument(DestinasiEditIuran.argId) { type = NavType.IntType })
            ) {
                EditIuranScreen(onKembali = { navController.popBackStack() })
            }
            composable(DestinasiPengeluaran.route) {
                HomePengeluaranScreen(
                    bisaKelola = pengguna?.peran == "Bendahara",
                    onKembali = { navController.popBackStack() },
                    onTambah = { navController.navigate(DestinasiEntryPengeluaran.route) },
                    onUbah = { id -> navController.navigate("${DestinasiEditPengeluaran.route}/$id") }
                )
            }
            composable(DestinasiEntryPengeluaran.route) {
                EntryPengeluaranScreen(onKembali = { navController.popBackStack() })
            }
            composable(
                route = DestinasiEditPengeluaran.routeWithArgs,
                arguments = listOf(navArgument(DestinasiEditPengeluaran.argId) { type = NavType.IntType })
            ) {
                EditPengeluaranScreen(onKembali = { navController.popBackStack() })
            }
            composable(DestinasiPembayaran.route) {
                val bendahara = pengguna?.peran == "Bendahara"
                HomePembayaranScreen(
                    tampilkanAnggota = bendahara,
                    onKembali = { navController.popBackStack() },
                    onDetail = { id -> navController.navigate("${DestinasiDetailPembayaran.route}/$id") }
                )
            }
            composable(
                route = DestinasiDetailPembayaran.routeWithArgs,
                arguments = listOf(navArgument(DestinasiDetailPembayaran.argId) { type = NavType.IntType })
            ) {
                DetailPembayaranScreen(
                    peran = pengguna?.peran,
                    onKembali = { navController.popBackStack() }
                )
            }
        }
    }
}