package com.example.mykass.uiicontroller

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mykass.modeldata.User
import com.example.mykass.penyimpanan.TokenStorage
import com.example.mykass.uiicontroller.route.DestinasiBeranda
import com.example.mykass.uiicontroller.route.DestinasiEditKategori
import com.example.mykass.uiicontroller.route.DestinasiEntryKategori
import com.example.mykass.uiicontroller.route.DestinasiKategori
import com.example.mykass.uiicontroller.route.DestinasiLogin
import com.example.mykass.uiicontroller.route.DestinasiRegister
import com.example.mykass.view.auth.LoginScreen
import com.example.mykass.view.auth.RegisterScreen
import com.example.mykass.view.beranda.BerandaScreen
import com.example.mykass.view.kategori.EditKategoriScreen
import com.example.mykass.view.kategori.EntryKategoriScreen
import com.example.mykass.view.kategori.HomeKategoriScreen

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

    NavHost(
        navController = navController,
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
    }
}