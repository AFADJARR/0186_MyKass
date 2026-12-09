package com.example.mykass.view.anggota

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.uiicontroller.route.DestinasiEntryAnggota
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.anggota.EntryAnggotaViewModel

@Composable
fun EntryAnggotaScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryAnggotaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    }
