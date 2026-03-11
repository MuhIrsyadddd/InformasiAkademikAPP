package com.example.informasiakademik.Database

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "siswa_table")
data class Siswa(
    @PrimaryKey
    val nis: String,
    val nama: String,
    val alamat: String
)