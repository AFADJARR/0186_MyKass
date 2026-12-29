package com.example.mykass.view.pengeluaran

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.pengeluaran.EntryPengeluaranViewModel

@Composable
fun EntryPengeluaranScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryPengeluaranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {}