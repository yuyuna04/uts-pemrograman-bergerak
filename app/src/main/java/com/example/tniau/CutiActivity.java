package com.example.tniau;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Locale;

public class CutiActivity extends AppCompatActivity {

    private TextInputEditText etMulai, etSelesai, etAlasan;
    private Spinner spJenis;
    private LinearLayout riwayat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuti);

        ImageButton btnKembali = findViewById(R.id.btnKembali);
        spJenis = findViewById(R.id.spJenis);
        etMulai = findViewById(R.id.etMulai);
        etSelesai = findViewById(R.id.etSelesai);
        etAlasan = findViewById(R.id.etAlasan);
        MaterialButton btnAjukan = findViewById(R.id.btnAjukan);
        riwayat = findViewById(R.id.riwayat);

        String[] jenis = {"Cuti Tahunan", "Cuti Sakit", "Cuti Penting"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, jenis);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spJenis.setAdapter(adapter);

        KartuHelper.tambah(riwayat, "Cuti Penting", "Disetujui.", "Oktober 2026");

        btnKembali.setOnClickListener(v -> finish());
        etMulai.setOnClickListener(v -> pilihTanggal(etMulai));
        etSelesai.setOnClickListener(v -> pilihTanggal(etSelesai));
        btnAjukan.setOnClickListener(v -> ajukan());
    }

    private void pilihTanggal(TextInputEditText target) {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, tahun, bulan, hari) ->
                target.setText(String.format(Locale.US, "%02d/%02d/%04d", hari, bulan + 1, tahun)),
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void ajukan() {
        String mulai = etMulai.getText().toString().trim();
        String selesai = etSelesai.getText().toString().trim();
        String alasan = etAlasan.getText().toString().trim();

        if (mulai.isEmpty() || selesai.isEmpty() || alasan.isEmpty()) {
            Toast.makeText(this, "Lengkapi tanggal dan alasan cuti", Toast.LENGTH_SHORT).show();
            return;
        }

        String jenis = spJenis.getSelectedItem().toString();
        KartuHelper.tambah(riwayat, jenis, "Menunggu persetujuan atasan.", mulai + " - " + selesai);

        // pengajuan terbaru ditaruh paling atas
        View baru = riwayat.getChildAt(riwayat.getChildCount() - 1);
        riwayat.removeView(baru);
        riwayat.addView(baru, 0);

        etMulai.setText("");
        etSelesai.setText("");
        etAlasan.setText("");
        spJenis.setSelection(0);
        Toast.makeText(this, "Pengajuan cuti terkirim", Toast.LENGTH_SHORT).show();
    }
}