package com.example.enjelpostpmob4

import android.content.Context
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase

@Entity(tableName = "warga")
data class Warga(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0,

    @ColumnInfo(name = "nik")
    var nik: String,

    @ColumnInfo(name = "nama")
    var nama: String,

    @ColumnInfo(name = "kabupaten")
    var kabupaten: String,

    @ColumnInfo(name = "kecamatan")
    var kecamatan: String,

    @ColumnInfo(name = "desa")
    var desa: String,

    @ColumnInfo(name = "rt")
    var rt: String,

    @ColumnInfo(name = "rw")
    var rw: String,

    @ColumnInfo(name = "jenis_kelamin")
    var jenisKelamin: String,

    @ColumnInfo(name = "status_pernikahan")
    var statusPernikahan: String
)
@Dao
interface WargaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(warga: Warga)

    @Query("SELECT * FROM warga")
    fun getAll(): List<Warga>

    @Query("DELETE FROM warga")
    fun deleteAll()
}

@Database(entities = [Warga::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun wargaDao(): WargaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "warga_database"
                )
                    .allowMainThreadQueries() // biar bisa dipanggil langsung tanpa coroutine
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}