package com.example.mykass.view.iuran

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
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.R
import com.example.mykass.modeldata.Iuran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.KotakCari
import com.example.mykass.view.komponen.formatRupiah
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.iuran.HomeIuranViewModel
import com.example.mykass.viewmodel.iuran.StatusIuran

@Composable
fun HomeIuranScreen(
    bisaKelola: Boolean,
    onKembali: () -> Unit,
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeIuranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.muat() }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(stringResource(R.string.iuran_judul), onKembali) },
        floatingActionButton = {
            if (bisaKelola) {
                FloatingActionButton(onClick = onTambah) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = stringResource(R.string.iuran_desc_tambah)
                    )
                }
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
                petunjuk = stringResource(R.string.iuran_cari_petunjuk)
            )
            Spacer(Modifier.height(12.dp))

            when (val status = viewModel.status) {
                is StatusIuran.Memuat -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }

                is StatusIuran.Gagal -> Column {
                    Text(text = status.pesan, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = viewModel::muat) {
                        Text(stringResource(R.string.aksi_coba_lagi))
                    }
                }

                is StatusIuran.Sukses -> {
                    if (status.daftar.isEmpty()) {
                        Text(
                            text = stringResource(
                                if (viewModel.kataCari.isBlank()) R.string.iuran_kosong
                                else R.string.iuran_tidak_ditemukan
                            ),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 88.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(status.daftar, key = { it.idIuran }) { iuran ->
                                KartuIuran(iuran = iuran, onKlik = { onDetail(iuran.idIuran) })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuIuran(iuran: Iuran, onKlik: () -> Unit) {
    Card(
        onClick = onKlik,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.mykass_putih)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = iuran.nama,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = formatRupiah(iuran.nominal.toLong()),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = iuran.jatuhTempo?.let { stringResource(R.string.iuran_jatuh_tempo, it) }
                    ?: stringResource(R.string.iuran_tanpa_tempo),
                style = MaterialTheme.typography.bodySmall,
                color = colorResource(R.color.mykass_teks_samar)
            )
            Text(
                text = stringResource(
                    R.string.iuran_progres,
                    iuran.jumlahLunas,
                    iuran.totalTagihan
                ),
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = colorResource(R.color.mykass_hijau)
            )
        }
    }
}