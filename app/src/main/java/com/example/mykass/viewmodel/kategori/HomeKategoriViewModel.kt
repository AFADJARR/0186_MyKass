package com.example.mykass.viewmodel.kategori

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.KategoriPengeluaran
import com.example.mykass.repositori.RepositoryKategori
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

sealed interface StatusKategori {
    data object Memuat : StatusKategori
    data class Sukses(val daftar: List<KategoriPengeluaran>) : StatusKategori
    data class Gagal(val pesan: String) : StatusKategori
}
