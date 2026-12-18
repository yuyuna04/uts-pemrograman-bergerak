package com.example.tniau;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FiturActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fitur);

        String fitur = getIntent().getStringExtra("fitur");
        TextView tvJudul = findViewById(R.id.tvJudulFitur);
        ImageButton btnKembali = findViewById(R.id.btnKembali);
        LinearLayout daftar = findViewById(R.id.daftar);

        tvJudul.setText(fitur);
        btnKembali.setOnClickListener(v -> finish());

        switch (fitur) {
            case "Profil Personel":
                KartuHelper.tambah(daftar, "Nama", "Kapten Andi Pratama", "NIP. 1234567890");
                KartuHelper.tambah(daftar, "Satuan", "Skadron Udara 14", "");
                KartuHelper.tambah(daftar, "Pangkat / Jabatan", "Kapten / Pilot", "");
                KartuHelper.tambah(daftar, "Status", "Aktif", "");
                break;
            case "Jadwal Dinas":
                KartuHelper.tambah(daftar, "Apel Pagi", "Lapangan upacara pangkalan", "Senin, 07 Des 2026 - 07.00 WIB");
                KartuHelper.tambah(daftar, "Latihan Operasi Udara", "Hanggar 2 dan apron utama", "Selasa, 08 Des 2026 - 09.00 WIB");
                KartuHelper.tambah(daftar, "Pemeliharaan Pesawat", "Bengkel skadron", "Kamis, 10 Des 2026 - 13.00 WIB");
                KartuHelper.tambah(daftar, "Piket Komando", "Pos komando pangkalan", "Sabtu, 12 Des 2026 - 19.00 WIB");
                break;
            case "Absensi Digital":
                KartuHelper.tambah(daftar, "Absensi Berhasil!", "Selamat bertugas, Komandan.", "Hari ini - 07.02 WIB");
                break;
            case "Pengajuan Cuti":
                KartuHelper.tambah(daftar, "Cuti Tahunan", "Menunggu persetujuan atasan.", "10 - 12 Desember 2026");
                KartuHelper.tambah(daftar, "Cuti Penting", "Disetujui.", "Oktober 2026");
                break;
            case "Informasi Kegiatan":
                KartuHelper.tambah(daftar, "Latihan Operasi Udara 2026", "Latihan gabungan seluruh skadron tempur.", "03 Desember 2026");
                KartuHelper.tambah(daftar, "Upacara Peringatan Hari Besar", "Seluruh personel hadir berseragam PDU.", "15 Desember 2026");
                KartuHelper.tambah(daftar, "Bakti Sosial Lanud", "Pelayanan kesehatan untuk warga sekitar.", "20 Desember 2026");
                break;
            default:
                KartuHelper.tambah(daftar, "Juara 1 Air Force Cup 2026", "Tim TNI AU unggul di final.", "1 hari yang lalu");
                KartuHelper.tambah(daftar, "Satker Terbaik 2025", "Penilaian kedisiplinan dan kesiapan.", "12 Januari 2026");
                KartuHelper.tambah(daftar, "Zero Accident Award", "Tanpa insiden selama 365 hari.", "30 Maret 2026");
                break;
        }
    }
}