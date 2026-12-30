package com.example.mykass.view.komponen

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.mykass.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBarMyKass(judul: String, onKembali: (() -> Unit)? = null) {
    TopAppBar(
        title = { Text(judul, fontWeight = FontWeight.SemiBold) },
        navigationIcon = {
            if (onKembali != null) {
                IconButton(onClick = onKembali) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.aksi_kembali)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colorResource(R.color.mykass_navy),
            titleContentColor = colorResource(R.color.mykass_putih),
            navigationIconContentColor = colorResource(R.color.mykass_putih)
        )
    )
}