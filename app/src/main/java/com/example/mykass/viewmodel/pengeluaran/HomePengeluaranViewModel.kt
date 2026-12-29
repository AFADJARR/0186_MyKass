package com.example.mykass.viewmodel.pengeluaran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Pengeluaran
import com.example.mykass.repositori.RepositoryPengeluaran
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

sealed interface StatusPengeluaran {
    data object Memuat : StatusPengeluaran
    data class Sukses(val daftar: List<Pengeluaran>) : StatusPengeluaran
    data class Gagal(val pesan: String) : StatusPengeluaran
}

class HomePengeluaranViewModel(
    private val repositoryPengeluaran: RepositoryPengeluaran
) : ViewModel() {

    var status: StatusPengeluaran by mutableStateOf(StatusPengeluaran.Memuat)
        private set

    var kataCari by mutableStateOf("")
        private set

    var pesan: String? by mutableStateOf(null)
        private set

    private var jobCari: Job? = null

    private suspend fun ambil(tampilkanMemuat: Boolean) {
        if (tampilkanMemuat) status = StatusPengeluaran.Memuat
        status = try {
            StatusPengeluaran.Sukses(repositoryPengeluaran.getPengeluaran(kataCari))
        } catch (e: Exception) {
            StatusPengeluaran.Gagal(e.message ?: "Gagal memuat pengeluaran")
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

    fun hapus(pengeluaran: Pengeluaran) {
        viewModelScope.launch {
            try {
                repositoryPengeluaran.hapusPengeluaran(pengeluaran.idPengeluaran)
                pesan = "Pengeluaran dihapus"
                ambil(tampilkanMemuat = false)
            } catch (e: Exception) {
                pesan = e.message ?: "Gagal menghapus pengeluaran"
            }
        }
    }

    fun pesanDibaca() {
        pesan = null
    }
}