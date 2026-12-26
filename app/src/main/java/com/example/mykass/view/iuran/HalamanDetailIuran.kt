package com.example.mykass.view.iuran

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.uiicontroller.route.DestinasiDetailIuran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.DialogKonfirmasiHapus
import com.example.mykass.view.komponen.formatRupiah
import com.example.mykass.view.komponen.labelStatus
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.iuran.DetailIuranViewModel

@Composable
fun DetailIuranScreen(
    bisaKelola: Boolean,
    onKembali: () -> Unit,
    onUbah: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailIuranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    val snackbar = remember { SnackbarHostState() }
    var tampilDialogHapus by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(viewModel.pesan) {
        viewModel.pesan?.let {
            snackbar.showSnackbar(it)
            viewModel.pesanDibaca()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(DestinasiDetailIuran.judul, onKembali) },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { innerPadding ->
        when {
            state.sedangMemuat -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            state.iuran == null -> Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text(
                    text = state.pesanError ?: "Data tidak tersedia",
                    color = MaterialTheme.colorScheme.error
                )
                TextButton(onClick = viewModel::muat) { Text("Coba lagi") }
            }

            else -> {
                val lunas = state.tagihan.count { it.status == "lunas" }
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = state.iuran.nama,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = formatRupiah(state.iuran.nominal.toLong()),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "Jatuh tempo: ${state.iuran.jatuhTempo}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                    if (bisaKelola) {
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { onUbah(viewModel.idIuran) },
                                    modifier = Modifier.weight(1f)
                                ) { Text("Ubah") }
                                Button(
                                    onClick = { tampilDialogHapus = true },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.error
                                    ),
                                    modifier = Modifier.weight(1f)
                                ) { Text("Hapus") }
                            }
                        }
                    }
                    item {
                        Text(
                            text = if (bisaKelola) "Status Pembayaran ($lunas dari ${state.tagihan.size} lunas)"
                            else "Tagihan Saya",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (state.tagihan.isEmpty()) {
                        item { Text("Belum ada tagihan", style = MaterialTheme.typography.bodyMedium) }
                    } else {
                        items(state.tagihan, key = { it.idPembayaran }) { tagihan ->
                            BarisStatus(tagihan)
                        }
                    }
                }
            }
        }
    }

    if (tampilDialogHapus) {
        DialogKonfirmasiHapus(
            pesan = "Iuran \"${state.iuran?.nama ?: ""}\" beserta tagihannya akan dihapus.",
            onYa = {
                tampilDialogHapus = false
                viewModel.hapus(onBerhasil = onKembali)
            },
            onBatal = { tampilDialogHapus = false }
        )
    }
}

@Composable
private fun BarisStatus(tagihan: Pembayaran) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = tagihan.namaAnggota,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f)
            )
            Text(text = labelStatus(tagihan.status), style = MaterialTheme.typography.labelLarge)
        }
    }
}