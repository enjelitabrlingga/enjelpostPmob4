package com.example.enjelpostpmob4

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ShowAllActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var dao: WargaDao
    private lateinit var listView: ListView
    private lateinit var btnDeleteAll: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_show_all)


        db = AppDatabase.getDatabase(this)
        dao = db.wargaDao()


        listView = findViewById(R.id.list_view)
        btnDeleteAll = findViewById(R.id.btn_delete_all)


        val wargaList = dao.getAll()

        if (wargaList.isEmpty()) {
            Toast.makeText(this, "Belum ada data warga tersimpan.", Toast.LENGTH_SHORT).show()
        } else {

            val dataList = wargaList.map { warga ->
                """
                NIK: ${warga.nik}
                Nama: ${warga.nama}
                Alamat: ${warga.desa}, Kec. ${warga.kecamatan}, Kab. ${warga.kabupaten}
                RT/RW: ${warga.rt}/${warga.rw}
                Jenis Kelamin: ${warga.jenisKelamin}
                Status: ${warga.statusPernikahan}
                """.trimIndent()
            }

            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dataList)
            listView.adapter = adapter
        }

        btnDeleteAll.setOnClickListener {
            dao.deleteAll()
            Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
            finish() // Tutup activity agar saat dibuka lagi data sudah kosong
        }
    }
}
