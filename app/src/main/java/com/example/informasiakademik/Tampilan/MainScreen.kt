package com.example.informasiakademik.Tampilan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.informasiakademik.viewModel.LaporanViewModel
import com.example.informasiakademik.viewModel.PesertaViewModel
import com.example.informasiakademik.viewModel.SiswaViewModel

@Composable
fun MainScreen(
    siswaViewModel: SiswaViewModel,
    pesertaViewModel: PesertaViewModel,
    laporanViewModel: LaporanViewModel // TAMBAHAN
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Data Siswa", "Kelulusan", "Laporan")

    Scaffold(
        topBar = {
            Column {
                Text(text = "Sistem Informasi Akademik", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(16.dp))
                TabRow(selectedTabIndex = selectedTabIndex) {
                    tabs.forEachIndexed { index, title ->
                        Tab(selected = selectedTabIndex == index, onClick = { selectedTabIndex = index }, text = { Text(title) })
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            when (selectedTabIndex) {
                0 -> SiswaScreen(viewModel = siswaViewModel)
                1 -> KelulusanScreen(viewModel = pesertaViewModel)
                2 -> LaporanScreen(viewModel = laporanViewModel)
            }
        }
    }
}