package com.example.mykass.viewmodel.anggota

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.User
import com.example.mykass.repositori.RepositoryAnggota
import com.example.mykass.uiicontroller.route.DestinasiEditAnggota
import kotlinx.coroutines.launch

data class UIStateEditAnggota(
    val nama: String = "",
    val email: String = "",
    val sedangMemuat: Boolean = true,
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)

class EditAnggotaViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryAnggota: RepositoryAnggota
) : ViewModel() {

    private val idAnggota: Int = checkNotNull(savedStateHandle[DestinasiEditAnggota.argId])

    var uiState by mutableStateOf(UIStateEditAnggota())
        private set

    init {
        viewModelScope.launch {
            try {
                val anggota = repositoryAnggota.getAnggotaById(idAnggota)
                uiState = uiState.copy(
                    nama = anggota.nama,
                    email = anggota.email,
                    sedangMemuat = false
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    sedangMemuat = false,
                    pesanError = e.message ?: "Gagal memuat data anggota"
                )
            }
        }
    }

    fun ubahNama(nilai: String) {
        uiState = uiState.copy(nama = nilai, pesanError = null)
    }

    fun ubahEmail(nilai: String) {
        uiState = uiState.copy(email = nilai, pesanError = null)
    }

    fun simpan(onBerhasil: () -> Unit) {
        when {
            uiState.nama.isBlank() || uiState.email.isBlank() -> {
                uiState = uiState.copy(pesanError = "Nama dan email wajib diisi")
                return
            }
            !uiState.email.contains("@") -> {
                uiState = uiState.copy(pesanError = "Format email tidak valid")
                return
            }
        }
        viewModelScope.launch {
            uiState = uiState.copy(sedangMenyimpan = true, pesanError = null)
            try {
                repositoryAnggota.ubahAnggota(
                    idAnggota,
                    User(
                        idUsers = idAnggota,
                        nama = uiState.nama.trim(),
                        email = uiState.email.trim(),
                        peran = "Anggota"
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