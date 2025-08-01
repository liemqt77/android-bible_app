package com.example.apkrenunganhidup;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AyatActivity extends AppCompatActivity {

    private RecyclerView recyclerViewAyat;
    private AyatAdapter ayatAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ayat);

        recyclerViewAyat = findViewById(R.id.recyclerViewAyat);
        recyclerViewAyat.setLayoutManager(new LinearLayoutManager(this));

        // Mendapatkan daftar ayat dari Intent
        List<String> ayatList = getIntent().getStringArrayListExtra("ayat_list");

        // Menampilkan ayat dalam RecyclerView
        ayatAdapter = new AyatAdapter(ayatList);
        recyclerViewAyat.setAdapter(ayatAdapter);
    }
}