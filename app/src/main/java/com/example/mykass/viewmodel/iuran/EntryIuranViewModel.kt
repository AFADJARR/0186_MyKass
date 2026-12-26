package com.example.mykass.viewmodel.iuran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Iuran
import com.example.mykass.repositori.RepositoryIuran
import kotlinx.coroutines.launch

data class UIStateEntryIuran(
    val nama: String = "",
    val nominal: String = "",
    val jatuhTempo: String = "",
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)

class EntryIuranViewModel(
    private val repositoryIuran: RepositoryIuran
) : ViewModel() {

    var uiState by mutableStateOf(UIStateEntryIuran())
        private set

    fun ubahNama(nilai: String) {
        uiState = uiState.copy(nama = nilai, pesanError = null)
    }

    fun ubahNominal(nilai: String) {
        uiState = uiState.copy(nominal = nilai.filter { it.isDigit() }, pesanError = null)
    }

    fun ubahJatuhTempo(nilai: String) {
        uiState = uiState.copy(jatuhTempo = nilai, pesanError = null)
    }

    private fun validasi(): String? {
        if (uiState.nama.isBlank() || uiState.nominal.isBlank() || uiState.jatuhTempo.isBlank()) {
            return "Semua kolom wajib diisi"
        }
        val nominal = uiState.nominal.toIntOrNull()
        if (nominal == null || nominal <= 0) return "Nominal harus lebih dari 0"
        return null
    }

    fun simpan(onBerhasil: () -> Unit) {
        val galat = validasi()
        if (galat != null) {
            uiState = uiState.copy(pesanError = galat)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(sedangMenyimpan = true, pesanError = null)
            try {
                repositoryIuran.tambahIuran(
                    Iuran(
                        nama = uiState.nama.trim(),
                        nominal = uiState.nominal.toInt(),
                        jatuhTempo = uiState.jatuhTempo
                    )
                )
                onBerhasil()
            } catch (e: Exception) {
                uiState = uiState.copy(pesanError = e.message ?: "Gagal menyimpan iuran")
            } finally {
                uiState = uiState.copy(sedangMenyimpan = false)
            }
        }
    }
}