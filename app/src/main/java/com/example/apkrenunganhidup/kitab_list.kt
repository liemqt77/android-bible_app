package com.example.apkrenunganhidup

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.databinding.ActivityKitabListBinding
import android.widget.ArrayAdapter

class KitabListActivity : AppCompatActivity() {

    // Deklarasi View Binding
    private lateinit var binding: ActivityKitabListBinding

    // Daftar lengkap kitab PL dan PB
    private val plBooks = listOf(
        "Kejadian", "Keluaran", "Imamat", "Bilangan", "Ulangan", "Yosua", "Hakim-hakim", "Rut",
        "1 Samuel", "2 Samuel", "1 Raja-raja", "2 Raja-raja", "1 Tawarikh", "2 Tawarikh", "Ezra",
        "Nehemia", "Ester", "Ayub", "Mazmur", "Amsal", "Pengkhotbah", "Kidung Agung", "Yesaya",
        "Yeremia", "Ratapan", "Yehezkiel", "Daniel", "Hosea", "Yoel", "Amos", "Obaja", "Yunus",
        "Mikha", "Nahum", "Habakuk", "Zefanya", "Hagai", "Zakharia", "Maleakhi"
    )

    private val pbBooks = listOf(
        "Matius", "Markus", "Lukas", "Yohanes", "Kisah Rasul-rasul", "Roma", "1 Korintus", "2 Korintus",
        "Galatia", "Efesus", "Filipi", "Kolose", "1 Tesalonika", "2 Tesalonika", "1 Timotius", "2 Timotius",
        "Titus", "Filemon", "Ibrani", "Yakobus", "1 Petrus", "2 Petrus", "1 Yohanes", "2 Yohanes", "3 Yohanes",
        "Yudas", "Wahyu"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi binding
        binding = ActivityKitabListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mendapatkan data perjanjian dari Intent
        val perjanjian = intent.getStringExtra("PERJANJIAN")

        // Filter daftar kitab berdasarkan perjanjian
        val kitabNames = if (perjanjian == "LAMA") {
            plBooks
        } else {
            pbBooks
        }

        // Gunakan adapter untuk menampilkan daftar kitab di ListView
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, kitabNames)
        binding.listKitab.adapter = adapter

        // Handle item klik pada ListView
        binding.listKitab.setOnItemClickListener { _, _, position, _ ->
            val selectedBook = kitabNames[position]
            // Arahkan ke PasalListActivity dan kirim nama kitab yang dipilih
            val intent = Intent(this, PasalListActivity::class.java)
            intent.putExtra("BOOK_NAME", selectedBook)  // Kirim nama kitab
            startActivity(intent)
        }
    }
}
