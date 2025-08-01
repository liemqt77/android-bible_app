package com.example.apkrenunganhidup

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.model.Renungan
import com.google.gson.Gson

class DetailActivity : AppCompatActivity() {

    private lateinit var topicTextView: TextView
    private lateinit var ayatTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        topicTextView = findViewById(R.id.topicTextView)
        ayatTextView = findViewById(R.id.ayatTextView)

        // Ambil data Thema yang dipilih dari intent
        val selectedThemaJson = intent.getStringExtra("selectedThema")

        if (selectedThemaJson != null) {
            val selectedThema = Gson().fromJson(selectedThemaJson, Renungan::class.java)

            // Set topik di UI
            topicTextView.text = selectedThema.Topik

            // Cek apakah ayat ada isinya
            val ayatText = if (selectedThema.Ayat.isNotEmpty()) {
                selectedThema.Ayat.joinToString("\n") {
                    // Hanya tampilkan jika map tidak kosong
                    if (it.isNotEmpty()) {
                        "${it.keys.first()}: ${it.values.first()}"
                    } else {
                        "Ayat tidak tersedia"
                    }
                }
            } else {
                "Tidak ada ayat tersedia"
            }
            ayatTextView.text = ayatText
        } else {
            topicTextView.text = "Tema tidak ditemukan"
            ayatTextView.text = ""
        }
    }
}
