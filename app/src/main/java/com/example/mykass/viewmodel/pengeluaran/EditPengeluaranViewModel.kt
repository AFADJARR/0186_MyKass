package com.example.mykass.viewmodel.pengeluaran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.Pengeluaran
import com.example.mykass.repositori.RepositoryKategori
import com.example.mykass.repositori.RepositoryPengeluaran
import com.example.mykass.uiicontroller.route.DestinasiEditPengeluaran
import kotlinx.coroutines.launch

class EditPengeluaranViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryPengeluaran: RepositoryPengeluaran,
    private val repositoryKategori: RepositoryKategori
) : ViewModel() {

    private val idPengeluaran: Int = checkNotNull(savedStateHandle[DestinasiEditPengeluaran.argId])

    var uiState by mutableStateOf(UIStateFormPengeluaran())
        private set

    init {
        viewModelScope.launch {
            uiState = try {
                val data = repositoryPengeluaran.getPengeluaranById(idPengeluaran)
                val kategori = repositoryKategori.getKategori()
                uiState.copy(
                    judul = data.judul,
                    jumlah = data.jumlah.toString(),
                    tanggal = data.tanggal,
                    idKategori = data.idKategori,
                    catatan = data.catatan ?: "",
                    daftarKategori = kategori,
                    sedangMemuat = false
                )
            } catch (e: Exception) {
                uiState.copy(
                    sedangMemuat = false,
                    pesanError = e.message ?: "Gagal memuat pengeluaran"
                )
            }
        }
    }
}