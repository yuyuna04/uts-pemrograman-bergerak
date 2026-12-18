package com.example.tniau;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BerandaFragment extends Fragment {

    private static final String[] NAMA_FITUR = {
            "Profil Personel", "Jadwal Dinas", "Absensi Digital",
            "Pengajuan Cuti", "Informasi Kegiatan", "Prestasi Satker"
    };

    private static final int[] IKON_FITUR = {
            R.drawable.ic_person, R.drawable.ic_calendar, R.drawable.ic_face,
            R.drawable.ic_cuti, R.drawable.ic_megaphone, R.drawable.ic_trophy
    };

    // layar tujuan tiap fitur, urutannya sama dengan NAMA_FITUR
    private static final Class<?>[] TUJUAN = {
            FiturActivity.class, FiturActivity.class, AbsensiActivity.class,
            CutiActivity.class, FiturActivity.class, PrestasiActivity.class
    };

    // fitur yang boleh dibuka User: Profil, Jadwal, Informasi Kegiatan
    private static final int[] FITUR_USER = {0, 1, 4};

    public static BerandaFragment baru(String status) {
        BerandaFragment f = new BerandaFragment();
        Bundle b = new Bundle();
        b.putString("status", status);
        f.setArguments(b);
        return f;
    }

    private boolean bolehDibuka(boolean admin, int idx) {
        if (admin) {
            return true;
        }
        for (int u : FITUR_USER) {
            if (u == idx) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_beranda, container, false);

        GridLayout grid = v.findViewById(R.id.gridFitur);
        LinearLayout areaInfo = v.findViewById(R.id.areaInfo);
        TextView tvInfo = v.findViewById(R.id.tvInfo);

        boolean admin = "Admin".equals(getArguments().getString("status"));

        for (int idx = 0; idx < NAMA_FITUR.length; idx++) {
            // fitur yang tidak boleh dibuka User tidak ditampilkan sama sekali
            if (!bolehDibuka(admin, idx)) {
                continue;
            }

            View tile = inflater.inflate(R.layout.item_tile, grid, false);
            ((ImageView) tile.findViewById(R.id.imgIkon)).setImageResource(IKON_FITUR[idx]);
            ((TextView) tile.findViewById(R.id.tvNamaFitur)).setText(NAMA_FITUR[idx]);

            final String nama = NAMA_FITUR[idx];
            final Class<?> tujuan = TUJUAN[idx];

            tile.setOnClickListener(view -> {
                Intent intent = new Intent(getActivity(), tujuan);
                intent.putExtra("fitur", nama);
                startActivity(intent);
            });
            grid.addView(tile);
        }

        if (admin) {
            tvInfo.setText("Berita & Pengumuman");
        } else {
            tvInfo.setText("Informasi");
            KartuHelper.tambah(areaInfo, "Fitur Lainnya Dibatasi",
                    "Beberapa fitur hanya dapat diakses oleh Admin. Hubungi Admin untuk informasi lebih lanjut.", "");
        }
        KartuHelper.tambah(areaInfo, "TNI AU Gelar Latihan Operasi Udara Tahun 2026",
                "", "03 Desember 2026");

        return v;
    }
}