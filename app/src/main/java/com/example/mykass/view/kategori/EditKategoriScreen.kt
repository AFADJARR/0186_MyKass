package com.example.mykass.view.kategori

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
import com.example.mykass.viewmodel.kategori.EditKategoriViewModel

@Composable
fun EditKategoriScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditKategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(stringResource(R.string.kategori_judul_ubah), onKembali) }
    ) { innerPadding ->
        if (state.sedangMemuat) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }
        } else {
            FormKategori(
                nama = state.nama,
                onNamaChange = viewModel::ubahNama,
                pesanError = state.pesanError,
                sedangMenyimpan = state.sedangMenyimpan,
                teksTombol = stringResource(R.string.aksi_simpan_perubahan),
                onSimpan = { viewModel.simpan(onBerhasil = onKembali) },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}