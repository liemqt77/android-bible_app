package com.example.apkrenunganhidup;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AyatAdapter extends RecyclerView.Adapter<AyatAdapter.AyatViewHolder> {

    private List<String> ayatList;

    // Constructor
    public AyatAdapter(List<String> ayatList) {
        this.ayatList = ayatList;
    }

    @NonNull
    @Override
    public AyatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate layout item untuk ayat
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ayat_item, parent, false);
        return new AyatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AyatViewHolder holder, int position) {
        // Ambil ayat dari daftar berdasarkan posisi
        String ayat = ayatList.get(position);
        // Tampilkan ayat pada TextView di ViewHolder
        holder.ayatTextView.setText(ayat);
    }

    @Override
    public int getItemCount() {
        // Mengembalikan jumlah item dalam daftar ayat
        return ayatList.size();
    }

    // ViewHolder class untuk memegang referensi ke item view
    public static class AyatViewHolder extends RecyclerView.ViewHolder {
        TextView ayatTextView;

        public AyatViewHolder(@NonNull View itemView) {
            super(itemView);
            ayatTextView = itemView.findViewById(R.id.ayatTextView); // Pastikan ini sesuai dengan id di layout XML
        }
    }
}

