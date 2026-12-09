package com.example.mykass.viewmodel.kategori

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.KategoriPengeluaran
import com.example.mykass.repositori.RepositoryKategori
import kotlinx.coroutines.launch

data class UIStateEntryKategori(
    val nama: String = "",
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)

class EntryKategoriViewModel(
    private val repositoryKategori: RepositoryKategori
) : ViewModel() {

    var uiState by mutableStateOf(UIStateEntryKategori())
        private set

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
                repositoryKategori.tambahKategori(KategoriPengeluaran(nama = uiState.nama.trim()))
                onBerhasil()
            } catch (e: Exception) {
                uiState = uiState.copy(pesanError = e.message ?: "Gagal menyimpan kategori")
            } finally {
                uiState = uiState.copy(sedangMenyimpan = false)
            }
        }
    }
}