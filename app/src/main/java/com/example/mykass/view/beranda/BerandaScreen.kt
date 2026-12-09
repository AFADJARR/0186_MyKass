package com.example.mykass.view.beranda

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

}