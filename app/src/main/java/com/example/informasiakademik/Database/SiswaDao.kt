package com.example.informasiakademik.Database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SiswaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSiswa(siswa: Siswa)

    @Query("SELECT * FROM siswa_table ORDER BY nama ASC")
    fun getAllSiswa(): Flow<List<Siswa>>

    @Update
    suspend fun updateSiswa(siswa: Siswa)

    @Delete
    suspend fun deleteSiswa(siswa: Siswa)

    @Query("SELECT COUNT(*) FROM siswa_table WHERE nis = :searchNis")
    suspend fun cekNisAda(searchNis: String): Int



}