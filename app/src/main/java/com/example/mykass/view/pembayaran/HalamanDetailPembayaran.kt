package com.example.mykass.view.pembayaran

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.pembayaran.DetailPembayaranViewModel

@Composable
fun DetailPembayaranScreen(
    peran: String?,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailPembayaranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    val bendahara = peran == "Bendahara"
    val snackbar = remember { SnackbarHostState() }
    var konfirmasiHapus by remember { mutableStateOf(false) }

    val pemilihGambar = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri -> if (uri != null) viewModel.unggah(uri) }

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(state.pesan) {
        state.pesan?.let {
            snackbar.showSnackbar(it)
            viewModel.pesanDibaca()
        }
    }
}