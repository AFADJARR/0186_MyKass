package com.example.mykass.viewmodel.beranda

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.repositori.RepositoryAuth
import kotlinx.coroutines.launch

class BerandaViewModel(private val repositoryAuth: RepositoryAuth) : ViewModel() {

    fun keluar() {
        viewModelScope.launch { repositoryAuth.logout() }
    }
}