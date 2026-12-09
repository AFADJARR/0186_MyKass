package com.example.mykass.view.komponen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun DialogKonfirmasiHapus(
    pesan: String,
    onYa: () -> Unit,
    onBatal: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onBatal,
        title = { Text("Hapus data?") },
        text = { Text(pesan) },
        confirmButton = { TextButton(onClick = onYa) { Text("Hapus") } },
        dismissButton = { TextButton(onClick = onBatal) { Text("Batal") } }
    )
}