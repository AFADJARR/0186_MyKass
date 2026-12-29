package com.example.mykass.viewmodel.pengeluaran

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mykass.modeldata.KategoriPengeluaran
import com.example.mykass.modeldata.Pengeluaran
import com.example.mykass.repositori.RepositoryKategori
import com.example.mykass.repositori.RepositoryPengeluaran
import kotlinx.coroutines.launch
import java.time.LocalDate

data class UIStateFormPengeluaran(
    val judul: String = "",
    val jumlah: String = "",
    val tanggal: String = "",
    val idKategori: Int = 0,
    val catatan: String = "",
    val daftarKategori: List<KategoriPengeluaran> = emptyList(),
    val sedangMemuat: Boolean = true,
    val sedangMenyimpan: Boolean = false,
    val pesanError: String? = null
)

fun validasiPengeluaran(s: UIStateFormPengeluaran): String? {
    if (s.judul.isBlank() || s.jumlah.isBlank() || s.tanggal.isBlank()) {
        return "Judul, jumlah, dan tanggal wajib diisi"
    }
    if (s.idKategori == 0) return "Pilih kategori terlebih dahulu"
    val jumlah = s.jumlah.toIntOrNull()
    if (jumlah == null || jumlah <= 0) return "Jumlah harus lebih dari 0"
    return null
}

class EntryPengeluaranViewModel(
    private val repositoryPengeluaran: RepositoryPengeluaran,
    private val repositoryKategori: RepositoryKategori
) : ViewModel() {

    var uiState by mutableStateOf(UIStateFormPengeluaran(tanggal = LocalDate.now().toString()))
        private set

    init {
        viewModelScope.launch {
            uiState = try {
                uiState.copy(daftarKategori = repositoryKategori.getKategori(), sedangMemuat = false)
            } catch (e: Exception) {
                uiState.copy(sedangMemuat = false, pesanError = e.message ?: "Gagal memuat kategori")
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
                repositoryPengeluaran.tambahPengeluaran(
                    Pengeluaran(
                        idKategori = uiState.idKategori,
                        judul = uiState.judul.trim(),
                        jumlah = uiState.jumlah.toInt(),
                        tanggal = uiState.tanggal,
                        catatan = uiState.catatan.trim().ifBlank { null }
                    )
                )
                onBerhasil()
            } catch (e: Exception) {
                uiState = uiState.copy(pesanError = e.message ?: "Gagal menyimpan pengeluaran")
            } finally {
                uiState = uiState.copy(sedangMenyimpan = false)
            }
        }
    }
}