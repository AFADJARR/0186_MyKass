package com.example.mykass.view.kategori

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mykass.R

@Composable
fun FormKategori(
    nama: String,
    onNamaChange: (String) -> Unit,
    pesanError: String?,
    sedangMenyimpan: Boolean,
    teksTombol: String,
    onSimpan: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        OutlinedTextField(
            value = nama,
            onValueChange = onNamaChange,
            label = { Text(stringResource(R.string.kategori_label_nama)) },
            singleLine = true,
            enabled = !sedangMenyimpan,
            modifier = Modifier.fillMaxWidth()
        )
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