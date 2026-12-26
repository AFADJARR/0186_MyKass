package com.example.mykass.viewmodel.iuran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Iuran
import com.example.mykass.repositori.RepositoryIuran
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

sealed interface StatusIuran {
    data object Memuat : StatusIuran
    data class Sukses(val daftar: List<Iuran>) : StatusIuran
    data class Gagal(val pesan: String) : StatusIuran
}

class HomeIuranViewModel(
    private val repositoryIuran: RepositoryIuran
) : ViewModel() {

    var status: StatusIuran by mutableStateOf(StatusIuran.Memuat)
        private set

    var kataCari by mutableStateOf("")
        private set

    private var jobCari: Job? = null

    private suspend fun ambil(tampilkanMemuat: Boolean) {
        if (tampilkanMemuat) status = StatusIuran.Memuat
        status = try {
            StatusIuran.Sukses(repositoryIuran.getIuran(kataCari))
        } catch (e: Exception) {
            StatusIuran.Gagal(e.message ?: "Gagal memuat iuran")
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