package com.example.mintychat;

import android.graphics.Color;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PesanAdapter extends RecyclerView.Adapter<PesanAdapter.PesanViewHolder> {

    private final List<PesanItem> daftarPesan;

    public PesanAdapter(List<PesanItem> daftarPesan) {
        this.daftarPesan = daftarPesan;
    }

    public void tambahPesan(PesanItem pesan) {
        daftarPesan.add(pesan);
        notifyItemInserted(daftarPesan.size() - 1);
    }

    @NonNull
    @Override
    public PesanViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pesan_chat, parent, false);
        return new PesanViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PesanViewHolder holder, int position) {
        PesanItem item = daftarPesan.get(position);
        holder.tvBubblePesan.setText(item.getTeks());

        if (item.isDikirimSaya()) {
            holder.rootPesan.setGravity(Gravity.END);
            holder.tvBubblePesan.setBackgroundResource(R.drawable.bg_bubble_saya);
            holder.tvBubblePesan.setTextColor(Color.WHITE);
        } else {
            holder.rootPesan.setGravity(Gravity.START);
            holder.tvBubblePesan.setBackgroundResource(R.drawable.bg_bubble_lawan);
            holder.tvBubblePesan.setTextColor(Color.parseColor("#006064"));

        }
    }

    @Override
    public int getItemCount() {
        return daftarPesan.size();
    }

    static class PesanViewHolder extends RecyclerView.ViewHolder {
        LinearLayout rootPesan;
        TextView tvBubblePesan;

        PesanViewHolder(@NonNull View itemView) {
            super(itemView);
            rootPesan = itemView.findViewById(R.id.rootPesan);
            tvBubblePesan = itemView.findViewById(R.id.tvBubblePesan);
        }
    }
}
