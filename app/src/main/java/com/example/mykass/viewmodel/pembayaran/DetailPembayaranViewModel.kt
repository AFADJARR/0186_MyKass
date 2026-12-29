package com.example.mykass.viewmodel.pembayaran

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Pembayaran
import com.example.mykass.penyimpanan.PenyimpananBukti
import com.example.mykass.repositori.RepositoryPembayaran
import com.example.mykass.uiicontroller.route.DestinasiDetailPembayaran
import kotlinx.coroutines.launch
import java.io.File

data class UIStateDetailPembayaran(
    val data: Pembayaran? = null,
    val gambar: ImageBitmap? = null,
    val memuat: Boolean = true,
    val memproses: Boolean = false,
    val galat: String? = null,
    val pesan: String? = null
)

class DetailPembayaranViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryPembayaran: RepositoryPembayaran,
    private val context: Context
) : ViewModel() {

    private val idPembayaran: Int = checkNotNull(savedStateHandle[DestinasiDetailPembayaran.argId])

    var uiState by mutableStateOf(UIStateDetailPembayaran())
        private set

    fun muat() {
        viewModelScope.launch {
            uiState = uiState.copy(memuat = true, galat = null)
            try {
                val data = repositoryPembayaran.getPembayaranById(idPembayaran)
                uiState = uiState.copy(data = data, memuat = false)
                muatGambar(data)
            } catch (e: Exception) {
                uiState = uiState.copy(memuat = false, galat = e.message ?: "Gagal memuat data")
            }
        }
    }
}