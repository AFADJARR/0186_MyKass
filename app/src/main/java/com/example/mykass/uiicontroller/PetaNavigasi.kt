package com.example.mykass.uiicontroller

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mykass.modeldata.User
import com.example.mykass.penyimpanan.TokenStorage
import com.example.mykass.uiicontroller.route.DestinasiBeranda
import com.example.mykass.uiicontroller.route.DestinasiLogin
import com.example.mykass.uiicontroller.route.DestinasiRegister
import com.example.mykass.view.auth.LoginScreen
import com.example.mykass.view.auth.RegisterScreen
import com.example.mykass.view.beranda.BerandaScreen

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
    }
}