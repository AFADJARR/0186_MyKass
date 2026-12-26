package com.example.mykass.viewmodel.iuran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Iuran
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.repositori.RepositoryIuran
import com.example.mykass.repositori.RepositoryPembayaran
import com.example.mykass.uiicontroller.route.DestinasiDetailIuran
import kotlinx.coroutines.launch

data class UIStateDetailIuran(
    val iuran: Iuran? = null,
    val tagihan: List<Pembayaran> = emptyList(),
    val sedangMemuat: Boolean = true,
    val pesanError: String? = null
)

class DetailIuranViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryIuran: RepositoryIuran,
    private val repositoryPembayaran: RepositoryPembayaran
) : ViewModel() {

    val idIuran: Int = checkNotNull(savedStateHandle[DestinasiDetailIuran.argId])

    var uiState by mutableStateOf(UIStateDetailIuran())
        private set

    var pesan: String? by mutableStateOf(null)
        private set

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(sedangMemuat = true, pesanError = null)
            uiState = try {
                val iuran = repositoryIuran.getIuranById(idIuran)
                val tagihan = repositoryPembayaran.getPembayaran(idIuran = idIuran)
                UIStateDetailIuran(iuran = iuran, tagihan = tagihan, sedangMemuat = false)
            } catch (e: Exception) {
                uiState.copy(sedangMemuat = false, pesanError = e.message ?: "Gagal memuat iuran")
            }
        }
    }

    fun hapus(onBerhasil: () -> Unit) {
        viewModelScope.launch {
            try {
                repositoryIuran.hapusIuran(idIuran)
                onBerhasil()
            } catch (e: Exception) {
                pesan = e.message ?: "Gagal menghapus iuran"
            }
        }
    }

    fun pesanDibaca() {
        pesan = null
    }
}