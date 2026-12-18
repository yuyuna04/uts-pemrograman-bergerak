package com.example.tniau;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class DashboardActivity extends AppCompatActivity {

    private String status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        String nama = getIntent().getStringExtra("nama");
        status = getIntent().getStringExtra("status");

        TextView tvAvatar = findViewById(R.id.tvAvatar);
        TextView tvNama = findViewById(R.id.tvNama);
        TextView tvStatus = findViewById(R.id.tvStatus);
        MaterialButton btnLogout = findViewById(R.id.btnLogout);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        tvNama.setText(nama);
        tvStatus.setText(status + " - " + ("Admin".equals(status) ? "Akses Penuh" : "Akses Terbatas"));
        tvAvatar.setText(ambilInisial(nama));

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_beranda) {
                tampilkan(BerandaFragment.baru(status));
            } else if (id == R.id.nav_notifikasi) {
                tampilkan(DaftarFragment.baru("notifikasi"));
            } else {
                tampilkan(DaftarFragment.baru("pesan"));
            }
            return true;
        });

        if (savedInstanceState == null) {
            tampilkan(BerandaFragment.baru(status));
        }
    }

    private void tampilkan(@NonNull Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .commit();
    }

    private String ambilInisial(String nama) {
        String[] kata = nama.split(" ");
        if (kata.length >= 3) {
            return ("" + kata[1].charAt(0) + kata[2].charAt(0)).toUpperCase();
        }
        return nama.substring(0, 1).toUpperCase();
    }
}