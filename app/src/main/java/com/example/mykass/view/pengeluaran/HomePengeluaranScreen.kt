package com.example.mykass.view.pengeluaran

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.modeldata.Pengeluaran
import com.example.mykass.uiicontroller.route.DestinasiPengeluaran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.DialogKonfirmasiHapus
import com.example.mykass.view.komponen.KotakCari
import com.example.mykass.view.komponen.formatRupiah
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.pengeluaran.HomePengeluaranViewModel
import com.example.mykass.viewmodel.pengeluaran.StatusPengeluaran

@Composable
fun HomePengeluaranScreen(
    bisaKelola: Boolean,
    onKembali: () -> Unit,
    onTambah: () -> Unit,
    onUbah: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomePengeluaranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val snackbar = remember { SnackbarHostState() }
    var dihapus by remember { mutableStateOf<Pengeluaran?>(null) }

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(viewModel.pesan) {
        viewModel.pesan?.let {
            snackbar.showSnackbar(it)
            viewModel.pesanDibaca()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(DestinasiPengeluaran.judul, onKembali) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            if (bisaKelola) {
                FloatingActionButton(onClick = onTambah) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah pengeluaran")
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
            KotakCari(
                nilai = viewModel.kataCari,
                onUbah = viewModel::ubahKataCari,
                petunjuk = "Cari judul atau catatan"
            )
            Spacer(Modifier.height(12.dp))

            when (val status = viewModel.status) {
                is StatusPengeluaran.Memuat -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }

                is StatusPengeluaran.Gagal -> Column {
                    Text(text = status.pesan, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = viewModel::muat) { Text("Coba lagi") }
                }

                is StatusPengeluaran.Sukses -> {
                    if (status.daftar.isEmpty()) {
                        Text(
                            text = if (viewModel.kataCari.isBlank()) "Belum ada pengeluaran"
                            else "Pengeluaran tidak ditemukan",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 88.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(status.daftar, key = { it.idPengeluaran }) { data ->
                                KartuPengeluaran(
                                    data = data,
                                    bisaKelola = bisaKelola,
                                    onUbah = { onUbah(data.idPengeluaran) },
                                    onHapus = { dihapus = data }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    dihapus?.let { data ->
        DialogKonfirmasiHapus(
            pesan = "Pengeluaran \"${data.judul}\" akan dihapus.",
            onYa = {
                viewModel.hapus(data)
                dihapus = null
            },
            onBatal = { dihapus = null }
        )
    }
}

@Composable
private fun KartuPengeluaran(
    data: Pengeluaran,
    bisaKelola: Boolean,
    onUbah: () -> Unit,
    onHapus: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 4.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = data.judul,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = formatRupiah(data.jumlah.toLong()),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "${data.namaKategori} · ${data.tanggal}",
                    style = MaterialTheme.typography.bodySmall
                )
                if (!data.catatan.isNullOrBlank()) {
                    Text(text = data.catatan, style = MaterialTheme.typography.bodySmall)
                }
            }
            if (bisaKelola) {
                IconButton(onClick = onUbah) {
                    Icon(Icons.Default.Edit, contentDescription = "Ubah")
                }
                IconButton(onClick = onHapus) {
                    Icon(Icons.Default.Delete, contentDescription = "Hapus")
                }
            }
        }
    }
}