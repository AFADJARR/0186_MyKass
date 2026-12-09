package com.example.mykass.viewmodel.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.User
import com.example.mykass.repositori.RepositoryAuth
import kotlinx.coroutines.launch

data class UIStateLogin(
    val email: String = "",
    val password: String = "",
    val sedangMemuat: Boolean = false,
    val pesanError: String? = null
)

class LoginViewModel(private val repositoryAuth: RepositoryAuth) : ViewModel() {

    var uiState by mutableStateOf(UIStateLogin())
        private set

    fun ubahEmail(nilai: String) {
        uiState = uiState.copy(email = nilai, pesanError = null)
    }

    fun ubahPassword(nilai: String) {
        uiState = uiState.copy(password = nilai, pesanError = null)
    }

    fun login(onBerhasil: (User) -> Unit) {
        if (uiState.email.isBlank() || uiState.password.isBlank()) {
            uiState = uiState.copy(pesanError = "Email dan kata sandi wajib diisi")
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(sedangMemuat = true, pesanError = null)
            try {
                val hasil = repositoryAuth.login(uiState.email.trim(), uiState.password)
                onBerhasil(hasil.user)
            } catch (e: Exception) {
                uiState = uiState.copy(pesanError = e.message ?: "Gagal masuk")
            } finally {
                uiState = uiState.copy(sedangMemuat = false)
            }
        }
    }
}