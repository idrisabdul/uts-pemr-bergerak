package com.unsia.infokampus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    private String username;
    private String status;
    private boolean isAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        username = getIntent().getStringExtra("USERNAME");
        status = getIntent().getStringExtra("STATUS");

        if (username == null || username.isEmpty()) {
            username = "Pengguna";
        }
        if (status == null || status.isEmpty()) {
            status = "User";
        }
        isAdmin = status.equalsIgnoreCase("Admin");

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        TextView tvStatus = findViewById(R.id.tvStatus);
        TextView tvAccessBadge = findViewById(R.id.tvAccessBadge);
        Button btnLogout = findViewById(R.id.btnLogout);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigationView);

        tvWelcome.setText("Selamat datang, " + username);
        tvStatus.setText("Status Anda: " + status);
        tvAccessBadge.setText(isAdmin ? "Akses Penuh" : "Akses Terbatas");

        if (savedInstanceState == null) {
            loadFragment(Menu1Fragment.newInstance(username, isAdmin));
        }

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected;
            int id = item.getItemId();
            if (id == R.id.nav_menu1) {
                selected = Menu1Fragment.newInstance(username, isAdmin);
            } else if (id == R.id.nav_menu2) {
                selected = Menu2Fragment.newInstance(isAdmin);
            } else {
                selected = Menu3Fragment.newInstance(username, status, isAdmin);
            }
            loadFragment(selected);
            return true;
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
