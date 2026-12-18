package com.example.tniau;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PrestasiActivity extends AppCompatActivity {

    private static final String[][] DATA = {
            {"Juara 1 Air Force Cup 2026", "Tim TNI AU unggul di final.", "Desember 2026"},
            {"Zero Accident Award", "Tanpa insiden selama 365 hari.", "Maret 2026"},
            {"Satker Terbaik 2025", "Penilaian kedisiplinan dan kesiapan.", "Januari 2026"},
            {"Juara Umum Lomba Baris-Berbaris", "Tingkat wilayah pangkalan.", "Agustus 2025"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prestasi);

        ImageButton btnKembali = findViewById(R.id.btnKembali);
        TextView tvTotal = findViewById(R.id.tvTotal);
        LinearLayout daftar = findViewById(R.id.daftar);

        btnKembali.setOnClickListener(v -> finish());
        tvTotal.setText(DATA.length + " penghargaan satuan");

        LayoutInflater inflater = LayoutInflater.from(this);
        for (String[] p : DATA) {
            View item = inflater.inflate(R.layout.item_prestasi, daftar, false);
            ((TextView) item.findViewById(R.id.tvJudul)).setText(p[0]);
            ((TextView) item.findViewById(R.id.tvIsi)).setText(p[1]);
            ((TextView) item.findViewById(R.id.tvTahun)).setText(p[2]);
            daftar.addView(item);
        }
    }
}