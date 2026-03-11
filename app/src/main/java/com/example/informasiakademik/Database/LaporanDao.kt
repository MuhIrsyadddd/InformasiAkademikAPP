package com.example.informasiakademik.Database

import androidx.room.Dao
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

data class ReportUjian(
    val nama_ujian: String,
    val nama_matpel: String,
    val tanggal: Long,
    val jumlah_peserta: Int
)


data class ReportGagal(
    val nama_siswa: String,
    val nama_matpel: String,
    val nilai: Double
)

@Dao
interface LaporanDao {

    @Query("SELECT * FROM ujian_table ORDER BY tanggal DESC")
    fun getUjianByTanggal(): Flow<List<Ujian>>

    @Query("""
        SELECT u.nama_ujian, m.nama_matpel, u.tanggal, COUNT(p.id_peserta) as jumlah_peserta 
        FROM ujian_table u 
        INNER JOIN matpel_table m ON u.id_matpel = m.id_matpel 
        LEFT JOIN peserta_table p ON u.id_ujian = p.id_ujian 
        GROUP BY u.id_ujian
    """)
    fun getReportUjian(): Flow<List<ReportUjian>>

    @Query("SELECT COUNT(DISTINCT nis_peserta) FROM peserta_table WHERE is_lulus = 1")
    fun getJumlahSiswaLulus(): Flow<Int>

    @Query("""
        SELECT s.nama as nama_siswa, m.nama_matpel, p.nilai 
        FROM peserta_table p 
        INNER JOIN siswa_table s ON p.nis_peserta = s.nis 
        INNER JOIN ujian_table u ON p.id_ujian = u.id_ujian 
        INNER JOIN matpel_table m ON u.id_matpel = m.id_matpel 
        WHERE p.is_lulus = 0
    """)
    fun getSiswaGagal(): Flow<List<ReportGagal>>
}