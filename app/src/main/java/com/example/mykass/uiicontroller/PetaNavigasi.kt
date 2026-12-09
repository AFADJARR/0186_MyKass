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
@Composable
fun PetaNavigasi(
    tokenStorage: TokenStorage,
    penggunaAwal: User?,
    navController: NavHostController = rememberNavController()
) {
    val pengguna by tokenStorage.pengguna.collectAsState(initial = penggunaAwal)

    // Sesi berakhir (logout atau refresh token ditolak): kembali ke layar login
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
}