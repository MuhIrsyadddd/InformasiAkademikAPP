package com.example.informasiakademik.Tampilan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.informasiakademik.viewModel.LaporanViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatTanggal(millis: Long): String {
    val formatter = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
    return formatter.format(Date(millis))
}

@Composable
fun LaporanScreen(viewModel: LaporanViewModel) {
    val ujianByTanggal by viewModel.ujianByTanggal.collectAsState()
    val reportUjian by viewModel.reportUjian.collectAsState()
    val jumlahLulus by viewModel.jumlahLulus.collectAsState()
    val siswaGagal by viewModel.siswaGagal.collectAsState()

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
        .verticalScroll(rememberScrollState())
    ) {
        Text("a. Ujian berdasarkan Tanggal", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        ujianByTanggal.forEach { ujian ->
            Text("- ${ujian.nama_ujian} (${formatTanggal(ujian.tanggal)})", style = MaterialTheme.typography.bodyMedium)
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text("b. Nama Ujian, Matpel, Tgl, Jml Peserta", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        reportUjian.forEach { report ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Ujian: ${report.nama_ujian}", fontWeight = FontWeight.Bold)
                    Text("Mata Pelajaran: ${report.nama_matpel}", style = MaterialTheme.typography.bodyMedium)
                    Text("Tanggal: ${formatTanggal(report.tanggal)}", style = MaterialTheme.typography.bodyMedium)
                    Text("Jumlah Peserta: ${report.jumlah_peserta} Siswa", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text("c. Jumlah Siswa Lulus", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)), modifier = Modifier.fillMaxWidth()) {
            Text("Total Siswa Lulus (Semua Ujian): $jumlahLulus Siswa", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text("d. Siswa Tidak Lulus & Mata Pelajaran", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        if (siswaGagal.isEmpty()) {
            Text("Tidak ada data / Semua lulus!", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        } else {
            siswaGagal.forEach { gagal ->
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)), modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("${gagal.nama_siswa} (Nilai: ${gagal.nilai})", fontWeight = FontWeight.Bold, color = Color.Red)
                        Text("Gagal pada Matpel: ${gagal.nama_matpel}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
    }
}