package com.example.mykass.view.iuran

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.uiicontroller.route.DestinasiEntryIuran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.iuran.EntryIuranViewModel

@Composable
fun EntryIuranScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryIuranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(DestinasiEntryIuran.judul, onKembali) }
    ) { innerPadding ->
        FormIuran(
            nama = state.nama,
            onNamaChange = viewModel::ubahNama,
            nominal = state.nominal,
            onNominalChange = viewModel::ubahNominal,
            jatuhTempo = state.jatuhTempo,
            onJatuhTempoChange = viewModel::ubahJatuhTempo,
            pesanError = state.pesanError,
            sedangMenyimpan = state.sedangMenyimpan,
            teksTombol = "Simpan",
            onSimpan = { viewModel.simpan(onBerhasil = onKembali) },
            modifier = Modifier.padding(innerPadding)
        )
    }
}