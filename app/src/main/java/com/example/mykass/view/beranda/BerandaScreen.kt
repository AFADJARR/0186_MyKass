package com.example.mykass.view.beranda

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import com.example.mykass.modeldata.User
import com.example.mykass.view.komponen.formatRupiah
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.beranda.BerandaViewModel
import com.example.mykass.viewmodel.beranda.StatusRingkasan

@Composable
fun BerandaScreen(
    pengguna: User?,
    onMenuKlik: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.muatRingkasan() }

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Sapaan(pengguna = pengguna, onKeluar = viewModel::keluar) }
            item { KartuSaldo(status = viewModel.status, onCobaLagi = viewModel::muatRingkasan) }
            item {
                Text(
                    text = "Menu",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            items(daftarMenu(pengguna?.peran ?: "Anggota")) { menu ->
                KartuMenu(menu = menu, onKlik = onMenuKlik)
            }
        }
    }
}

@Composable
private fun Sapaan(pengguna: User?, onKeluar: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Halo, ${pengguna?.nama ?: ""}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = pengguna?.peran ?: "",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        TextButton(onClick = onKeluar) { Text("Keluar") }
    }
}

@Composable
private fun KartuSaldo(status: StatusRingkasan, onCobaLagi: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = "Saldo Kas", style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(8.dp))
            when (status) {
                is StatusRingkasan.Memuat -> CircularProgressIndicator()
                is StatusRingkasan.Sukses -> {
                    val data = status.ringkasan
                    Text(
                        text = formatRupiah(data.saldo.toLong()),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Pemasukan", style = MaterialTheme.typography.labelMedium)
                            Text(
                                formatRupiah(data.totalPemasukan.toLong()),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Pengeluaran", style = MaterialTheme.typography.labelMedium)
                            Text(
                                formatRupiah(data.totalPengeluaran.toLong()),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
                is StatusRingkasan.Gagal -> {
                    Text(text = status.pesan, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = onCobaLagi) { Text("Coba lagi") }
                }
            }
        }
    }
}

@Composable
private fun KartuMenu(menu: MenuBeranda, onKlik: (String) -> Unit) {
    Card(
        onClick = { onKlik(menu.route) },
        enabled = menu.tersedia,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = menu.judul,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (menu.tersedia) menu.deskripsi else "Segera hadir",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}