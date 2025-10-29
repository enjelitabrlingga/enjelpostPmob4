package com.example.enjelpostpmob4

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.enjelpostpmob4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding


    private lateinit var db: AppDatabase
    private lateinit var dao: WargaDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        db = AppDatabase.getDatabase(this)
        dao = db.wargaDao()


        val statusOptions = listOf("Belum Menikah", "Menikah", "Cerai Hidup", "Cerai Mati")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusOptions)
        binding.statusPernikahan.adapter = spinnerAdapter


        binding.simpan.setOnClickListener {
            val nama = binding.fullname.text.toString().trim()
            val nik = binding.nik.text.toString().trim()
            val kabupaten = binding.kabupaten.text.toString().trim()
            val kecamatan = binding.kecamatan.text.toString().trim()
            val desa = binding.desa.text.toString().trim()
            val rt = binding.rt.text.toString().trim()
            val rw = binding.rw.text.toString().trim()
            val status = binding.statusPernikahan.selectedItem.toString()
            val jkId = binding.jk.checkedRadioButtonId


            if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() ||
                kecamatan.isEmpty() || desa.isEmpty() || rt.isEmpty() ||
                rw.isEmpty() || jkId == -1) {
                Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (nik.length != 16) {
                Toast.makeText(this, "NIK harus 16 digit!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!rt.all { it.isDigit() } || !rw.all { it.isDigit() }) {
                Toast.makeText(this, "RT dan RW harus berupa angka!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val jk = findViewById<RadioButton>(jkId).text.toString()


            val warga = Warga(
                nik = nik,
                nama = nama,
                kabupaten = kabupaten,
                kecamatan = kecamatan,
                desa = desa,
                rt = rt,
                rw = rw,
                jenisKelamin = jk,
                statusPernikahan = status
            )

            Thread {
                dao.insert(warga)
                runOnUiThread {
                    Toast.makeText(this, "Data warga berhasil disimpan!", Toast.LENGTH_SHORT).show()
                }
            }.start()
        }


        binding.reset.setOnClickListener {
            binding.fullname.text.clear()
            binding.nik.text.clear()
            binding.kabupaten.text.clear()
            binding.kecamatan.text.clear()
            binding.desa.text.clear()
            binding.rt.text.clear()
            binding.rw.text.clear()
            binding.jk.clearCheck()
            binding.statusPernikahan.setSelection(0)
            Toast.makeText(this, "Form berhasil direset!", Toast.LENGTH_SHORT).show()
        }


        binding.btnShowAll.setOnClickListener {
            val intent = Intent(this, ShowAllActivity::class.java)
            startActivity(intent)
        }
    }
}
