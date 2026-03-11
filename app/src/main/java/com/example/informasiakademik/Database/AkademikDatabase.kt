package com.example.informasiakademik.Database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Siswa::class, MataPelajaran::class, Ujian::class, Peserta::class],
    version = 2,
    exportSchema = false
)
abstract class AkademikDatabase : RoomDatabase() {

    abstract fun siswaDao(): SiswaDao
    abstract fun pesertaDao(): PesertaDao
    abstract fun ujianDao(): UjianDao
    // TAMBAHKAN BARIS INI
    abstract fun laporanDao(): LaporanDao

    companion object {
        @Volatile
        private var INSTANCE: AkademikDatabase? = null

        fun getDatabase(context: Context): AkademikDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AkademikDatabase::class.java,
                    "akademik_database"
                )
                    .fallbackToDestructiveMigration()

                    .addCallback(DatabaseCallback())
                    .build()

                INSTANCE = instance
                instance
            }
        }


        private class DatabaseCallback : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        isiDataAwalUjian(database.ujianDao())
                    }
                }
            }

            suspend fun isiDataAwalUjian(ujianDao: UjianDao) {
                ujianDao.insertMatpel(MataPelajaran(id_matpel = 1, nama_matpel = "Matematika"))

                ujianDao.insertUjian(
                    Ujian(
                        id_ujian = 1,
                        nama_ujian = "Ujian Tengah Semester",
                        id_matpel = 1,
                        tanggal = System.currentTimeMillis()
                    )
                )
            }
        }
    }
}