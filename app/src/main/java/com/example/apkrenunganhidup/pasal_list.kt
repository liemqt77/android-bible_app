package com.example.apkrenunganhidup

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.databinding.ActivityPasalListBinding

class PasalListActivity : AppCompatActivity() {

    // Deklarasi binding untuk View Binding
    private lateinit var binding: ActivityPasalListBinding

    // Peta jumlah pasal untuk setiap kitab
    private val chapterCountMap = mapOf(
        "Kejadian" to 50,
        "Keluaran" to 40,
        "Imamat" to 27,
        "Bilangan" to 36,
        "Ulangan" to 34,
        "Yosua" to 24,
        "Hakim-hakim" to 21,
        "Rut" to 4,
        "1 Samuel" to 31,
        "2 Samuel" to 24,
        "1 Raja-raja" to 22,
        "2 Raja-raja" to 25,
        "1 Tawarikh" to 29,
        "2 Tawarikh" to 36,
        "Ezra" to 10,
        "Nehemia" to 13,
        "Ester" to 10,
        "Ayub" to 42,
        "Mazmur" to 150,
        "Amsal" to 31,
        "Pengkhotbah" to 12,
        "Kidung Agung" to 8,
        "Yesaya" to 66,
        "Yeremia" to 52,
        "Ratapan" to 5,
        "Yehezkiel" to 48,
        "Daniel" to 12,
        "Hosea" to 14,
        "Yoel" to 3,
        "Amos" to 9,
        "Obaja" to 1,
        "Yunus" to 4,
        "Mikha" to 7,
        "Nahum" to 3,
        "Habakuk" to 3,
        "Zefanya" to 3,
        "Hagai" to 2,
        "Zakharia" to 14,
        "Maleakhi" to 4,
        "Matius" to 28,
        "Markus" to 16,
        "Lukas" to 24,
        "Yohanes" to 21,
        "Kisah Rasul-rasul" to 28,
        "Roma" to 16,
        "1 Korintus" to 16,
        "2 Korintus" to 13,
        "Galatia" to 6,
        "Efesus" to 6,
        "Filipi" to 4,
        "Kolose" to 4,
        "1 Tesalonika" to 5,
        "2 Tesalonika" to 3,
        "1 Timotius" to 6,
        "2 Timotius" to 4,
        "Titus" to 3,
        "Filemon" to 1,
        "Ibrani" to 13,
        "Yakobus" to 5,
        "1 Petrus" to 5,
        "2 Petrus" to 3,
        "1 Yohanes" to 5,
        "2 Yohanes" to 1,
        "3 Yohanes" to 1,
        "Yudas" to 1,
        "Wahyu" to 22
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi View Binding
        binding = ActivityPasalListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mendapatkan nama kitab dari intent
        val bookName = intent.getStringExtra("BOOK_NAME")

        // Menampilkan nama kitab di TextView
        binding.textViewKitab.text = "Kitab: $bookName"

        // Mendapatkan jumlah pasal dari peta
        val jumlahPasal = chapterCountMap[bookName] ?: 0 // Default ke 0 jika kitab tidak ditemukan
        val pasalList = (1..jumlahPasal).map { "Pasal $it" }

        // Menampilkan daftar pasal dalam ListView menggunakan ArrayAdapter
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, pasalList)
        binding.listPasal.adapter = adapter

        // Handle item klik pada ListView
        binding.listPasal.setOnItemClickListener { _, _, position, _ ->
            val selectedPasal = position + 1 // Pasal dimulai dari 1
            val intent = Intent(this, AyatListActivity::class.java)
            intent.putExtra("BOOK_NAME", bookName)
            intent.putExtra("CHAPTER", selectedPasal) // Kirim nomor pasal
            startActivity(intent)
        }
    }
}
