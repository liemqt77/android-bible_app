package com.example.apkrenunganhidup;

// Renungan.java
import java.util.List;

public class Renungan {
    private String Thema;
    private String Topik;
    private List<String> Ayat;

    // Getters and Setters
    public String getThema() {
        return Thema;
    }

    public void setThema(String thema) {
        Thema = thema;
    }

    public String getTopik() {
        return Topik;
    }

    public void setTopik(String topik) {
        Topik = topik;
    }

    public List<String> getAyat() {
        return Ayat;
    }

    public void setAyat(List<String> ayat) {
        Ayat = ayat;
    }
}
