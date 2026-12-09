package com.example.mykass.viewmodel.anggota

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.User
import com.example.mykass.repositori.RepositoryAnggota
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

sealed interface StatusAnggota {
    data object Memuat : StatusAnggota
    data class Sukses(val daftar: List<User>) : StatusAnggota
    data class Gagal(val pesan: String) : StatusAnggota
}
