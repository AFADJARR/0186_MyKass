package com.example.mykass.view.pembayaran

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.R
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.KotakCari
import com.example.mykass.view.komponen.formatRupiah
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.pembayaran.HomePembayaranViewModel
import com.example.mykass.viewmodel.pembayaran.StatusPembayaran

@Composable
fun teksStatusBayar(status: String): String = when (status) {
    "belum" -> stringResource(R.string.status_belum)
    "menunggu" -> stringResource(R.string.status_menunggu)
    "lunas" -> stringResource(R.string.status_lunas)
    else -> status
}

@Composable
fun LabelStatusBayar(status: String, modifier: Modifier = Modifier) {
    val warna = when (status) {
        "lunas" -> colorResource(R.color.mykass_hijau)
        "menunggu" -> colorResource(R.color.mykass_biru)
        else -> colorResource(R.color.mykass_merah)
    }
    Box(
        modifier = modifier
            .background(warna.copy(alpha = 0.15f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 3.dp)
    ) {
        Text(
            text = teksStatusBayar(status),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = warna
        )
    }
}

@Composable
fun HomePembayaranScreen(
    tampilkanAnggota: Boolean,
    onKembali: () -> Unit,
    onDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomePembayaranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.muat() }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            AppBarMyKass(
                stringResource(
                    if (tampilkanAnggota) R.string.pembayaran_judul_bendahara
                    else R.string.pembayaran_judul_anggota
                ),
                onKembali
            )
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
                petunjuk = stringResource(
                    if (tampilkanAnggota) R.string.pembayaran_cari_anggota
                    else R.string.pembayaran_cari_iuran
                )
            )
            Spacer(Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                listOf(
                    "" to R.string.filter_semua,
                    "belum" to R.string.filter_belum,
                    "menunggu" to R.string.filter_menunggu,
                    "lunas" to R.string.filter_lunas
                ).forEach { (nilai, label) ->
                    FilterChip(
                        selected = viewModel.filterStatus == nilai,
                        onClick = { viewModel.ubahFilter(nilai) },
                        label = { Text(stringResource(label)) }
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
                    TextButton(onClick = viewModel::muat) {
                        Text(stringResource(R.string.aksi_coba_lagi))
                    }
                }

                is StatusPembayaran.Sukses -> {
                    if (status.daftar.isEmpty()) {
                        Text(
                            text = stringResource(R.string.pembayaran_kosong),
                            style = MaterialTheme.typography.bodyMedium
                        )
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
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.mykass_putih)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (tampilkanAnggota) data.namaAnggota else data.namaIuran,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                LabelStatusBayar(data.status)
            }
            if (tampilkanAnggota) {
                Text(text = data.namaIuran, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = stringResource(
                    R.string.pembayaran_nominal_tempo,
                    formatRupiah(data.nominal.toLong()),
                    data.jatuhTempo ?: stringResource(R.string.tempo_kosong)
                ),
                style = MaterialTheme.typography.bodySmall,
                color = colorResource(R.color.mykass_teks_samar)
            )
        }
    }
}