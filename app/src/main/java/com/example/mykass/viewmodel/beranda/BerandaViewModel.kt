package com.example.mykass.viewmodel.beranda

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Ringkasan
import com.example.mykass.repositori.RepositoryAuth
import com.example.mykass.repositori.RepositoryRingkasan
import kotlinx.coroutines.launch

sealed interface StatusRingkasan {
    data object Memuat : StatusRingkasan
    data class Sukses(val ringkasan: Ringkasan) : StatusRingkasan
    data class Gagal(val pesan: String) : StatusRingkasan
}

class BerandaViewModel(
    private val repositoryAuth: RepositoryAuth,
    private val repositoryRingkasan: RepositoryRingkasan
) : ViewModel() {

    var status: StatusRingkasan by mutableStateOf(StatusRingkasan.Memuat)
        private set

    fun muatRingkasan() {
        viewModelScope.launch {
            status = StatusRingkasan.Memuat
            status = try {
                StatusRingkasan.Sukses(repositoryRingkasan.getRingkasan())
            } catch (e: Exception) {
                StatusRingkasan.Gagal(e.message ?: "Gagal memuat ringkasan")
            }
        }
    }

    fun keluar() {
        viewModelScope.launch { repositoryAuth.logout() }
    }
}