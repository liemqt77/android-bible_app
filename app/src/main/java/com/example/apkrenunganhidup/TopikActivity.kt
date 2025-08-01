package com.example.apkrenunganhidup

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.model.Renungan
import com.example.apkrenunganhidup.model.RenunganData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.InputStreamReader

class TopicActivity : AppCompatActivity() {

    private lateinit var topicsListView: ListView
    private lateinit var searchView: SearchView
    private lateinit var adapter: ArrayAdapter<String>
    private val themaList = ArrayList<String>()       // Untuk menampilkan tema di ListView
    private val combinedRenungan = ArrayList<Renungan>()  // Untuk menyimpan semua renungan yang digabung

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_topic)

        // Inisialisasi komponen UI
        topicsListView = findViewById(R.id.topicsListView)
        searchView = findViewById(R.id.searchView)

        // Tombol untuk menambah tema baru
        val addThemeButton: Button = findViewById(R.id.addThemeButton)
        addThemeButton.setOnClickListener {
            val intent = Intent(this, AddThemeActivity::class.java)
            startActivity(intent)
        }

        // Memuat dan menggabungkan data dari file JSON dan tema pengguna
        loadAndCombineData()

        // Menampilkan data dalam ListView
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, themaList)
        topicsListView.adapter = adapter

        // Atur listener untuk SearchView untuk memfilter data
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filter.filter(newText)
                return true
            }
        })

        // Navigasi ke DetailActivity saat item dipilih
        topicsListView.setOnItemClickListener { _, _, position, _ ->
            // Mendapatkan data yang sesuai dengan item yang difilter
            val filteredThemaList = themaList.filter { it.contains(searchView.query, true) }
            val selectedThema = combinedRenungan.find { "${it.Thema}: ${it.Topik}" == filteredThemaList[position] }

            selectedThema?.let {
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("selectedThema", Gson().toJson(it))
                startActivity(intent)
            }
        }
    }

    // Fungsi untuk memuat data JSON dari beberapa file dan menggabungkannya
    private fun loadAndCombineData() {
        // Memuat tema bawaan dari JSON
        loadDefaultThemes()

        // Memuat tema yang dibuat pengguna dari SharedPreferences
        loadUserThemes()

        // Mengisi themaList dengan format "Thema: Topik" untuk ditampilkan di ListView
        themaList.addAll(combinedRenungan.map { "${it.Thema}: ${it.Topik}" })
    }

    // Memuat data bawaan dari file JSON
    private fun loadDefaultThemes() {
        val files = listOf(
            "renungan_sikap.json", "renungan_masa_depan.json", "renungan_hubungan.json",
            "renungan_keuangan.json", "renungan_motivasi.json", "renungan_ujian_hidup.json",
            "renungan_pengetahuan.json", "renungan_dosa_hal_negatif.json", "renungan_pribadi.json",
            "renungan_sosial.json", "renungan_iman.json", "renungan_klinis.json"
        )

        // Memuat setiap file JSON dan menggabungkan data
        for (file in files) {
            val jsonData = loadJSONFromAsset(file)
            val renunganData = Gson().fromJson(jsonData, RenunganData::class.java)
            combinedRenungan.addAll(renunganData.Renungan)
        }
    }

    // Memuat tema yang dibuat pengguna dari SharedPreferences
    private fun loadUserThemes() {
        val sharedPreferences = getSharedPreferences("user_themes", Context.MODE_PRIVATE)
        val gson = Gson()
        val existingThemesJson = sharedPreferences.getString("themes", "[]")
        val type = object : TypeToken<List<Renungan>>() {}.type
        val userThemes: List<Renungan> = gson.fromJson(existingThemesJson, type)

        // Menambahkan tema pengguna ke daftar renungan gabungan
        combinedRenungan.addAll(userThemes)
    }

    // Fungsi untuk memuat file JSON dari folder assets
    private fun loadJSONFromAsset(filename: String): String {
        val inputStream = assets.open(filename)
        val reader = InputStreamReader(inputStream)
        return reader.readText()
    }
}
