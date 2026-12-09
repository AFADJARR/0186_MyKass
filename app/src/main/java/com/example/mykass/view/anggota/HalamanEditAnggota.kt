package com.example.mykass.view.anggota

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.anggota.EditAnggotaViewModel

@Composable
fun EditAnggotaScreen(
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditAnggotaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {

}