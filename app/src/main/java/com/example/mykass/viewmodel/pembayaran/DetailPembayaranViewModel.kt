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

    private suspend fun muatGambar(data: Pembayaran) {
        val berkas = PenyimpananBukti.berkasBukti(context, idPembayaran)
        if (data.bukti.isNullOrBlank()) {
            berkas.delete()
            uiState = uiState.copy(gambar = null)
            return
        }
        try {
            repositoryPembayaran.unduhBukti(idPembayaran, berkas)
        } catch (e: Exception) {
            uiState = uiState.copy(pesan = "Gagal mengunduh bukti: ${e.message}")
        }
        uiState = uiState.copy(gambar = PenyimpananBukti.bacaBitmap(berkas)?.asImageBitmap())
    }

    private fun proses(pesanSukses: String, blok: suspend () -> Pembayaran) {
        viewModelScope.launch {
            uiState = uiState.copy(memproses = true)
            try {
                val data = blok()
                uiState = uiState.copy(data = data, pesan = pesanSukses)
                muatGambar(data)
            } catch (e: Exception) {
                uiState = uiState.copy(pesan = e.message ?: "Terjadi kesalahan")
            } finally {
                uiState = uiState.copy(memproses = false)
            }
        }
    }

    fun unggah(uri: Uri) {
        proses("Bukti terkirim, menunggu verifikasi") {
            val sementara = File(context.cacheDir, "unggah_$idPembayaran.jpg")
            PenyimpananBukti.simpanKompres(context, uri, sementara)
            val hasil = repositoryPembayaran.unggahBukti(idPembayaran, sementara)
            sementara.copyTo(PenyimpananBukti.berkasBukti(context, idPembayaran), overwrite = true)
            sementara.delete()
            hasil
        }
    }

    fun verifikasi(diterima: Boolean) {
        proses(if (diterima) "Pembayaran diterima" else "Bukti ditolak") {
            repositoryPembayaran.verifikasi(idPembayaran, diterima)
        }
    }

    fun catatTunai() {
        proses("Pembayaran tunai dicatat") { repositoryPembayaran.catatTunai(idPembayaran) }
    }

    fun hapus(onBerhasil: () -> Unit) {
        viewModelScope.launch {
            uiState = uiState.copy(memproses = true)
            try {
                repositoryPembayaran.hapusPembayaran(idPembayaran)
                PenyimpananBukti.berkasBukti(context, idPembayaran).delete()
                onBerhasil()
            } catch (e: Exception) {
                uiState = uiState.copy(pesan = e.message ?: "Gagal menghapus tagihan")
            } finally {
                uiState = uiState.copy(memproses = false)
            }
        }
    }

    fun pesanDibaca() {
        uiState = uiState.copy(pesan = null)
    }
}