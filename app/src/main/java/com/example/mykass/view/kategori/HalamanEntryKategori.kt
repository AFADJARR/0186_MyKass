package com.example.mykass.view.kategori

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.kategori.EntryKategoriViewModel

@Composable
fun EntryKategoriScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryKategoriViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {}