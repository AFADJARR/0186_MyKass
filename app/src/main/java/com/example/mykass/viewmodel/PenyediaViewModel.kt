package com.example.mykass.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mykass.MyKassApplication
import com.example.mykass.viewmodel.auth.LoginViewModel
import com.example.mykass.viewmodel.auth.RegisterViewModel
import com.example.mykass.viewmodel.beranda.BerandaViewModel
import com.example.mykass.viewmodel.kategori.EditKategoriViewModel
import com.example.mykass.viewmodel.kategori.EntryKategoriViewModel
import com.example.mykass.viewmodel.kategori.HomeKategoriViewModel

fun CreationExtras.aplikasiMyKass(): MyKassApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as MyKassApplication)

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { LoginViewModel(aplikasiMyKass().container.repositoryAuth) }
        initializer { RegisterViewModel(aplikasiMyKass().container.repositoryAuth) }
        initializer { BerandaViewModel(aplikasiMyKass().container.repositoryAuth,aplikasiMyKass().container.repositoryRingkasan)}
        initializer { HomeKategoriViewModel(aplikasiMyKass().container.repositoryKategori) }
        initializer { EntryKategoriViewModel(aplikasiMyKass().container.repositoryKategori) }
        initializer { EditKategoriViewModel(this.createSavedStateHandle(), aplikasiMyKass().container.repositoryKategori) }
    }
}