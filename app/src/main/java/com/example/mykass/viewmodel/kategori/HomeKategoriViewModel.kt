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

class HomeKategoriViewModel(
    private val repositoryKategori: RepositoryKategori
) : ViewModel() {

    var status: StatusKategori by mutableStateOf(StatusKategori.Memuat)
        private set

    var kataCari by mutableStateOf("")
        private set

    var pesan: String? by mutableStateOf(null)
        private set

    private var jobCari: Job? = null

    private suspend fun ambil(tampilkanMemuat: Boolean) {
        if (tampilkanMemuat) status = StatusKategori.Memuat
        status = try {
            StatusKategori.Sukses(repositoryKategori.getKategori(kataCari))
        } catch (e: Exception) {
            StatusKategori.Gagal(e.message ?: "Gagal memuat kategori")
        }
    }

    fun muat() {
        viewModelScope.launch { ambil(tampilkanMemuat = true) }
    }

    fun ubahKataCari(nilai: String) {
        kataCari = nilai
        jobCari?.cancel()
        jobCari = viewModelScope.launch {
            delay(400) // tunggu pengguna selesai mengetik
            ambil(tampilkanMemuat = false)
        }
    }

    fun hapus(kategori: KategoriPengeluaran) {
        viewModelScope.launch {
            try {
                repositoryKategori.hapusKategori(kategori.idKategori)
                pesan = "Kategori dihapus"
                ambil(tampilkanMemuat = false)
            } catch (e: Exception) {
                pesan = e.message ?: "Gagal menghapus kategori"
            }
        }
    }

    fun pesanDibaca() {
        pesan = null
    }
}