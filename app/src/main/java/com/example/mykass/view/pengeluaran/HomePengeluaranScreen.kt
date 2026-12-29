package com.example.mykass.view.pengeluaran

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.pengeluaran.HomePengeluaranViewModel
import com.example.mykass.viewmodel.pengeluaran.StatusPengeluaran

@Composable
fun HomePengeluaranScreen(
    bisaKelola: Boolean,
    onKembali: () -> Unit,
    onTambah: () -> Unit,
    onUbah: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomePengeluaranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
}