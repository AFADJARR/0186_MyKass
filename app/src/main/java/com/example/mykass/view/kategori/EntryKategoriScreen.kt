package com.example.mykass.view.kategori

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.uiicontroller.route.DestinasiEntryKategori
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.kategori.EntryKategoriViewModel

@Composable
fun EntryKategoriScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryKategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(DestinasiEntryKategori.judul, onKembali) }
    ) { innerPadding ->
        FormKategori(
            nama = state.nama,
            onNamaChange = viewModel::ubahNama,
            pesanError = state.pesanError,
            sedangMenyimpan = state.sedangMenyimpan,
            teksTombol = "Simpan",
            onSimpan = { viewModel.simpan(onBerhasil = onKembali) },
            modifier = Modifier.padding(innerPadding)
        )
    }
}