package com.example.tniau;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;
import com.google.common.util.concurrent.ListenableFuture;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AbsensiActivity extends AppCompatActivity {

    private PreviewView previewKamera;
    private ImageView ivPlaceholder, ivFoto;
    private TextView tvScan, tvWaktuAbsen;
    private MaterialButton btnScan;
    private LinearLayout hasil;
    private boolean kameraAktif = false;

    private final ActivityResultLauncher<String> izinKamera =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), diizinkan -> {
                if (diizinkan) {
                    bukaKamera();
                } else {
                    tvScan.setText("Izin kamera ditolak");
                    Toast.makeText(this, "Aktifkan izin Kamera di pengaturan aplikasi",
                            Toast.LENGTH_LONG).show();
                    bukaPengaturanAplikasi();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_absensi);

        ImageButton btnKembali = findViewById(R.id.btnKembali);
        previewKamera = findViewById(R.id.previewKamera);
        ivPlaceholder = findViewById(R.id.ivPlaceholder);
        ivFoto = findViewById(R.id.ivFoto);
        tvScan = findViewById(R.id.tvScan);
        tvWaktuAbsen = findViewById(R.id.tvWaktuAbsen);
        btnScan = findViewById(R.id.btnScan);
        hasil = findViewById(R.id.hasil);

        // mode ini lebih aman di dalam ScrollView dan membuat foto bisa diambil
        previewKamera.setImplementationMode(PreviewView.ImplementationMode.COMPATIBLE);

        btnKembali.setOnClickListener(v -> finish());

        btnScan.setOnClickListener(v -> {
            if (!kameraAktif) {
                mintaKamera();
            } else {
                mulaiScan();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // dipanggil juga saat kembali dari pengaturan, jadi kamera langsung nyala
        if (!kameraAktif) {
            mintaKamera();
        }
    }

    private void mintaKamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            bukaKamera();
        } else {
            izinKamera.launch(Manifest.permission.CAMERA);
        }
    }

    private void bukaPengaturanAplikasi() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        startActivity(intent);
    }

    private void bukaKamera() {
        ListenableFuture<ProcessCameraProvider> future = ProcessCameraProvider.getInstance(this);

        future.addListener(() -> {
            try {
                ProcessCameraProvider provider = future.get();

                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(previewKamera.getSurfaceProvider());

                provider.unbindAll();
                try {
                    provider.bindToLifecycle(this, CameraSelector.DEFAULT_FRONT_CAMERA, preview);
                } catch (Exception depan) {
                    // kalau tidak ada kamera depan, pakai kamera belakang
                    provider.unbindAll();
                    provider.bindToLifecycle(this, CameraSelector.DEFAULT_BACK_CAMERA, preview);
                }

                previewKamera.setVisibility(View.VISIBLE);
                ivPlaceholder.setVisibility(View.GONE);
                tvScan.setText("Arahkan wajah ke kamera");
                kameraAktif = true;
            } catch (Exception e) {
                tvScan.setText("Kamera gagal dibuka: " + e.getClass().getSimpleName());
            }
        }, ContextCompat.getMainExecutor(this));
    }

    private void mulaiScan() {
        btnScan.setEnabled(false);
        hasil.setVisibility(View.GONE);
        tvScan.setText("Memindai wajah...");

        // pemindaian disimulasikan 2 detik, lalu foto diambil dari tampilan kamera
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Bitmap foto = previewKamera.getBitmap();
            if (foto != null) {
                ivFoto.setImageBitmap(foto);
            }

            SimpleDateFormat format = new SimpleDateFormat(
                    "EEEE, dd MMM yyyy - HH.mm 'WIB'", new Locale("id", "ID"));
            tvWaktuAbsen.setText(format.format(new Date()));

            tvScan.setText("Wajah terverifikasi");
            hasil.setVisibility(View.VISIBLE);
            btnScan.setText("Scan Ulang");
            btnScan.setEnabled(true);
        }, 2000);
    }
}