package com.example.mykass.viewmodel.kategori

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.KategoriPengeluaran
import com.example.mykass.repositori.RepositoryKategori
import com.example.mykass.uiicontroller.route.DestinasiEditKategori
import kotlinx.coroutines.launch

data class UIStateEditKategori(
    val nama: String = "",
    val sedangMemuat: Boolean = true,
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)

class EditKategoriViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryKategori: RepositoryKategori
) : ViewModel() {

    private val idKategori: Int = checkNotNull(savedStateHandle[DestinasiEditKategori.argId])

    var uiState by mutableStateOf(UIStateEditKategori())
        private set

    init {
        viewModelScope.launch {
            try {
                val kategori = repositoryKategori.getKategori()
                    .firstOrNull { it.idKategori == idKategori }
                    ?: throw Exception("Kategori tidak ditemukan")
                uiState = uiState.copy(nama = kategori.nama, sedangMemuat = false)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    sedangMemuat = false,
                    pesanError = e.message ?: "Gagal memuat kategori"
                )
            }
        }
    }

    fun ubahNama(nilai: String) {
        uiState = uiState.copy(nama = nilai, pesanError = null)
    }

    fun simpan(onBerhasil: () -> Unit) {
        if (uiState.nama.isBlank()) {
            uiState = uiState.copy(pesanError = "Nama kategori wajib diisi")
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(sedangMenyimpan = true, pesanError = null)
            try {
                repositoryKategori.ubahKategori(
                    idKategori,
                    KategoriPengeluaran(idKategori = idKategori, nama = uiState.nama.trim())
                )
                onBerhasil()
            } catch (e: Exception) {
                uiState = uiState.copy(pesanError = e.message ?: "Gagal menyimpan perubahan")
            } finally {
                uiState = uiState.copy(sedangMenyimpan = false)
            }
        }
    }
}