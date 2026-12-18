package com.example.tniau;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DaftarFragment extends Fragment {

    public static DaftarFragment baru(String jenis) {
        DaftarFragment f = new DaftarFragment();
        Bundle b = new Bundle();
        b.putString("jenis", jenis);
        f.setArguments(b);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_daftar, container, false);
        LinearLayout daftar = v.findViewById(R.id.daftar);

        if ("pesan".equals(getArguments().getString("jenis"))) {
            KartuHelper.tambah(daftar, "Komandan Skadron", "Briefing dimulai pukul 08.00.", "09.12");
            KartuHelper.tambah(daftar, "Operasi", "Jadwal latihan sudah diperbarui.", "Kemarin");
            KartuHelper.tambah(daftar, "Admin", "Akun Anda sudah aktif.", "Senin");
        } else {
            KartuHelper.tambah(daftar, "Pengumuman", "Apel pagi dilaksanakan pukul 07.00 WIB.", "1 jam yang lalu");
            KartuHelper.tambah(daftar, "Jadwal Dinas", "Penugasan Latihan Operasi Udara.", "2 jam yang lalu");
            KartuHelper.tambah(daftar, "Prestasi", "Tim TNI AU meraih juara 1 pada Air Force Cup 2026.", "1 hari yang lalu");
        }
        return v;
    }
}