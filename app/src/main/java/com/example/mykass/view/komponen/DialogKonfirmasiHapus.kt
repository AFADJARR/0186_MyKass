package com.example.mykass.view.komponen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.mykass.R

@Composable
fun DialogKonfirmasiHapus(
    pesan: String,
    onYa: () -> Unit,
    onBatal: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onBatal,
        title = { Text(stringResource(R.string.dialog_hapus_judul)) },
        text = { Text(pesan) },
        confirmButton = {
            TextButton(onClick = onYa) { Text(stringResource(R.string.aksi_hapus)) }
        },
        dismissButton = {
            TextButton(onClick = onBatal) { Text(stringResource(R.string.dialog_batal)) }
        }
    )
}