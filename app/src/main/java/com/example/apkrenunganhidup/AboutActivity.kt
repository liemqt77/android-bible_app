package com.example.apkrenunganhidup

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol kembali ke MainActivity
        binding.btnBack.setOnClickListener {
            finish()
        }

        // OnClickListener untuk Social Media (WhatsApp)
        binding.tvSocialMedia.setOnClickListener {
            openLink("https://wa.me/6282267639261")
        }

        // OnClickListener untuk Website Universitas
        binding.tvCollege.setOnClickListener {
            openLink("https://www.ust.ac.id/")
        }
    }

    // Fungsi untuk membuka link di browser
    private fun openLink(url: String) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse(url)
        }
        // Pastikan intent bisa di-handle sebelum memulai Activity
        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        }
    }
}
