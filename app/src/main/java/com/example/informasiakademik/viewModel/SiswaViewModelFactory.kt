package com.example.informasiakademik.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.informasiakademik.Database.SiswaDao

class SiswaViewModelFactory(private val dao: SiswaDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SiswaViewModel::class.java)){
            @Suppress("UNCHECKED_CAST")
            return SiswaViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}