package com.example.mykass.viewmodel.profil


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.repositori.RepositoryAuth
import kotlinx.coroutines.launch

class ProfilViewModel(
    private val repositoryAuth: RepositoryAuth
) : ViewModel() {

    fun keluar() {
        viewModelScope.launch { repositoryAuth.logout() }
    }
}