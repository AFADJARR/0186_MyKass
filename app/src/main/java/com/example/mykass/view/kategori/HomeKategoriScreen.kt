package com.example.mykass.view.kategori

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.R
import com.example.mykass.modeldata.KategoriPengeluaran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.DialogKonfirmasiHapus
import com.example.mykass.view.komponen.KotakCari
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.kategori.HomeKategoriViewModel
import com.example.mykass.viewmodel.kategori.StatusKategori

@Composable
fun HomeKategoriScreen(
    onKembali: () -> Unit,
    onTambah: () -> Unit,
    onUbah: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeKategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val snackbar = remember { SnackbarHostState() }
    var kategoriDihapus by remember { mutableStateOf<KategoriPengeluaran?>(null) }

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(viewModel.pesan) {
        viewModel.pesan?.let {
            snackbar.showSnackbar(it)
            viewModel.pesanDibaca()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(stringResource(R.string.kategori_judul), onKembali) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = stringResource(R.string.kategori_desc_tambah)
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(12.dp))
            KotakCari(
                nilai = viewModel.kataCari,
                onUbah = viewModel::ubahKataCari,
                petunjuk = stringResource(R.string.kategori_cari_petunjuk)
            )
            Spacer(Modifier.height(12.dp))

            when (val status = viewModel.status) {
                is StatusKategori.Memuat -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }

                is StatusKategori.Gagal -> Column {
                    Text(text = status.pesan, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = viewModel::muat) {
                        Text(stringResource(R.string.aksi_coba_lagi))
                    }
                }

                is StatusKategori.Sukses -> {
                    if (status.daftar.isEmpty()) {
                        Text(
                            text = stringResource(
                                if (viewModel.kataCari.isBlank()) R.string.kategori_kosong
                                else R.string.kategori_tidak_ditemukan
                            ),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 88.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(status.daftar, key = { it.idKategori }) { kategori ->
                                KartuKategori(
                                    kategori = kategori,
                                    onUbah = { onUbah(kategori.idKategori) },
                                    onHapus = { kategoriDihapus = kategori }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    kategoriDihapus?.let { kategori ->
        DialogKonfirmasiHapus(
            pesan = stringResource(R.string.kategori_hapus_pesan, kategori.nama),
            onYa = {
                viewModel.hapus(kategori)
                kategoriDihapus = null
            },
            onBatal = { kategoriDihapus = null }
        )
    }
}

@Composable
private fun KartuKategori(
    kategori: KategoriPengeluaran,
    onUbah: () -> Unit,
    onHapus: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.mykass_putih)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = kategori.nama,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onUbah) {
                Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.aksi_ubah))
            }
            IconButton(onClick = onHapus) {
                Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.aksi_hapus))
            }
        }
    }
}