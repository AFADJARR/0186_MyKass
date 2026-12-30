package com.example.mykass.view.anggota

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
import com.example.mykass.viewmodel.anggota.EntryAnggotaViewModel

@Composable
fun EntryAnggotaScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryAnggotaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(stringResource(R.string.anggota_judul_tambah), onKembali) }
    ) { innerPadding ->
        FormAnggota(
            nama = state.nama,
            onNamaChange = viewModel::ubahNama,
            email = state.email,
            onEmailChange = viewModel::ubahEmail,
            password = state.password,
            onPasswordChange = viewModel::ubahPassword,
            peran = state.peran,
            onPeranChange = viewModel::ubahPeran,
            pesanError = state.pesanError,
            sedangMenyimpan = state.sedangMenyimpan,
            teksTombol = stringResource(R.string.aksi_simpan),
            onSimpan = { viewModel.simpan(onBerhasil = onKembali) },
            modifier = Modifier.padding(innerPadding)
        )
    }
}