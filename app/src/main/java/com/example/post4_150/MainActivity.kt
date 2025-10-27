package com.example.post4_150

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etNIK: EditText
    private lateinit var etKabupaten: EditText
    private lateinit var etKecamatan: EditText
    private lateinit var etDesa: EditText
    private lateinit var etRT: EditText
    private lateinit var etRW: EditText
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var spStatus: Spinner
    private lateinit var tvDaftar: TextView
    private lateinit var btnSimpan: Button
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hubungkan komponen ke variabel
        etNama = findViewById(R.id.etNama)
        etNIK = findViewById(R.id.etNIK)
        etKabupaten = findViewById(R.id.etKabupaten)
        etKecamatan = findViewById(R.id.etKecamatan)
        etDesa = findViewById(R.id.etDesa)
        etRT = findViewById(R.id.etRT)
        etRW = findViewById(R.id.etRW)
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin)
        spStatus = findViewById(R.id.spStatus)
        tvDaftar = findViewById(R.id.tvDaftar)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnReset = findViewById(R.id.btnReset)

        // Data untuk Spinner
        val statusList = arrayOf("Belum Menikah", "Menikah", "Cerai Hidup", "Cerai Mati")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spStatus.adapter = adapter

        // Tombol Simpan
        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val nik = etNIK.text.toString()
            val kab = etKabupaten.text.toString()
            val kec = etKecamatan.text.toString()
            val desa = etDesa.text.toString()
            val rt = etRT.text.toString()
            val rw = etRW.text.toString()

            val selectedId = rgJenisKelamin.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Pilih jenis kelamin!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val rb = findViewById<RadioButton>(selectedId)
            val jk = rb.text.toString()
            val status = spStatus.selectedItem.toString()

            val data = """
                Nama: $nama
                NIK: $nik
                Alamat: $desa, Kec. $kec, Kab. $kab, RT/RW: $rt/$rw
                Jenis Kelamin: $jk
                Status: $status
            """.trimIndent()

            tvDaftar.text = "Daftar Warga Negara:\n$data"
            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
        }

        // Tombol Reset
        btnReset.setOnClickListener {
            etNama.text.clear()
            etNIK.text.clear()
            etKabupaten.text.clear()
            etKecamatan.text.clear()
            etDesa.text.clear()
            etRT.text.clear()
            etRW.text.clear()
            rgJenisKelamin.clearCheck()
            spStatus.setSelection(0)
            tvDaftar.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."

            Toast.makeText(this@MainActivity, "Berhasil di reset", Toast.LENGTH_SHORT).show()
        }
    }
}
