package com.example.mykass.view.iuran

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.mykass.R
import com.example.mykass.view.komponen.KolomTanggal

@Composable
fun FormIuran(
    nama: String,
    onNamaChange: (String) -> Unit,
    nominal: String,
    onNominalChange: (String) -> Unit,
    jatuhTempo: String,
    onJatuhTempoChange: (String) -> Unit,
    pesanError: String?,
    sedangMenyimpan: Boolean,
    teksTombol: String,
    onSimpan: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        OutlinedTextField(
            value = nama,
            onValueChange = onNamaChange,
            label = { Text(stringResource(R.string.iuran_label_nama)) },
            singleLine = true,
            enabled = !sedangMenyimpan,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = nominal,
            onValueChange = onNominalChange,
            label = { Text(stringResource(R.string.iuran_label_nominal)) },
            singleLine = true,
            enabled = !sedangMenyimpan,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        KolomTanggal(
            label = stringResource(R.string.label_jatuh_tempo),
            nilai = jatuhTempo,
            onPilih = onJatuhTempoChange,
            enabled = !sedangMenyimpan
        )
        if (jatuhTempo.isNotBlank()) {
            TextButton(
                onClick = { onJatuhTempoChange("") },
                enabled = !sedangMenyimpan
            ) {
                Text(stringResource(R.string.iuran_hapus_tanggal))
            }
        }
        pesanError?.let {
            Spacer(Modifier.height(12.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onSimpan,
            enabled = !sedangMenyimpan,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            if (sedangMenyimpan) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            } else {
                Text(teksTombol)
            }
        }
    }
}