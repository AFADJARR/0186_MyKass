package com.example.mykass.view.pembayaran

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.uiicontroller.route.DestinasiDetailPembayaran
import com.example.mykass.view.komponen.AppBarMyKass
import com.example.mykass.view.komponen.DialogKonfirmasiHapus
import com.example.mykass.view.komponen.formatRupiah
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.pembayaran.DetailPembayaranViewModel

@Composable
fun DetailPembayaranScreen(
    peran: String?,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailPembayaranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    val bendahara = peran == "Bendahara"
    val snackbar = remember { SnackbarHostState() }
    var konfirmasiHapus by remember { mutableStateOf(false) }

    val pemilihGambar = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri -> if (uri != null) viewModel.unggah(uri) }

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(state.pesan) {
        state.pesan?.let {
            snackbar.showSnackbar(it)
            viewModel.pesanDibaca()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { AppBarMyKass(DestinasiDetailPembayaran.judul, onKembali) },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { innerPadding ->
        val data = state.data
        when {
            state.memuat -> Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }

            data == null -> Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
                Text(
                    text = state.galat ?: "Data tidak ditemukan",
                    color = MaterialTheme.colorScheme.error
                )
                TextButton(onClick = viewModel::muat) { Text("Coba lagi") }
            }

            else -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                InfoPembayaran(data)
                Spacer(Modifier.height(16.dp))

                Text("Bukti pembayaran", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(8.dp))
                if (state.gambar != null) {
                    Image(
                        bitmap = state.gambar,
                        contentDescription = "Bukti pembayaran",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxWidth().heightIn(max = 360.dp)
                    )
                } else {
                    Text(
                        text = if (data.bukti.isNullOrBlank()) "Belum ada bukti"
                        else "Bukti tidak dapat ditampilkan",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Spacer(Modifier.height(16.dp))

                if (state.memproses) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                } else if (bendahara) {
                    if (data.status == "menunggu") {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { viewModel.verifikasi(true) },
                                modifier = Modifier.weight(1f)
                            ) { Text("Terima") }
                            OutlinedButton(
                                onClick = { viewModel.verifikasi(false) },
                                modifier = Modifier.weight(1f)
                            ) { Text("Tolak") }
                        }
                    }
                    if (data.status == "belum") {
                        Button(
                            onClick = viewModel::catatTunai,
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Catat bayar tunai") }
                    }
                    if (data.status != "lunas") {
                        TextButton(
                            onClick = { konfirmasiHapus = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Hapus tagihan", color = MaterialTheme.colorScheme.error)
                        }
                    }
                } else {
                    when (data.status) {
                        "belum" -> Button(
                            onClick = { pemilihGambar.launch("image/*") },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Pilih dan unggah bukti") }

                        "menunggu" -> Text(
                            "Bukti sedang menunggu verifikasi Bendahara.",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        "lunas" -> Text(
                            "Pembayaran sudah lunas. Terima kasih!",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }

    if (konfirmasiHapus) {
        DialogKonfirmasiHapus(
            pesan = "Tagihan ini akan dihapus.",
            onYa = {
                konfirmasiHapus = false
                viewModel.hapus(onBerhasil = onKembali)
            },
            onBatal = { konfirmasiHapus = false }
        )
    }
}

@Composable
private fun InfoPembayaran(data: Pembayaran) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Baris("Anggota", data.namaAnggota)
            Baris("Iuran", data.namaIuran)
            Baris("Nominal", formatRupiah(data.nominal.toLong()))
            Baris("Jatuh tempo", data.jatuhTempo)
            Baris("Status", teksStatusBayar(data.status))
            if (!data.tanggalBayar.isNullOrBlank()) Baris("Tanggal bayar", data.tanggalBayar)
        }
    }
}

@Composable
private fun Baris(label: String, nilai: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text(nilai, style = MaterialTheme.typography.bodyMedium)
    }
}