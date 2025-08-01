package com.example.apkrenunganhidup

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.DatePicker
import android.widget.TimePicker
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class AlarmActivity : AppCompatActivity() {

    private lateinit var datePicker: DatePicker
    private lateinit var timePicker: TimePicker
    private lateinit var btnSetAlarm: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alarm)

        // Inisialisasi komponen
        datePicker = findViewById(R.id.datePicker)
        timePicker = findViewById(R.id.timePicker)
        btnSetAlarm = findViewById(R.id.btnSetAlarm)

        // Set format 24-jam untuk TimePicker secara programatik
        timePicker.setIs24HourView(true)  // Menetapkan format 24-jam

        // Atur tombol untuk menyimpan pengaturan alarm
        btnSetAlarm.setOnClickListener {
            setAlarm()
        }
    }

    // Fungsi untuk mengatur alarm berdasarkan pilihan pengguna
    private fun setAlarm() {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager

        // Cek apakah aplikasi sudah diizinkan untuk mengatur alarm yang tepat di Android 12+ (API level 31)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (!alarmManager.canScheduleExactAlarms()) {
                // Arahkan pengguna ke pengaturan jika izin belum diberikan
                val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,
                    android.net.Uri.parse("package:$packageName"))
                startActivity(intent)
                Toast.makeText(this, "Izinkan aplikasi untuk mengatur alarm tepat waktu.", Toast.LENGTH_SHORT).show()
                return
            }
        }

        // Ambil input dari DatePicker dan TimePicker
        val calendar = Calendar.getInstance().apply {
            set(Calendar.YEAR, datePicker.year)
            set(Calendar.MONTH, datePicker.month)
            set(Calendar.DAY_OF_MONTH, datePicker.dayOfMonth)
            set(Calendar.HOUR_OF_DAY, timePicker.hour)
            set(Calendar.MINUTE, timePicker.minute)
            set(Calendar.SECOND, 0)
        }

        // Jika waktu yang dipilih sudah lewat, tambahkan satu hari
        if (calendar.timeInMillis < System.currentTimeMillis()) {
            Toast.makeText(this, "Waktu telah berlalu, silakan pilih waktu yang valid.", Toast.LENGTH_SHORT).show()
            return
        }

        // Buat PendingIntent untuk NotificationReceiver
        val intent = Intent(this, NotificationReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Set alarm pada waktu yang dipilih dengan setExactAndAllowWhileIdle
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            pendingIntent
        )

        Toast.makeText(this, "Pengingat telah diatur.", Toast.LENGTH_SHORT).show()
    }
}
