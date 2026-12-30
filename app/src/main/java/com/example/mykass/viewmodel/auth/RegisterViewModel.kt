package com.example.mykass.viewmodel.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.User
import com.example.mykass.repositori.RepositoryAuth
import kotlinx.coroutines.launch

data class UIStateRegister(
    val nama: String = "",
    val email: String = "",
    val password: String = "",
    val konfirmasi: String = "",
    val sedangMemuat: Boolean = false,
    val pesanError: String? = null
)

class RegisterViewModel(private val repositoryAuth: RepositoryAuth) : ViewModel() {

    var uiState by mutableStateOf(UIStateRegister())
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

    fun ubahKonfirmasi(nilai: String) {
        uiState = uiState.copy(konfirmasi = nilai, pesanError = null)
    }

    private fun validasi(): String? = when {
        uiState.nama.isBlank() || uiState.email.isBlank() ||
                uiState.password.isBlank() || uiState.konfirmasi.isBlank() ->
            "Semua kolom wajib diisi"
        !android.util.Patterns.EMAIL_ADDRESS.matcher(uiState.email.trim()).matches() ->
            "Format email tidak valid"
        uiState.password.length < 8 -> "Kata sandi minimal 8 karakter"
        uiState.password != uiState.konfirmasi -> "Konfirmasi kata sandi tidak sama"
        else -> null
    }

    fun daftar(onBerhasil: (User) -> Unit) {
        val galat = validasi()
        if (galat != null) {
            uiState = uiState.copy(pesanError = galat)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(sedangMemuat = true, pesanError = null)
            try {
                val hasil = repositoryAuth.register(
                    uiState.nama.trim(),
                    uiState.email.trim(),
                    uiState.password
                )
                onBerhasil(hasil.user)
            } catch (e: Exception) {
                uiState = uiState.copy(pesanError = e.message ?: "Gagal mendaftar")
            } finally {
                uiState = uiState.copy(sedangMemuat = false)
            }
        }
    }
}