package com.example.mykass.view.beranda

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.R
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
    // Dimuat ulang setiap kali Beranda tampil, supaya saldo selalu terbaru
    LaunchedEffect(Unit) { viewModel.muatRingkasan() }

    val status = viewModel.status
    val bendahara = pengguna?.peran == "Bendahara"

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
                .verticalScroll(rememberScrollState())
        ) {
            KepalaBeranda(
                pengguna = pengguna,
                status = status,
                onKeluar = viewModel::keluar,
                onCobaLagi = viewModel::muatRingkasan
            )

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (status is StatusRingkasan.Sukses) {
                    val r = status.ringkasan

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        KartuArus(
                            label = stringResource(R.string.beranda_pemasukan),
                            nilai = formatRupiah(r.totalPemasukan.toLong()),
                            ikon = Icons.Default.KeyboardArrowUp,
                            warna = colorResource(R.color.mykass_hijau),
                            modifier = Modifier.weight(1f)
                        )
                        KartuArus(
                            label = stringResource(R.string.beranda_pengeluaran),
                            nilai = formatRupiah(r.totalPengeluaran.toLong()),
                            ikon = Icons.Default.KeyboardArrowDown,
                            warna = colorResource(R.color.mykass_merah),
                            modifier = Modifier.weight(1f)
                        )
                    }

                    // REQ-39: ringkasan sesuai peran
                    KartuRingkasanPeran(
                        judul = stringResource(
                            if (bendahara) R.string.beranda_menunggu else R.string.beranda_tagihan_belum
                        ),
                        isi = when {
                            bendahara && r.menungguVerifikasi == 0 ->
                                stringResource(R.string.beranda_menunggu_kosong)
                            bendahara ->
                                stringResource(R.string.beranda_menunggu_isi, r.menungguVerifikasi)
                            r.tagihanBelumLunas == 0 ->
                                stringResource(R.string.beranda_tagihan_lunas_semua)
                            else -> stringResource(
                                R.string.beranda_tagihan_isi,
                                r.tagihanBelumLunas,
                                formatRupiah(r.totalTagihanBelumLunas.toLong())
                            )
                        },
                        warna = if (bendahara || r.tagihanBelumLunas > 0)
                            colorResource(R.color.mykass_emas) else colorResource(R.color.mykass_hijau)
                    )
                }

                val menu = daftarMenu(pengguna?.peran ?: "Anggota")
                if (menu.isNotEmpty()) {
                    Text(
                        text = stringResource(R.string.beranda_menu),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    menu.forEach { item ->
                        KartuMenu(menu = item, onKlik = onMenuKlik)
                    }
                }
            }
        }
    }
}

@Composable
private fun KepalaBeranda(
    pengguna: User?,
    status: StatusRingkasan,
    onKeluar: () -> Unit,
    onCobaLagi: () -> Unit
) {
    val emas = colorResource(R.color.mykass_emas)
    val putih = colorResource(R.color.mykass_putih)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                colorResource(R.color.mykass_navy),
                RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
            )
            .statusBarsPadding()
            .padding(start = 20.dp, end = 12.dp, top = 12.dp, bottom = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = stringResource(R.string.beranda_halo, pengguna?.nama ?: ""),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = putih
                )
                Text(
                    text = pengguna?.peran ?: "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = emas
                )
            }
            TextButton(onClick = onKeluar) {
                Text(stringResource(R.string.beranda_keluar), color = emas)
            }
        }

        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 8.dp),
            colors = CardDefaults.cardColors(containerColor = colorResource(R.color.mykass_biru))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = stringResource(R.string.beranda_total_saldo),
                    style = MaterialTheme.typography.labelLarge,
                    color = colorResource(R.color.mykass_lavender)
                )
                Spacer(Modifier.height(8.dp))
                when (status) {
                    is StatusRingkasan.Memuat -> CircularProgressIndicator(color = emas)
                    is StatusRingkasan.Sukses -> Text(
                        text = formatRupiah(status.ringkasan.saldo.toLong()),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = emas
                    )
                    is StatusRingkasan.Gagal -> {
                        Text(text = status.pesan, color = putih)
                        TextButton(onClick = onCobaLagi) {
                            Text(stringResource(R.string.aksi_coba_lagi), color = emas)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuArus(
    label: String,
    nilai: String,
    ikon: ImageVector,
    warna: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.mykass_putih)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(warna, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(ikon, contentDescription = null, tint = colorResource(R.color.mykass_putih))
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = colorResource(R.color.mykass_teks_samar)
                )
                Text(
                    text = nilai,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun KartuRingkasanPeran(judul: String, isi: String, warna: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.mykass_putih)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(warna, CircleShape)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = judul,
                    style = MaterialTheme.typography.labelMedium,
                    color = colorResource(R.color.mykass_teks_samar)
                )
                Text(
                    text = isi,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun KartuMenu(menu: MenuBeranda, onKlik: (String) -> Unit) {
    Card(
        onClick = { onKlik(menu.route) },
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.mykass_putih)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(colorResource(R.color.mykass_lavender), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    menu.ikon,
                    contentDescription = null,
                    tint = colorResource(R.color.mykass_navy)
                )
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(menu.judul),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = stringResource(menu.deskripsi),
                    style = MaterialTheme.typography.bodySmall,
                    color = colorResource(R.color.mykass_teks_samar)
                )
            }
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = colorResource(R.color.mykass_teks_samar)
            )
        }
    }
}