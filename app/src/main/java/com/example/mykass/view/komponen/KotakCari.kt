package com.example.mykass.view.komponen

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import com.example.mykass.R

@Composable
fun KotakCari(
    nilai: String,
    onUbah: (String) -> Unit,
    petunjuk: String,
    modifier: Modifier = Modifier
) {
    val putih = colorResource(R.color.mykass_putih)

    OutlinedTextField(
        value = nilai,
        onValueChange = onUbah,
        placeholder = { Text(petunjuk) },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = stringResource(R.string.cari_desc))
        },
        trailingIcon = {
            if (nilai.isNotEmpty()) {
                IconButton(onClick = { onUbah("") }) {
                    Icon(
                        Icons.Default.Clear,
                        contentDescription = stringResource(R.string.cari_desc_hapus)
                    )
                }
            }
        },
        singleLine = true,
        shape = MaterialTheme.shapes.large,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = putih,
            unfocusedContainerColor = putih,
            unfocusedBorderColor = colorResource(R.color.mykass_lavender)
        ),
        modifier = modifier.fillMaxWidth()
    )
}