package com.example.informasiakademik.Database


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PesertaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPeserta(peserta: Peserta)

    @Update
    suspend fun updatePeserta(peserta: Peserta)

    @Query("SELECT * FROM peserta_table WHERE id_ujian = :idUjian")
    suspend fun getPesertaByUjian(idUjian: Int): List<Peserta>

    @Query("SELECT * FROM peserta_table")
    fun getAllPeserta(): Flow<List<Peserta>>
}