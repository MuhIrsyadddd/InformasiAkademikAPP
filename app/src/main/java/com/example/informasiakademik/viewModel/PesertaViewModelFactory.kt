package com.example.informasiakademik.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.informasiakademik.Database.PesertaDao
import com.example.informasiakademik.Database.SiswaDao

class PesertaViewModelFactory(
    private val pesertaDao: PesertaDao,
    private val siswaDao: SiswaDao
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PesertaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PesertaViewModel(pesertaDao, siswaDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}