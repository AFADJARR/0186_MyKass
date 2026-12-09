package com.example.mykass.view.anggota

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.modeldata.User
import com.example.mykass.uiicontroller.route.DestinasiAnggota
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.KotakCari
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.anggota.HomeAnggotaViewModel
import com.example.mykass.viewmodel.anggota.StatusAnggota

@Composable
fun HomeAnggotaScreen(
    onKembali: () -> Unit,
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeAnggotaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.muat() }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(DestinasiAnggota.judul, onKembali) },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Icon(Icons.Default.Add, contentDescription = "Tambah anggota")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            KotakCari(
                nilai = viewModel.kataCari,
                onUbah = viewModel::ubahKataCari,
                petunjuk = "Cari nama atau email"
            )
            Spacer(Modifier.height(12.dp))

            when (val status = viewModel.status) {
                is StatusAnggota.Memuat -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }

                is StatusAnggota.Gagal -> Column {
                    Text(text = status.pesan, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = viewModel::muat) { Text("Coba lagi") }
                }

                is StatusAnggota.Sukses -> {
                    if (status.daftar.isEmpty()) {
                        Text(
                            text = if (viewModel.kataCari.isBlank()) "Belum ada anggota"
                            else "Anggota tidak ditemukan",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 88.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(status.daftar, key = { it.idUsers }) { anggota ->
                                KartuAnggota(anggota = anggota, onKlik = { onDetail(anggota.idUsers) })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuAnggota(anggota: User, onKlik: () -> Unit) {
    Card(onClick = onKlik, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = anggota.nama, style = MaterialTheme.typography.titleMedium)
            Text(text = anggota.email, style = MaterialTheme.typography.bodySmall)
        }
    }
}