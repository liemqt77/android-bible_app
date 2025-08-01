package com.example.apkrenunganhidup

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.databinding.ActivityAyatListBinding
import android.widget.ArrayAdapter

class AyatListActivity : AppCompatActivity() {

    // Deklarasi binding untuk View Binding
    private lateinit var binding: ActivityAyatListBinding
    private lateinit var ayatList: List<Ayat>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi binding
        binding = ActivityAyatListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mendapatkan data kitab dan pasal dari intent
        val bookName = intent.getStringExtra("BOOK_NAME")
        val chapter = intent.getIntExtra("CHAPTER", 1)

        // Menampilkan judul (Kitab X, Pasal Y) di TextView
        binding.ayatListTitle.text = "Kitab $bookName, Pasal $chapter"

        // Load data JSON dari file
        val jsonString = loadJSONFromAsset(this, "indo_tb.json")
        ayatList = parseBibleJSON(jsonString)

        // Filter ayat berdasarkan kitab dan pasal
        val filteredAyat = ayatList.filter { it.bookName == bookName && it.chapter == chapter }

        // Tampilkan ayat-ayat di ListView menggunakan ArrayAdapter
        val ayatTexts: List<String> = filteredAyat.map { "Ayat ${it.verse}: ${it.text}" }
        val adapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, ayatTexts)
        binding.listAyat.adapter = adapter
    }
}
