package com.example.apkrenunganhidup

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.databinding.ActivityPerjanjianBinding

class PerjanjianActivity : AppCompatActivity() {

    // Deklarasi View Binding
    private lateinit var binding: ActivityPerjanjianBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi View Binding
        binding = ActivityPerjanjianBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Pilihan Perjanjian Lama
        binding.btnPerjanjianLama.setOnClickListener {
            val intent = Intent(this, KitabListActivity::class.java)
            intent.putExtra("PERJANJIAN", "LAMA")
            startActivity(intent)
        }

        // Pilihan Perjanjian Baru
        binding.btnPerjanjianBaru.setOnClickListener {
            val intent = Intent(this, KitabListActivity::class.java)
            intent.putExtra("PERJANJIAN", "BARU")
            startActivity(intent)
        }
    }
}
