package com.example.apkrenunganhidup;

// RenunganLoader.java
import android.content.Context;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;

public class RenunganLoader {

    public static RenunganResponse loadRenungan(Context context, String fileName) {
        String json = null;
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }

        Gson gson = new Gson();
        // Parsing sesuai dengan struktur JSON (RenunganResponse sebagai objek utama)
        return gson.fromJson(json, RenunganResponse.class);
    }
}
