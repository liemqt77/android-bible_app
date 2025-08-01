package com.example.apkrenunganhidup;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TemaAdapter extends RecyclerView.Adapter<TemaAdapter.TemaViewHolder> {

    private final List<String> temaList;
    private final OnTemaClickListener listener;

    // Interface untuk menangani klik pada item
    public interface OnTemaClickListener {
        void onTemaClick(String tema);
    }

    public TemaAdapter(List<String> temaList, OnTemaClickListener listener) {
        this.temaList = temaList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TemaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflating layout untuk setiap item Thema
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tema_item, parent, false);
        return new TemaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TemaViewHolder holder, int position) {
        // Mendapatkan tema dari daftar dan mengikatnya ke TextView
        String tema = temaList.get(position);
        holder.temaTextView.setText(tema);

        // Menangani klik pada item Thema
        holder.itemView.setOnClickListener(v -> listener.onTemaClick(tema));
    }

    @Override
    public int getItemCount() {
        return temaList.size();
    }

    public static class TemaViewHolder extends RecyclerView.ViewHolder {
        private final TextView temaTextView;

        public TemaViewHolder(@NonNull View itemView) {
            super(itemView);
            temaTextView = itemView.findViewById(R.id.temaTextView);
        }
    }
}
