package com.example.apkrenunganhidup.model

// Kelas utama yang memuat daftar Renungan
data class RenunganData(
    val Renungan: List<Renungan>
)

// Kelas untuk mewakili setiap Renungan, berisi Thema, Topik, dan Ayat
data class Renungan(
    val Thema: String,
    val Topik: String,
    val Ayat: List<Map<String, String>>
)
