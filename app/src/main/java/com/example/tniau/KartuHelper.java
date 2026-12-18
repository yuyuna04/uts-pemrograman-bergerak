package com.example.tniau;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public class KartuHelper {

    public static void tambah(LinearLayout daftar, String judul, String isi, String waktu) {
        View v = LayoutInflater.from(daftar.getContext())
                .inflate(R.layout.item_kartu, daftar, false);

        ((TextView) v.findViewById(R.id.tvJudul)).setText(judul);

        TextView tvIsi = v.findViewById(R.id.tvIsi);
        if (isi.isEmpty()) {
            tvIsi.setVisibility(View.GONE);
        } else {
            tvIsi.setText(isi);
        }

        TextView tvWaktu = v.findViewById(R.id.tvWaktu);
        if (waktu.isEmpty()) {
            tvWaktu.setVisibility(View.GONE);
        } else {
            tvWaktu.setText(waktu);
        }

        daftar.addView(v);
    }
}