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
                uiState.copy(sedangMemuat = false, pesanError = e.message ?: "Gagal memuat pengeluaran")
            }
        }
    }

    fun ubahJudul(nilai: String) { uiState = uiState.copy(judul = nilai, pesanError = null) }
    fun ubahJumlah(nilai: String) { uiState = uiState.copy(jumlah = nilai.filter { it.isDigit() }, pesanError = null) }
    fun ubahTanggal(nilai: String) { uiState = uiState.copy(tanggal = nilai, pesanError = null) }
    fun ubahKategori(id: Int) { uiState = uiState.copy(idKategori = id, pesanError = null) }
    fun ubahCatatan(nilai: String) { uiState = uiState.copy(catatan = nilai, pesanError = null) }

    fun simpan(onBerhasil: () -> Unit) {
        val galat = validasiPengeluaran(uiState)
        if (galat != null) {
            uiState = uiState.copy(pesanError = galat)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(sedangMenyimpan = true, pesanError = null)
            try {
                repositoryPengeluaran.ubahPengeluaran(
                    idPengeluaran,
                    Pengeluaran(
                        idPengeluaran = idPengeluaran,
                        idKategori = uiState.idKategori,
                        judul = uiState.judul.trim(),
                        jumlah = uiState.jumlah.toInt(),
                        tanggal = uiState.tanggal,
                        catatan = uiState.catatan.trim().ifBlank { null }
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