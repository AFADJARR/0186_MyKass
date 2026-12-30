package com.example.mykass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mykass.ui.theme.MyKassTheme
import com.example.mykass.uiicontroller.PetaNavigasi
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as MyKassApplication).container
        val penggunaAwal = runBlocking { container.tokenStorage.ambilPengguna() }

        setContent {
            MyKassTheme {
                PetaNavigasi(
                    tokenStorage = container.tokenStorage,
                    penggunaAwal = penggunaAwal
                )
            }
        }
    }
}