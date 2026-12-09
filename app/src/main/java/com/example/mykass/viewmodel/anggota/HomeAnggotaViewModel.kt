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

class HomeAnggotaViewModel(
    private val repositoryAnggota: RepositoryAnggota
) : ViewModel() {

    var status: StatusAnggota by mutableStateOf(StatusAnggota.Memuat)
        private set

    var kataCari by mutableStateOf("")
        private set

    private var jobCari: Job? = null

    private suspend fun ambil(tampilkanMemuat: Boolean) {
        if (tampilkanMemuat) status = StatusAnggota.Memuat
        status = try {
            StatusAnggota.Sukses(repositoryAnggota.getAnggota(kataCari))
        } catch (e: Exception) {
            StatusAnggota.Gagal(e.message ?: "Gagal memuat anggota")
        }
    }

    fun muat() {
        viewModelScope.launch { ambil(tampilkanMemuat = true) }
    }

    fun ubahKataCari(nilai: String) {
        kataCari = nilai
        jobCari?.cancel()
        jobCari = viewModelScope.launch {
            delay(400)
            ambil(tampilkanMemuat = false)
        }
    }
}