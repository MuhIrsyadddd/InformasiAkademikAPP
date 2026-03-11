package com.example.informasiakademik.Database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UjianDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMatpel(matpel: MataPelajaran)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUjian(ujian: Ujian)

    @Query("SELECT COUNT(*) FROM ujian_table")
    suspend fun getJumlahUjian(): Int
}