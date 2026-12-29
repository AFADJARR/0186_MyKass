package com.example.mykass.viewmodel.pembayaran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.repositori.RepositoryPembayaran
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

sealed interface StatusPembayaran {
    data object Memuat : StatusPembayaran
    data class Sukses(val daftar: List<Pembayaran>) : StatusPembayaran
    data class Gagal(val pesan: String) : StatusPembayaran
}

class HomePembayaranViewModel(
    private val repositoryPembayaran: RepositoryPembayaran
) : ViewModel() {

    var status: StatusPembayaran by mutableStateOf(StatusPembayaran.Memuat)
        private set

    var kataCari by mutableStateOf("")
        private set

    /** "" = semua, selain itu: belum / menunggu / lunas */
    var filterStatus by mutableStateOf("")
        private set

    private var jobCari: Job? = null

    private suspend fun ambil(tampilkanMemuat: Boolean) {
        if (tampilkanMemuat) status = StatusPembayaran.Memuat
        status = try {
            StatusPembayaran.Sukses(
                repositoryPembayaran.getPembayaran(
                    search = kataCari,
                    status = filterStatus.ifBlank { null }
                )
            )
        } catch (e: Exception) {
            StatusPembayaran.Gagal(e.message ?: "Gagal memuat pembayaran")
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

    fun ubahFilter(nilai: String) {
        filterStatus = nilai
        viewModelScope.launch { ambil(tampilkanMemuat = false) }
    }
}