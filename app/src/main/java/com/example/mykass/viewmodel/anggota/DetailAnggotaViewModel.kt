package com.example.mykass.viewmodel.anggota

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.modeldata.User

data class UIStateDetailAnggota(
    val anggota: User? = null,
    val tagihan: List<Pembayaran> = emptyList(),
    val sedangMemuat: Boolean = true,
    val pesanError: String? = null
)
