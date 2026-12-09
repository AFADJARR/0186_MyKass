package com.example.mykass.view.beranda

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.modeldata.User
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.beranda.BerandaViewModel

@Composable
fun BerandaScreen(
    pengguna: User?,
    modifier: Modifier = Modifier,
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Halo, ${pengguna?.nama ?: ""}",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = "Peran: ${pengguna?.peran ?: ""}",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(24.dp))
            Button(onClick = viewModel::keluar) {
                Text("Keluar")
            }
        }
    }
}