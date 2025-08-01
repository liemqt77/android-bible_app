package com.example.apkrenunganhidup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class AlkitabActivity extends AppCompatActivity {

    private TextView ayatTextView;
    private List<Verses> versesList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alkitab);

        ayatTextView = findViewById(R.id.ayatTextView);

        // Muat data Alkitab dari JSON
        loadAlkitabData();

        // Ambil data dari intent
        String kitab = getIntent().getStringExtra("kitab");
        int pasal = getIntent().getIntExtra("pasal", 1);
        int[] ayat = getIntent().getIntArrayExtra("ayat");

        // Filter ayat berdasarkan topik dan tampilkan
        List<Verses> filteredVerses = getVersesByTopic(kitab, pasal, ayat);
        for (Verses verse : filteredVerses) {
            ayatTextView.append(verse.getText() + "\n");
        }
    }

    // Method untuk memuat data Alkitab dari file JSON
    private void loadAlkitabData() {
        Gson gson = new Gson();
        InputStreamReader reader = new InputStreamReader(getResources().openRawResource(R.raw.indo_tb));
        Type verseListType = new TypeToken<List<Verses>>() {}.getType();
        versesList = gson.fromJson(reader, verseListType);
    }

    // Method untuk filter ayat berdasarkan topik
    private List<Verses> getVersesByTopic(String bookName, int chapter, int[] verses) {
        List<Verses> filteredVerses = new ArrayList<>();
        for (Verses verse : versesList) {
            if (verse.getBookName().equals(bookName) && verse.getChapter() == chapter) {
                for (int v : verses) {
                    if (verse.getVerse() == v) {
                        filteredVerses.add(verse);
                    }
                }
            }
        }
        return filteredVerses;
    }
}
