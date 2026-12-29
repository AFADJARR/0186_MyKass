package com.example.mykass.view.pembayaran

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.KotakCari
import com.example.mykass.view.komponen.formatRupiah
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.pembayaran.HomePembayaranViewModel
import com.example.mykass.viewmodel.pembayaran.StatusPembayaran

fun teksStatusBayar(status: String): String = when (status) {
    "belum" -> "Belum bayar"
    "menunggu" -> "Menunggu verifikasi"
    "lunas" -> "Lunas"
    else -> status
}

@Composable
fun HomePembayaranScreen(
    judul: String,
    tampilkanAnggota: Boolean,
    onKembali: () -> Unit,
    onDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomePembayaranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.muat() }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(judul, onKembali) }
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
                petunjuk = if (tampilkanAnggota) "Cari anggota atau iuran" else "Cari iuran"
            )
            Spacer(Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                listOf(
                    "" to "Semua",
                    "belum" to "Belum",
                    "menunggu" to "Menunggu",
                    "lunas" to "Lunas"
                ).forEach { (nilai, label) ->
                    FilterChip(
                        selected = viewModel.filterStatus == nilai,
                        onClick = { viewModel.ubahFilter(nilai) },
                        label = { Text(label) }
                    )
                }
            }
            Spacer(Modifier.height(12.dp))

            when (val status = viewModel.status) {
                is StatusPembayaran.Memuat -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }

                is StatusPembayaran.Gagal -> Column {
                    Text(text = status.pesan, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = viewModel::muat) { Text("Coba lagi") }
                }

                is StatusPembayaran.Sukses -> {
                    if (status.daftar.isEmpty()) {
                        Text("Tidak ada data pembayaran", style = MaterialTheme.typography.bodyMedium)
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(status.daftar, key = { it.idPembayaran }) { data ->
                                KartuPembayaran(
                                    data = data,
                                    tampilkanAnggota = tampilkanAnggota,
                                    onClick = { onDetail(data.idPembayaran) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuPembayaran(
    data: Pembayaran,
    tampilkanAnggota: Boolean,
    onClick: () -> Unit
) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (tampilkanAnggota) data.namaAnggota else data.namaIuran,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            if (tampilkanAnggota) {
                Text(text = data.namaIuran, style = MaterialTheme.typography.bodyMedium)
            }
            Text(
                text = "${formatRupiah(data.nominal.toLong())} · jatuh tempo ${data.jatuhTempo}",
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = teksStatusBayar(data.status),
                style = MaterialTheme.typography.labelLarge,
                color = when (data.status) {
                    "lunas" -> MaterialTheme.colorScheme.primary
                    "menunggu" -> MaterialTheme.colorScheme.tertiary
                    else -> MaterialTheme.colorScheme.error
                }
            )
        }
    }
}