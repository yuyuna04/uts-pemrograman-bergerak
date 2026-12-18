package com.example.tniau;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    // akun untuk login: username, password, status, nama lengkap
    // status kosong berarti akun boleh dipakai untuk status apa saja
    private static final String[][] AKUN = {
            {"admin", "admin123", "Admin", "Mayor Budi Santoso"},
            {"user", "user123", "User", "Letda Rina Wulandari"},
            {"andi", "tniau123", "", "Kapten Andi Pratama"}
    };

    private TextInputEditText etUsername, etPassword;
    private Spinner spStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spStatus = findViewById(R.id.spStatus);
        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        MaterialButton btnReset = findViewById(R.id.btnReset);
        TextView tvDaftar = findViewById(R.id.tvDaftar);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.status_list, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        btnLogin.setOnClickListener(v -> prosesLogin());

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
            etUsername.requestFocus();
        });

        tvDaftar.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }

    private void prosesLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty()) {
            etUsername.setError("Username tidak boleh kosong");
            return;
        }
        if (password.isEmpty()) {
            etPassword.setError("Password tidak boleh kosong");
            return;
        }
        if (spStatus.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Pilih status terlebih dahulu", Toast.LENGTH_SHORT).show();
            return;
        }

        String status = spStatus.getSelectedItem().toString();

        for (String[] akun : AKUN) {
            if (username.equalsIgnoreCase(akun[0]) && password.equals(akun[1])) {
                if (!akun[2].isEmpty() && !akun[2].equals(status)) {
                    Toast.makeText(this, "Akun ini hanya untuk status " + akun[2],
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                intent.putExtra("nama", akun[3]);
                intent.putExtra("status", status);
                startActivity(intent);
                finish();
                return;
            }
        }

        Toast.makeText(this, "Username atau password salah", Toast.LENGTH_SHORT).show();
    }
}