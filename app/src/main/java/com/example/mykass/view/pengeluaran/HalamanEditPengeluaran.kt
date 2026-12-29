package com.example.mykass.view.pengeluaran

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.pengeluaran.EditPengeluaranViewModel

@Composable
fun EditPengeluaranScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditPengeluaranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
}