package com.unsia.infokampus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Spinner spinnerStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnReset = findViewById(R.id.btnReset);
        TextView tvGoRegister = findViewById(R.id.tvGoRegister);

        String[] statusOptions = new String[]{"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statusOptions
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        btnLogin.setOnClickListener(v -> handleLogin());

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spinnerStatus.setSelection(0);
            etUsername.requestFocus();
        });

        tvGoRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void handleLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String status = spinnerStatus.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username dan password wajib diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isValidAdmin = status.equals("Admin")
                && username.equalsIgnoreCase("admin")
                && password.equals("admin123");

        boolean isValidUser = status.equals("User")
                && username.equalsIgnoreCase("user")
                && password.equals("user123");

        if (isValidAdmin || isValidUser) {
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.putExtra("USERNAME", username);
            intent.putExtra("STATUS", status);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(
                    this,
                    "Kredensial salah! Gunakan admin/admin123 (Admin) atau user/user123 (User)",
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}
