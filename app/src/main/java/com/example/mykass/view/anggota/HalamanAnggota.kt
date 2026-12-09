package com.example.mykass.view.anggota

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.anggota.HomeAnggotaViewModel


@Composable
fun HomeAnggotaScreen(
    onKembali: () -> Unit,
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeAnggotaViewModel = viewModel(factory = PenyediaViewModel.Factory)
){}