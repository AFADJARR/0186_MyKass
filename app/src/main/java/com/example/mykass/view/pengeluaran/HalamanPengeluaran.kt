package com.example.mykass.view.pengeluaran

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.mykass.viewmodel.pengeluaran.UIStateFormPengeluaran

@Composable
fun FormPengeluaran(
    state: UIStateFormPengeluaran,
    onJudul: (String) -> Unit,
    onJumlah: (String) -> Unit,
    onTanggal: (String) -> Unit,
    onKategori: (Int) -> Unit,
    onCatatan: (String) -> Unit,
    teksTombol: String,
    onSimpan: () -> Unit,
    modifier: Modifier = Modifier
) {}
