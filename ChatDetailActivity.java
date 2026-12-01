package com.example.mintychat;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ChatDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chat_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String rawNama = getIntent().getStringExtra("EXTRA_KONTAK_NAMA");
        final String namaKontak = (rawNama == null || rawNama.isEmpty()) ? "Febrisa" : rawNama;

        String rawStatus = getIntent().getStringExtra("EXTRA_KONTAK_STATUS");
        final String statusKontak = (rawStatus == null || rawStatus.isEmpty()) ? "Online" : rawStatus;

        TextView btnKembali = findViewById(R.id.btnKembaliChat);
        TextView tvAvatar = findViewById(R.id.tvAvatarChat);
        View vStatus = findViewById(R.id.vStatusChat);
        TextView tvNama = findViewById(R.id.tvNamaLawanChat);
        TextView tvStatus = findViewById(R.id.tvStatusLawanChat);
        RecyclerView rvPesan = findViewById(R.id.rvPesanChat);
        EditText etPesanBaru = findViewById(R.id.etPesanBaru);
        TextView btnKirim = findViewById(R.id.btnKirimPesan);
        LinearLayout panelMenuLampiran = findViewById(R.id.panelMenuLampiran);

        tvNama.setText(namaKontak);
        tvStatus.setText(statusKontak.toLowerCase());
        tvAvatar.setText(namaKontak.substring(0, 1).toUpperCase());

        GradientDrawable badge = new GradientDrawable();
        badge.setShape(GradientDrawable.OVAL);
        int strokePx = (int) (2 * getResources().getDisplayMetrics().density);
        badge.setStroke(strokePx, Color.WHITE);
        badge.setColor("Online".equalsIgnoreCase(statusKontak)
                ? Color.parseColor("#4CAF50")
                : Color.parseColor("#9E9E9E"));
        vStatus.setBackground(badge);

        List<PesanItem> pesanAwal = new ArrayList<>();
        pesanAwal.add(new PesanItem("Wahai manusia..", false));
        pesanAwal.add(new PesanItem("Halo " + namaKontak + "!", true));

        final PesanAdapter pesanAdapter = new PesanAdapter(pesanAwal);
        rvPesan.setLayoutManager(new LinearLayoutManager(this));
        rvPesan.setAdapter(pesanAdapter);

        btnKembali.setOnClickListener(v -> finish());

        btnKirim.setOnClickListener(v -> {
            String teks = etPesanBaru.getText().toString().trim();
            if (!teks.isEmpty()) {
                pesanAdapter.tambahPesan(new PesanItem(teks, true));
                rvPesan.scrollToPosition(pesanAdapter.getItemCount() - 1);
                etPesanBaru.setText("");
            }
        });

        findViewById(R.id.btnLampiran).setOnClickListener(v -> {
            if (panelMenuLampiran.getVisibility() == View.VISIBLE) {
                panelMenuLampiran.setVisibility(View.GONE);
            } else {
                panelMenuLampiran.setVisibility(View.VISIBLE);
            }
        });

        findViewById(R.id.menuPhotos).setOnClickListener(v -> {
            panelMenuLampiran.setVisibility(View.GONE);
            pesanAdapter.tambahPesan(new PesanItem("🖼️ Mengirim foto dari Photos", true));
            rvPesan.scrollToPosition(pesanAdapter.getItemCount() - 1);
        });

        findViewById(R.id.menuPoll).setOnClickListener(v -> {
            panelMenuLampiran.setVisibility(View.GONE);
            tampilkanDialogPoll(pesanAdapter, rvPesan);
        });

        findViewById(R.id.menuApps).setOnClickListener(v -> {
            panelMenuLampiran.setVisibility(View.GONE);
            String[] daftarApps = {"Wordle", "Magic Garden", "Farm Merge Valley", "Watch Together"};
            new AlertDialog.Builder(this)
                    .setTitle("Apps & Commands")
                    .setItems(daftarApps, (dialog, which) -> {
                        pesanAdapter.tambahPesan(new PesanItem("🧩 Membuka app: " + daftarApps[which], true));
                        rvPesan.scrollToPosition(pesanAdapter.getItemCount() - 1);
                    })
                    .show();
        });

        findViewById(R.id.menuFiles).setOnClickListener(v -> {
            panelMenuLampiran.setVisibility(View.GONE);
            pesanAdapter.tambahPesan(new PesanItem("📎 Melampirkan file dokumen", true));
            rvPesan.scrollToPosition(pesanAdapter.getItemCount() - 1);
        });

        findViewById(R.id.btnGift).setOnClickListener(v -> {
            pesanAdapter.tambahPesan(new PesanItem("🎁 Mengirim gift spesial!", true));
            rvPesan.scrollToPosition(pesanAdapter.getItemCount() - 1);
        });

        findViewById(R.id.btnEmoji).setOnClickListener(v -> {
            String[] emojis = {"😊", "😂", "❤️", "🔥", "✨"};
            new AlertDialog.Builder(this)
                    .setTitle("Pilih Emoji")
                    .setItems(emojis, (dialog, which) -> {
                        etPesanBaru.append(emojis[which]);
                        etPesanBaru.setSelection(etPesanBaru.getText().length());
                    })
                    .show();
        });

        findViewById(R.id.btnVoiceNote).setOnClickListener(v -> {
            pesanAdapter.tambahPesan(new PesanItem("🎤 Voice note (0:04)", true));
            rvPesan.scrollToPosition(pesanAdapter.getItemCount() - 1);
        });

        findViewById(R.id.btnVideoCall).setOnClickListener(v -> {
            CallHistoryManager.tambahPanggilan(namaKontak, true, statusKontak);
            Toast.makeText(this, "Video call ke " + namaKontak, Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnVoiceCall).setOnClickListener(v -> {
            CallHistoryManager.tambahPanggilan(namaKontak, false, statusKontak);
            Toast.makeText(this, "Voice call ke " + namaKontak, Toast.LENGTH_SHORT).show();
        });
        findViewById(R.id.navChat).setOnClickListener(v -> finish());
    }

    private void tampilkanDialogPoll(PesanAdapter pesanAdapter, RecyclerView rvPesan) {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        layout.setPadding(pad, pad, pad, pad);

        EditText inputPertanyaan = new EditText(this);
        inputPertanyaan.setHint("Question (What question do you want to ask?)");
        layout.addView(inputPertanyaan);

        EditText inputOpsi1 = new EditText(this);
        inputOpsi1.setHint("Answer 1");
        layout.addView(inputOpsi1);

        EditText inputOpsi2 = new EditText(this);
        inputOpsi2.setHint("Answer 2");
        layout.addView(inputOpsi2);

        new AlertDialog.Builder(this)
                .setTitle("Create Poll")
                .setView(layout)
                .setPositiveButton("Post", (dialog, which) -> {
                    String tanya = inputPertanyaan.getText().toString().trim();
                    String a1 = inputOpsi1.getText().toString().trim();
                    String a2 = inputOpsi2.getText().toString().trim();
                    if (!tanya.isEmpty()) {
                        String isiPoll = "📊 Poll: " + tanya
                                + (a1.isEmpty() ? "" : "\n• " + a1)
                                + (a2.isEmpty() ? "" : "\n• " + a2);
                        pesanAdapter.tambahPesan(new PesanItem(isiPoll, true));
                        rvPesan.scrollToPosition(pesanAdapter.getItemCount() - 1);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
