package com.example.informasiakademik.Tampilan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.informasiakademik.Database.Siswa
import com.example.informasiakademik.viewModel.SiswaViewModel


@Composable
fun SiswaScreen(viewModel: SiswaViewModel) {
    val listSiswa by viewModel.semuaSiswa.collectAsState()

    SiswaContent(
        listSiswa = listSiswa,
        onSimpanClick = { siswa, isEditing ->
            viewModel.simpanSiswa(siswa, isEditing)
        },
        onHapusClick = { siswa ->
            viewModel.hapusSiswa(siswa)
        }
    )
}


@Composable
fun SiswaContent(
    listSiswa: List<Siswa>,
    onSimpanClick: (Siswa, Boolean) -> Unit,
    onHapusClick: (Siswa) -> Unit
) {
    var nis by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var isEditing by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text(text = "Data Siswa", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = nis,
            onValueChange = { nis = it },
            label = { Text("NIS") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isEditing
        )
        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = alamat,
            onValueChange = { alamat = it },
            label = { Text("Alamat") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (nis.isNotBlank() && nama.isNotBlank()) {
                    onSimpanClick(Siswa(nis, nama, alamat), isEditing)
                    // Reset form
                    nis = ""
                    nama = ""
                    alamat = ""
                    isEditing = false
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isEditing) "Update Data" else "Simpan Data")
        }

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(16.dp))


        Text(text = "Daftar Siswa", style = MaterialTheme.typography.titleMedium)

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(listSiswa) { siswa ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = siswa.nama, style = MaterialTheme.typography.bodyLarge)
                            Text(text = "NIS: ${siswa.nis}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = siswa.alamat, style = MaterialTheme.typography.bodySmall)
                        }

                        Row {
                            IconButton(onClick = {
                                nis = siswa.nis
                                nama = siswa.nama
                                alamat = siswa.alamat
                                isEditing = true
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Edit")
                            }
                            IconButton(onClick = {
                                onHapusClick(siswa)
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = "Hapus")
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun SiswaScreenPreview() {

    val dummyData = listOf(
        Siswa(nis = "10121752", nama = "Muhamad Irsyad Nurdin", alamat = "Jl. Palem"),
        Siswa(nis = "10121972", nama = "Kotlin", alamat = "Jl. Andro"),
        Siswa(nis = "10121892", nama = "Jetpack", alamat = "Jl.Compose")
    )


    MaterialTheme {
        SiswaContent(
            listSiswa = dummyData,
            onSimpanClick = { _, _ ->  },
            onHapusClick = { _ ->  }
        )
    }
}