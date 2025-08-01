package com.example.apkrenunganhidup;

// RenunganAdapter.java
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RenunganAdapter extends RecyclerView.Adapter<RenunganAdapter.RenunganViewHolder> {

    private List<Renungan> renunganList;

    public RenunganAdapter(List<Renungan> renunganList) {
        this.renunganList = renunganList;
    }

    @NonNull
    @Override
    public RenunganViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.renungan_item, parent, false);
        return new RenunganViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RenunganViewHolder holder, int position) {
        Renungan renungan = renunganList.get(position);
        holder.themaTextView.setText(renungan.getThema());
        holder.topikTextView.setText(renungan.getTopik());

        // Menggabungkan semua ayat menjadi satu string
        StringBuilder ayatBuilder = new StringBuilder();
        for (String ayat : renungan.getAyat()) {
            ayatBuilder.append(ayat).append("\n");
        }

        // Menampilkan ayat dalam TextView
        holder.ayatTextView.setText(ayatBuilder.toString().trim()); // Menghapus newline terakhir
    }

    @Override
    public int getItemCount() {
        return renunganList.size();
    }

    public static class RenunganViewHolder extends RecyclerView.ViewHolder {
        TextView themaTextView, topikTextView, ayatTextView;

        public RenunganViewHolder(@NonNull View itemView) {
            super(itemView);
            themaTextView = itemView.findViewById(R.id.themaTextView);
            topikTextView = itemView.findViewById(R.id.topikTextView);
            ayatTextView = itemView.findViewById(R.id.ayatTextView);
        }
    }
}
