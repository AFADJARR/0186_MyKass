package com.example.mykass.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mykass.MyKassApplication
import com.example.mykass.viewmodel.anggota.DetailAnggotaViewModel
import com.example.mykass.viewmodel.anggota.EditAnggotaViewModel
import com.example.mykass.viewmodel.anggota.EntryAnggotaViewModel
import com.example.mykass.viewmodel.anggota.HomeAnggotaViewModel
import com.example.mykass.viewmodel.auth.LoginViewModel
import com.example.mykass.viewmodel.auth.RegisterViewModel
import com.example.mykass.viewmodel.beranda.BerandaViewModel
import com.example.mykass.viewmodel.iuran.DetailIuranViewModel
import com.example.mykass.viewmodel.iuran.EditIuranViewModel
import com.example.mykass.viewmodel.iuran.EntryIuranViewModel
import com.example.mykass.viewmodel.iuran.HomeIuranViewModel
import com.example.mykass.viewmodel.kategori.EditKategoriViewModel
import com.example.mykass.viewmodel.kategori.EntryKategoriViewModel
import com.example.mykass.viewmodel.kategori.HomeKategoriViewModel
import com.example.mykass.viewmodel.pembayaran.DetailPembayaranViewModel
import com.example.mykass.viewmodel.pembayaran.HomePembayaranViewModel
import com.example.mykass.viewmodel.pengeluaran.EditPengeluaranViewModel
import com.example.mykass.viewmodel.pengeluaran.EntryPengeluaranViewModel
import com.example.mykass.viewmodel.pengeluaran.HomePengeluaranViewModel
import com.example.mykass.viewmodel.profil.ProfilViewModel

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
        initializer { HomeAnggotaViewModel(aplikasiMyKass().container.repositoryAnggota) }
        initializer { EntryAnggotaViewModel(aplikasiMyKass().container.repositoryAnggota) }
        initializer { DetailAnggotaViewModel(this.createSavedStateHandle(), aplikasiMyKass().container.repositoryAnggota, aplikasiMyKass().container.repositoryPembayaran) }
        initializer { EditAnggotaViewModel(this.createSavedStateHandle(), aplikasiMyKass().container.repositoryAnggota) }
        initializer { HomeIuranViewModel(aplikasiMyKass().container.repositoryIuran) }
        initializer { EntryIuranViewModel(aplikasiMyKass().container.repositoryIuran) }
        initializer { DetailIuranViewModel(this.createSavedStateHandle(), aplikasiMyKass().container.repositoryIuran, aplikasiMyKass().container.repositoryPembayaran) }
        initializer { EditIuranViewModel(this.createSavedStateHandle(), aplikasiMyKass().container.repositoryIuran) }
        initializer { HomePengeluaranViewModel(aplikasiMyKass().container.repositoryPengeluaran) }
        initializer { EntryPengeluaranViewModel(aplikasiMyKass().container.repositoryPengeluaran, aplikasiMyKass().container.repositoryKategori) }
        initializer { EditPengeluaranViewModel(this.createSavedStateHandle(), aplikasiMyKass().container.repositoryPengeluaran, aplikasiMyKass().container.repositoryKategori ) }
        initializer { HomePembayaranViewModel(aplikasiMyKass().container.repositoryPembayaran) }
        initializer { DetailPembayaranViewModel(this.createSavedStateHandle(), aplikasiMyKass().container.repositoryPembayaran, aplikasiMyKass()) }
        initializer { ProfilViewModel(aplikasiMyKass().container.repositoryAuth) }
    }
}