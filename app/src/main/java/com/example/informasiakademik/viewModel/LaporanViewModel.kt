package com.example.informasiakademik.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.informasiakademik.Database.LaporanDao
import com.example.informasiakademik.Database.ReportGagal
import com.example.informasiakademik.Database.ReportUjian
import com.example.informasiakademik.Database.Ujian
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class LaporanViewModel(private val dao: LaporanDao) : ViewModel() {
    val ujianByTanggal: StateFlow<List<Ujian>> = dao.getUjianByTanggal()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val reportUjian: StateFlow<List<ReportUjian>> = dao.getReportUjian()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val jumlahLulus: StateFlow<Int> = dao.getJumlahSiswaLulus()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val siswaGagal: StateFlow<List<ReportGagal>> = dao.getSiswaGagal()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}

class LaporanViewModelFactory(private val dao: LaporanDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LaporanViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LaporanViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}