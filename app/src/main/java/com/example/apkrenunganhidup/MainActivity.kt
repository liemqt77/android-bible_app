package com.example.apkrenunganhidup

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAlkitab.setOnClickListener {
            val intent = Intent(this, PerjanjianActivity::class.java)
            startActivity(intent)
        }

        binding.btnTopikRenungan.setOnClickListener {
            val intent = Intent(this, TopicActivity::class.java)
            startActivity(intent)
        }

        binding.btnAlarm.setOnClickListener {
            val intent = Intent(this, AlarmActivity::class.java)
            startActivity(intent)
        }

        // Navigasi ke AboutActivity
        binding.btnAbout.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }
    }
}
