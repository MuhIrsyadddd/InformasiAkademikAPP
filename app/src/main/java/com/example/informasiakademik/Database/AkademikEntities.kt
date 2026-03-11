package com.example.informasiakademik.Database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey


@Entity(tableName = "matpel_table")
data class MataPelajaran(
    @PrimaryKey(autoGenerate = true)
    val id_matpel: Int = 0,
    val nama_matpel: String
)

@Entity(
    tableName = "ujian_table",
    foreignKeys = [
        ForeignKey(
            entity = MataPelajaran::class,
            parentColumns = ["id_matpel"],
            childColumns = ["id_matpel"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Ujian(
    @PrimaryKey(autoGenerate = true)
    val id_ujian: Int = 0,
    val nama_ujian: String,
    val id_matpel: Int,
    val tanggal: Long
)


@Entity(
    tableName = "peserta_table",
    foreignKeys = [
        ForeignKey(
            entity = Ujian::class,
            parentColumns = ["id_ujian"],
            childColumns = ["id_ujian"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Siswa::class,
            parentColumns = ["nis"],
            childColumns = ["nis_peserta"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Peserta(
    @PrimaryKey(autoGenerate = true)
    val id_peserta: Int = 0,
    val id_ujian: Int,
    val nis_peserta: String,


    val nilai: Double = 0.0,
    val is_lulus: Boolean = false
)