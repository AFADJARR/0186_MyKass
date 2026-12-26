package com.example.mykass.viewmodel.iuran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Iuran
import com.example.mykass.repositori.RepositoryIuran
import com.example.mykass.uiicontroller.route.DestinasiEditIuran
import kotlinx.coroutines.launch

data class UIStateEditIuran(
    val nama: String = "",
    val nominal: String = "",
    val jatuhTempo: String = "",
    val sedangMemuat: Boolean = true,
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)

class EditIuranViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryIuran: RepositoryIuran
) : ViewModel() {

    private val idIuran: Int = checkNotNull(savedStateHandle[DestinasiEditIuran.argId])

    var uiState by mutableStateOf(UIStateEditIuran())
        private set

    init {
        viewModelScope.launch {
            try {
                val iuran = repositoryIuran.getIuranById(idIuran)
                uiState = uiState.copy(
                    nama = iuran.nama,
                    nominal = iuran.nominal.toString(),
                    jatuhTempo = iuran.jatuhTempo,
                    sedangMemuat = false
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    sedangMemuat = false,
                    pesanError = e.message ?: "Gagal memuat iuran"
                )
            }
        }
    }

    fun ubahNama(nilai: String) {
        uiState = uiState.copy(nama = nilai, pesanError = null)
    }

    fun ubahNominal(nilai: String) {
        uiState = uiState.copy(nominal = nilai.filter { it.isDigit() }, pesanError = null)
    }

    fun ubahJatuhTempo(nilai: String) {
        uiState = uiState.copy(jatuhTempo = nilai, pesanError = null)
    }

    fun simpan(onBerhasil: () -> Unit) {
        val nominal = uiState.nominal.toIntOrNull()
        when {
            uiState.nama.isBlank() || uiState.nominal.isBlank() || uiState.jatuhTempo.isBlank() -> {
                uiState = uiState.copy(pesanError = "Semua kolom wajib diisi")
                return
            }
            nominal == null || nominal <= 0 -> {
                uiState = uiState.copy(pesanError = "Nominal harus lebih dari 0")
                return
            }
        }
        viewModelScope.launch {
            uiState = uiState.copy(sedangMenyimpan = true, pesanError = null)
            try {
                repositoryIuran.ubahIuran(
                    idIuran,
                    Iuran(
                        idIuran = idIuran,
                        nama = uiState.nama.trim(),
                        nominal = nominal!!,
                        jatuhTempo = uiState.jatuhTempo
                    )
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