package com.example.mykass.viewmodel.anggota

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.TambahAnggotaRequest
import com.example.mykass.repositori.RepositoryAnggota
import kotlinx.coroutines.launch

data class UIStateEntryAnggota(
    val nama: String = "",
    val email: String = "",
    val password: String = "",
    val peran: String = "Anggota",
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)

class EntryAnggotaViewModel(
    private val repositoryAnggota: RepositoryAnggota
) : ViewModel() {

    var uiState by mutableStateOf(UIStateEntryAnggota())
        private set

    fun ubahNama(nilai: String) {
        uiState = uiState.copy(nama = nilai, pesanError = null)
    }

    fun ubahEmail(nilai: String) {
        uiState = uiState.copy(email = nilai, pesanError = null)
    }

    fun ubahPassword(nilai: String) {
        uiState = uiState.copy(password = nilai, pesanError = null)
    }

    fun ubahPeran(nilai: String) {
        uiState = uiState.copy(peran = nilai, pesanError = null)
    }

    private fun validasi(): String? = when {
        uiState.nama.isBlank() || uiState.email.isBlank() || uiState.password.isBlank() ->
            "Semua kolom wajib diisi"
        !android.util.Patterns.EMAIL_ADDRESS.matcher(uiState.email.trim()).matches() ->
            "Format email tidak valid"
        uiState.password.length < 8 -> "Kata sandi minimal 8 karakter"
        else -> null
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
                repositoryAnggota.tambahAnggota(
                    TambahAnggotaRequest(
                        nama = uiState.nama.trim(),
                        email = uiState.email.trim(),
                        password = uiState.password,
                        peran = uiState.peran
                    )
                )
                onBerhasil()
            } catch (e: Exception) {
                uiState = uiState.copy(pesanError = e.message ?: "Gagal menambah anggota")
            } finally {
                uiState = uiState.copy(sedangMenyimpan = false)
            }
        }
    }
}