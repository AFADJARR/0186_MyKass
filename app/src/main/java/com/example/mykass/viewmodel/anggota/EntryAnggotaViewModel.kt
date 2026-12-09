package com.example.mykass.viewmodel.anggota

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.RegisterRequest
import com.example.mykass.repositori.RepositoryAnggota
import kotlinx.coroutines.launch

data class UIStateEntryAnggota(
    val nama: String = "",
    val email: String = "",
    val password: String = "",
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)