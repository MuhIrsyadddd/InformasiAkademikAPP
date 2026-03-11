package com.example.informasiakademik.viewModel

import android.util.Log // Tambahkan ini
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.informasiakademik.Database.Peserta
import com.example.informasiakademik.Database.PesertaDao
import com.example.informasiakademik.Database.SiswaDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PesertaViewModel(
    private val pesertaDao: PesertaDao,
    private val siswaDao: SiswaDao
) : ViewModel() {

    val semuaPeserta: StateFlow<List<Peserta>> = pesertaDao.getAllPeserta()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun inputNilaiDanTentukanKelulusan(peserta: Peserta, nilaiInput: Double) {
        viewModelScope.launch {
            val statusLulus = nilaiInput >= 75.0
            val pesertaUpdate = peserta.copy(nilai = nilaiInput, is_lulus = statusLulus)
            pesertaDao.updatePeserta(pesertaUpdate)
        }
    }

    fun tambahPesertaDummy(nisSiswa: String) {
        viewModelScope.launch {
            try {
                val jumlahSiswa = siswaDao.cekNisAda(nisSiswa)

                if (jumlahSiswa > 0) {
                    // 2. Jika ADA, baru kita masukkan jadi Peserta
                    val pesertaBaru = Peserta(id_ujian = 1, nis_peserta = nisSiswa)
                    pesertaDao.insertPeserta(pesertaBaru)
                    Log.d("Kelulusan", "Berhasil mendaftarkan peserta dengan NIS: $nisSiswa")
                } else {
                    Log.e("Kelulusan", "GAGAL: NIS $nisSiswa tidak ditemukan di Data Siswa!")
                }
            } catch (e: Exception) {
                Log.e("Kelulusan", "Error Database: ${e.message}")
            }
        }
    }
}