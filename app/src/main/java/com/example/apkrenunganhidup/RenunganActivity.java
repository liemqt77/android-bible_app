package com.example.apkrenunganhidup;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RenunganActivity extends AppCompatActivity {

    private RecyclerView recyclerViewTema;
    private RecyclerView recyclerViewTopik;
    private TemaAdapter temaAdapter;
    private TopikAdapter topikAdapter;
    private List<Renungan> allRenungan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_renungan);

        recyclerViewTema = findViewById(R.id.recyclerViewTema);
        recyclerViewTopik = findViewById(R.id.recyclerViewTopik);

        recyclerViewTema.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewTopik.setLayoutManager(new LinearLayoutManager(this));

        // Load all renungan data from multiple JSON files
        allRenungan = loadAllRenungan();

        // Load all unique themes
        List<String> allThemes = loadAllThemes();

        // Set up adapter to display themes
        temaAdapter = new TemaAdapter(allThemes, this::onTemaSelected);
        recyclerViewTema.setAdapter(temaAdapter);
    }

    // Method to handle when a theme is selected
    private void onTemaSelected(String tema) {
        // Load all topics based on the selected theme
        List<String> topikList = loadTopikByTema(tema);

        // Set up adapter for topik RecyclerView
        topikAdapter = new TopikAdapter(topikList, this::onTopikSelected);
        recyclerViewTopik.setAdapter(topikAdapter);
    }

    // Method to handle when a topic is selected
    private void onTopikSelected(String topik) {
        // Load all ayat related to the selected topic
        String ayat = loadAyatByTopik(topik);

        // Parsing ayat (contoh: "Amsal 3:11-12")
        String[] parts = ayat.split(" ");
        String kitab = parts[0]; // Amsal
        String[] chapterAndVerses = parts[1].split(":");
        int pasal = Integer.parseInt(chapterAndVerses[0]); // 3
        String[] verses = chapterAndVerses[1].split("-"); // 11-12
        int ayatMulai = Integer.parseInt(verses[0]);
        int ayatSelesai = verses.length > 1 ? Integer.parseInt(verses[1]) : ayatMulai;

        // Membuka activity Alkitab dengan mengirimkan data kitab, pasal, dan ayat
        Intent intent = new Intent(this, AlkitabActivity.class);
        intent.putExtra("kitab", kitab);
        intent.putExtra("pasal", pasal);
        intent.putExtra("ayatMulai", ayatMulai);
        intent.putExtra("ayatSelesai", ayatSelesai);
        startActivity(intent);
    }

    // Method to load all renungan from multiple JSON files
    private List<Renungan> loadAllRenungan() {
        List<Renungan> allRenungan = new ArrayList<>();
        allRenungan.addAll(loadRenunganFromFile("renungan_sikap.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_iman.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_klinis.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_pengetahuan.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_ujian_hidup.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_motivasi.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_keuangan.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_hubungan.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_sosial.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_pribadi.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_dosa_hal_negatif.json"));
        allRenungan.addAll(loadRenunganFromFile("renungan_masa_depan.json"));
        return allRenungan;
    }

    // Method to load JSON dynamically based on user selection
    private List<Renungan> loadRenunganFromFile(String fileName) {
        RenunganResponse response = RenunganLoader.loadRenungan(this, fileName);
        return response != null ? response.getRenungan() : new ArrayList<>();
    }

    // Method to load all unique themes from the list of all renungan
    private List<String> loadAllThemes() {
        Set<String> themeSet = new HashSet<>();
        for (Renungan renungan : allRenungan) {
            themeSet.add(renungan.getThema());
        }
        return new ArrayList<>(themeSet); // Return unique themes as a List
    }

    // Method to load all topik related to a selected theme
    private List<String> loadTopikByTema(String tema) {
        List<String> topikList = new ArrayList<>();
        for (Renungan renungan : allRenungan) {
            if (renungan.getThema().equals(tema)) {
                topikList.add(renungan.getTopik());
            }
        }
        return topikList;
    }

    // Method to load ayat related to a selected topic
    private String loadAyatByTopik(String topik) {
        for (Renungan renungan : allRenungan) {
            if (renungan.getTopik().equals(topik)) {
                return renungan.getAyat().get(0); // Return the first ayat found for simplicity
            }
        }
        return "";
    }
}
