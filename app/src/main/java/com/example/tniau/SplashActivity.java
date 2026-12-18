package com.example.tniau;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int LAMA_SPLASH = 3000; // 3 detik

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ProgressBar pbMuat = findViewById(R.id.pbMuat);
        ObjectAnimator animasi = ObjectAnimator.ofInt(pbMuat, "progress", 0, 100);
        animasi.setDuration(LAMA_SPLASH);
        animasi.start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            finish();
        }, LAMA_SPLASH);
    }
}