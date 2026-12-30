package com.example.mykass.view.iuran

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.R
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
        topBar = { AppBarMyKass(stringResource(R.string.iuran_judul_tambah), onKembali) }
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
            teksTombol = stringResource(R.string.aksi_simpan),
            onSimpan = { viewModel.simpan(onBerhasil = onKembali) },
            modifier = Modifier.padding(innerPadding)
        )
    }
}