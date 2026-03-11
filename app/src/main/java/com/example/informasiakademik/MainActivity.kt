package com.example.informasiakademik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.informasiakademik.Database.AkademikDatabase
import com.example.informasiakademik.Tampilan.MainScreen
import com.example.informasiakademik.viewModel.LaporanViewModel
import com.example.informasiakademik.viewModel.LaporanViewModelFactory
import com.example.informasiakademik.viewModel.PesertaViewModel
import com.example.informasiakademik.viewModel.PesertaViewModelFactory
import com.example.informasiakademik.viewModel.SiswaViewModel
import com.example.informasiakademik.viewModel.SiswaViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AkademikDatabase.getDatabase(this)
        val siswaDao = database.siswaDao()
        val pesertaDao = database.pesertaDao()


        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

                    val siswaViewModel: SiswaViewModel = viewModel(factory = SiswaViewModelFactory(
                        database.siswaDao()
                    )
                    )
                    val pesertaViewModel: PesertaViewModel = viewModel(factory = PesertaViewModelFactory(
                        database.pesertaDao(),
                        database.siswaDao()
                    )
                    )

                    val laporanViewModel: LaporanViewModel = viewModel(factory = LaporanViewModelFactory(
                        database.laporanDao()
                    )
                    )

                    MainScreen(
                        siswaViewModel = siswaViewModel,
                        pesertaViewModel = pesertaViewModel,
                        laporanViewModel = laporanViewModel
                    )
                }
            }
        }
    }
}