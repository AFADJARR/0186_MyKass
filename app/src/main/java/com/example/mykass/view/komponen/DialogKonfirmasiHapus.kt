package com.example.mykass.view.komponen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.mykass.R

@Composable
fun DialogKonfirmasiHapus(
    pesan: String,
    onYa: () -> Unit,
    onBatal: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onBatal,
        containerColor = colorResource(R.color.mykass_putih),
        title = { Text(stringResource(R.string.dialog_hapus_judul)) },
        text = { Text(pesan) },
        confirmButton = {
            TextButton(onClick = onYa) {
                Text(
                    text = stringResource(R.string.aksi_hapus),
                    color = MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onBatal) {
                Text(
                    text = stringResource(R.string.dialog_batal),
                    color = colorResource(R.color.mykass_navy)
                )
            }
        }
    )
}