package com.example.apkrenunganhidup

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apkrenunganhidup.model.Renungan
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AddThemeActivity : AppCompatActivity() {

    private lateinit var inputThema: EditText
    private lateinit var inputTopik: EditText
    private lateinit var inputAyat: EditText
    private lateinit var saveButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_theme)

        inputThema = findViewById(R.id.inputThema)
        inputTopik = findViewById(R.id.inputTopik)
        inputAyat = findViewById(R.id.inputAyat)
        saveButton = findViewById(R.id.saveButton)

        saveButton.setOnClickListener {
            val thema = inputThema.text.toString().trim()
            val topik = inputTopik.text.toString().trim()
            val ayatInput = inputAyat.text.toString().trim()

            if (thema.isEmpty() || topik.isEmpty() || ayatInput.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show()
            } else {
                // Parse input ayat menjadi List<Map<String, String>>
                val ayatList = ayatInput.split("\n").map { line ->
                    val parts = line.split(": ", limit = 2)
                    if (parts.size == 2) mapOf(parts[0] to parts[1]) else mapOf()
                }

                val newRenungan = Renungan(thema, topik, ayatList)

                // Simpan tema baru ke SharedPreferences
                saveNewRenungan(newRenungan)

                // Kembali ke TopicActivity
                Toast.makeText(this, "Tema baru disimpan", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, TopicActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun saveNewRenungan(newRenungan: Renungan) {
        val sharedPreferences = getSharedPreferences("user_themes", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        val gson = Gson()

        // Ambil daftar tema yang sudah ada
        val existingThemesJson = sharedPreferences.getString("themes", "[]")
        val type = object : TypeToken<MutableList<Renungan>>() {}.type
        val existingThemes: MutableList<Renungan> = gson.fromJson(existingThemesJson, type)

        // Tambahkan tema baru dan simpan kembali
        existingThemes.add(newRenungan)
        editor.putString("themes", gson.toJson(existingThemes))
        editor.apply()
    }
}
