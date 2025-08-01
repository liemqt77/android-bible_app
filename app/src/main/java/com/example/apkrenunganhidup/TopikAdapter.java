package com.example.apkrenunganhidup;

// TopikAdapter.java
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TopikAdapter extends RecyclerView.Adapter<TopikAdapter.TopikViewHolder> {

    private List<String> topikList;
    private OnTopikClickListener listener;

    public interface OnTopikClickListener {
        void onTopikClick(String topik);
    }

    public TopikAdapter(List<String> topikList, OnTopikClickListener listener) {
        this.topikList = topikList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TopikViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Pastikan merujuk ke layout yang benar
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.topik_item, parent, false);
        return new TopikViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TopikViewHolder holder, int position) {
        String topik = topikList.get(position);
        holder.topikTextView.setText(topik);
        holder.itemView.setOnClickListener(v -> listener.onTopikClick(topik));
    }

    @Override
    public int getItemCount() {
        return topikList.size();
    }

    public static class TopikViewHolder extends RecyclerView.ViewHolder {
        TextView topikTextView;

        public TopikViewHolder(@NonNull View itemView) {
            super(itemView);
            topikTextView = itemView.findViewById(R.id.topikTextView);
        }
    }
}
