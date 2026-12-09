package com.example.mykass.viewmodel.anggota

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.modeldata.User
import com.example.mykass.repositori.RepositoryAnggota
import com.example.mykass.repositori.RepositoryPembayaran
import com.example.mykass.uiicontroller.route.DestinasiDetailAnggota
import kotlinx.coroutines.launch

data class UIStateDetailAnggota(
    val anggota: User? = null,
    val tagihan: List<Pembayaran> = emptyList(),
    val sedangMemuat: Boolean = true,
    val pesanError: String? = null
)

class DetailAnggotaViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryAnggota: RepositoryAnggota,
    private val repositoryPembayaran: RepositoryPembayaran
) : ViewModel() {

    val idAnggota: Int = checkNotNull(savedStateHandle[DestinasiDetailAnggota.argId])

    var uiState by mutableStateOf(UIStateDetailAnggota())
        private set

    var pesan: String? by mutableStateOf(null)
        private set

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(sedangMemuat = true, pesanError = null)
            uiState = try {
                val anggota = repositoryAnggota.getAnggotaById(idAnggota)
                val tagihan = repositoryPembayaran.getPembayaran(idUsers = idAnggota)
                UIStateDetailAnggota(anggota = anggota, tagihan = tagihan, sedangMemuat = false)
            } catch (e: Exception) {
                uiState.copy(
                    sedangMemuat = false,
                    pesanError = e.message ?: "Gagal memuat data anggota"
                )
            }
        }
    }

    fun hapus(onBerhasil: () -> Unit) {
        viewModelScope.launch {
            try {
                repositoryAnggota.hapusAnggota(idAnggota)
                onBerhasil()
            } catch (e: Exception) {
                pesan = e.message ?: "Gagal menghapus anggota"
            }
        }
    }

    fun pesanDibaca() {
        pesan = null
    }
}