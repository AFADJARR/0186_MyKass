package com.example.mykass.view.iuran

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.R
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.iuran.EditIuranViewModel

@Composable
fun EditIuranScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditIuranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(stringResource(R.string.iuran_judul_ubah), onKembali) }
    ) { innerPadding ->
        if (state.sedangMemuat) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }
        } else {
            FormIuran(
                nama = state.nama,
                onNamaChange = viewModel::ubahNama,
                nominal = state.nominal,
                onNominalChange = viewModel::ubahNominal,
                jatuhTempo = state.jatuhTempo,
                onJatuhTempoChange = viewModel::ubahJatuhTempo,
                pesanError = state.pesanError,
                sedangMenyimpan = state.sedangMenyimpan,
                teksTombol = stringResource(R.string.aksi_simpan_perubahan),
                onSimpan = { viewModel.simpan(onBerhasil = onKembali) },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}