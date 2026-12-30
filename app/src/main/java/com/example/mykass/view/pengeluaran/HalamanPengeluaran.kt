package com.example.mykass.view.pengeluaran

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.mykass.R
import com.example.mykass.view.komponen.KolomTanggal
import com.example.mykass.viewmodel.pengeluaran.UIStateFormPengeluaran

@Composable
fun FormPengeluaran(
    state: UIStateFormPengeluaran,
    onJudul: (String) -> Unit,
    onJumlah: (String) -> Unit,
    onTanggal: (String) -> Unit,
    onKategori: (Int) -> Unit,
    onCatatan: (String) -> Unit,
    teksTombol: String,
    onSimpan: () -> Unit,
    modifier: Modifier = Modifier
) {
    var menuTerbuka by remember { mutableStateOf(false) }
    val namaKategori = state.daftarKategori
        .firstOrNull { it.idKategori == state.idKategori }?.nama ?: ""

    Column(
        modifier = modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        OutlinedTextField(
            value = state.judul,
            onValueChange = onJudul,
            label = { Text(stringResource(R.string.pengeluaran_label_judul)) },
            singleLine = true,
            enabled = !state.sedangMenyimpan,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = state.jumlah,
            onValueChange = onJumlah,
            label = { Text(stringResource(R.string.label_jumlah)) },
            singleLine = true,
            enabled = !state.sedangMenyimpan,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        KolomTanggal(
            label = stringResource(R.string.label_tanggal),
            nilai = state.tanggal,
            onPilih = onTanggal,
            enabled = !state.sedangMenyimpan
        )
        Spacer(Modifier.height(12.dp))

        Box {
            OutlinedTextField(
                value = namaKategori,
                onValueChange = {},
                readOnly = true,
                label = { Text(stringResource(R.string.label_kategori)) },
                placeholder = { Text(stringResource(R.string.pengeluaran_kategori_petunjuk)) },
                trailingIcon = {
                    IconButton(onClick = { menuTerbuka = true }, enabled = !state.sedangMenyimpan) {
                        Icon(
                            Icons.Default.ArrowDropDown,
                            contentDescription = stringResource(R.string.pengeluaran_kategori_petunjuk)
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            DropdownMenu(expanded = menuTerbuka, onDismissRequest = { menuTerbuka = false }) {
                if (state.daftarKategori.isEmpty()) {
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.pengeluaran_kategori_kosong)) },
                        onClick = { menuTerbuka = false }
                    )
                }
                state.daftarKategori.forEach { kategori ->
                    DropdownMenuItem(
                        text = { Text(kategori.nama) },
                        onClick = {
                            onKategori(kategori.idKategori)
                            menuTerbuka = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = state.catatan,
            onValueChange = onCatatan,
            label = { Text(stringResource(R.string.label_catatan)) },
            enabled = !state.sedangMenyimpan,
            minLines = 2,
            modifier = Modifier.fillMaxWidth()
        )

        state.pesanError?.let {
            Spacer(Modifier.height(12.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onSimpan,
            enabled = !state.sedangMenyimpan,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (state.sedangMenyimpan) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            } else {
                Text(teksTombol)
            }
        }
    }
}