package com.example.mykass.view.anggota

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.DialogKonfirmasiHapus
import com.example.mykass.view.komponen.formatRupiah
import com.example.mykass.view.pembayaran.LabelStatusBayar
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.anggota.DetailAnggotaViewModel

@Composable
fun DetailAnggotaScreen(
    onKembali: () -> Unit,
    onUbah: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailAnggotaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    val snackbar = remember { SnackbarHostState() }
    var tampilDialogHapus by remember { mutableStateOf(false) }

    // Dimuat ulang setiap kali halaman tampil, termasuk setelah kembali dari layar ubah
    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(viewModel.pesan) {
        viewModel.pesan?.let {
            snackbar.showSnackbar(it)
            viewModel.pesanDibaca()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(stringResource(R.string.anggota_judul_detail), onKembali) },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { innerPadding ->
        when {
            state.sedangMemuat -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            state.anggota == null -> Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text(
                    text = state.pesanError ?: stringResource(R.string.data_tidak_tersedia),
                    color = MaterialTheme.colorScheme.error
                )
                TextButton(onClick = viewModel::muat) {
                    Text(stringResource(R.string.aksi_coba_lagi))
                }
            }

            else -> LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = colorResource(R.color.mykass_putih)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = state.anggota.nama,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = state.anggota.email,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = state.anggota.peran,
                                style = MaterialTheme.typography.bodySmall,
                                color = colorResource(R.color.mykass_teks_samar)
                            )
                        }
                    }
                }
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onUbah(viewModel.idAnggota) },
                            shape = MaterialTheme.shapes.medium,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) { Text(stringResource(R.string.aksi_ubah)) }
                        Button(
                            onClick = { tampilDialogHapus = true },
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) { Text(stringResource(R.string.aksi_hapus)) }
                    }
                }
                item {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.anggota_riwayat),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (state.tagihan.isEmpty()) {
                    item {
                        Text(
                            stringResource(R.string.tagihan_kosong),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                } else {
                    items(state.tagihan, key = { it.idPembayaran }) { tagihan ->
                        BarisTagihan(tagihan)
                    }
                }
            }
        }
    }

    if (tampilDialogHapus) {
        DialogKonfirmasiHapus(
            pesan = stringResource(R.string.anggota_hapus_pesan, state.anggota?.nama ?: ""),
            onYa = {
                tampilDialogHapus = false
                viewModel.hapus(onBerhasil = onKembali)
            },
            onBatal = { tampilDialogHapus = false }
        )
    }
}

@Composable
private fun BarisTagihan(tagihan: Pembayaran) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.mykass_putih)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = tagihan.namaIuran, style = MaterialTheme.typography.titleSmall)
                Text(
                    text = formatRupiah(tagihan.nominal.toLong()),
                    style = MaterialTheme.typography.bodySmall,
                    color = colorResource(R.color.mykass_teks_samar)
                )
            }
            LabelStatusBayar(tagihan.status)
        }
    }
}