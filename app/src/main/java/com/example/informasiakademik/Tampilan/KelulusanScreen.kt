package com.example.informasiakademik.Tampilan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.informasiakademik.Database.Peserta
import com.example.informasiakademik.viewModel.PesertaViewModel

@Composable
fun KelulusanScreen(viewModel: PesertaViewModel) {
    val listPeserta by viewModel.semuaPeserta.collectAsState()

    var inputNisDummy by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        Card(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
            Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = inputNisDummy,
                    onValueChange = { inputNisDummy = it },
                    label = { Text("Ketik NIS Siswa yg udh ada") },
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {
                    if (inputNisDummy.isNotBlank()) {
                        viewModel.tambahPesertaDummy(inputNisDummy)
                        inputNisDummy = ""
                    }
                }) {
                    Text("Jadikan Peserta")
                }
            }
        }

        // 2. Panggil UI Utamanya
        KelulusanContent(
            listPeserta = listPeserta,
            onSimpanNilai = { peserta, nilai ->
                viewModel.inputNilaiDanTentukanKelulusan(peserta, nilai)
            }
        )
    }
}

@Composable
fun KelulusanContent(
    listPeserta: List<Peserta>,
    onSimpanNilai: (Peserta, Double) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text(text = "Penilaian Ujian & Kelulusan", style = MaterialTheme.typography.headlineSmall)
        Text(text = "Syarat Lulus (KKM) = 75", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(listPeserta) { peserta ->
                PesertaItemCard(peserta = peserta, onSimpanNilai = onSimpanNilai)
            }
        }
    }
}


@Composable
fun PesertaItemCard(
    peserta: Peserta,
    onSimpanNilai: (Peserta, Double) -> Unit
) {
    var inputNilai by remember { mutableStateOf("") }

    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "NIS: ${peserta.nis_peserta}", fontWeight = FontWeight.Bold)
                    Text(text = "ID Ujian: ${peserta.id_ujian}", style = MaterialTheme.typography.bodySmall)
                }

                if (peserta.nilai > 0.0) {
                    val statusColor = if (peserta.is_lulus) Color(0xFF4CAF50) else Color(0xFFF44336) // Hijau jika lulus, Merah jika gagal
                    val statusText = if (peserta.is_lulus) "LULUS" else "GAGAL"

                    Box(
                        modifier = Modifier
                            .background(color = statusColor.copy(alpha = 0.2f), shape = RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = statusText,
                            color = statusColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- Form Input Nilai ---
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = if (peserta.nilai > 0.0 && inputNilai.isEmpty()) peserta.nilai.toString() else inputNilai,
                    onValueChange = { inputNilai = it },
                    label = { Text("Input Nilai") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f).height(60.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        // Ubah teks menjadi angka (Double), lalu proses
                        val nilaiDouble = inputNilai.toDoubleOrNull()
                        if (nilaiDouble != null) {
                            onSimpanNilai(peserta, nilaiDouble)
                        }
                    },
                    modifier = Modifier.height(60.dp)
                ) {
                    Text("Proses")
                }
            }
        }
    }
}

// 4. BAGIAN PREVIEW UNTUK MELIHAT HASILNYA
@Preview(showBackground = true)
@Composable
fun KelulusanScreenPreview() {
    // Data dummy untuk melihat skenario berbeda
    var dummyPeserta by remember {
        mutableStateOf(
            listOf(
                // Peserta 1: Belum dinilai
                Peserta(
                    id_peserta = 1,
                    id_ujian = 101,
                    nis_peserta = "1001",
                    nilai = 0.0,
                    is_lulus = false
                ),
                Peserta(
                    id_peserta = 2,
                    id_ujian = 101,
                    nis_peserta = "1002",
                    nilai = 85.0,
                    is_lulus = true
                ),
                Peserta(
                    id_peserta = 3,
                    id_ujian = 101,
                    nis_peserta = "1003",
                    nilai = 60.0,
                    is_lulus = false
                )
            )
        )
    }

    MaterialTheme {
        KelulusanContent(
            listPeserta = dummyPeserta,
            onSimpanNilai = { peserta, nilaiBaru ->
                val isLulus = nilaiBaru >= 75.0
                val index = dummyPeserta.indexOf(peserta)

                if (index != -1) {
                    val newList = dummyPeserta.toMutableList()
                    newList[index] = peserta.copy(nilai = nilaiBaru, is_lulus = isLulus)
                    dummyPeserta = newList
                }
            }
        )
    }
}