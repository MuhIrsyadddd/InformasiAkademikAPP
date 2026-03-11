package com.example.informasiakademik.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.informasiakademik.Database.Siswa
import com.example.informasiakademik.Database.SiswaDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SiswaViewModel(private val dao: SiswaDao) : ViewModel() {

    val semuaSiswa: StateFlow<List<Siswa>> = dao.getAllSiswa()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun simpanSiswa(siswa: Siswa, isEdit: Boolean){
        viewModelScope.launch {
            if (isEdit){
                dao.updateSiswa(siswa)
            } else {
                dao.insertSiswa(siswa)
            }
        }
    }

    fun hapusSiswa(siswa: Siswa){
        viewModelScope.launch {
            dao.deleteSiswa(siswa)
        }
    }


}