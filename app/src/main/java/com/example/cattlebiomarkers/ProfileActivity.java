package com.example.cattlebiomarkers;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ProfileActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Loading stats offloaded to onResume for dynamic updates
        
        // Logic for logout button
        // Logic for logout button
        findViewById(R.id.btn_logout).setOnClickListener(v -> {
            // Handle logical logout clearing preferences etc.
            SharedPreferences userPrefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
            userPrefs.edit().clear().apply();
            
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Setup navigation for Reports and Help Support
        findViewById(R.id.btn_reports).setOnClickListener(v -> {
            startActivity(new Intent(this, ReportsActivity.class));
        });

        findViewById(R.id.btn_help_support).setOnClickListener(v -> {
            startActivity(new Intent(this, HelpSupportActivity.class));
        });

        android.view.View btnAbout = findViewById(R.id.btn_about);
        if (btnAbout != null) {
            btnAbout.setOnClickListener(v -> {
                startActivity(new Intent(this, AboutActivity.class));
            });
        }

        android.view.View btnSettings = findViewById(R.id.btn_settings);
        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> {
                startActivity(new Intent(this, SettingsActivity.class));
            });
        }

        // Bottom Navigation
        findViewById(R.id.btn_home_nav).setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
        });

        findViewById(R.id.btn_scan_nav).setOnClickListener(v -> {
            Intent intent = new Intent(this, ScanCattleActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
            finish();
        });

        android.view.View btnHistory = findViewById(R.id.btn_history_nav);
        if (btnHistory != null) {
            btnHistory.setOnClickListener(v -> {
                Intent intent = new Intent(this, HistoryActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
                finish();
            });
        }

        // Update Bottom Nav Selection State
        android.widget.ImageView ivScan = findViewById(R.id.iv_scan_nav);
        android.widget.TextView tvScan = findViewById(R.id.tv_scan_nav);
        android.widget.ImageView ivProfile = findViewById(R.id.iv_profile_nav);
        android.widget.TextView tvProfile = findViewById(R.id.tv_profile_nav);

        // Reset Scan
        if (ivScan != null && tvScan != null) {
            ivScan.setColorFilter(androidx.core.content.ContextCompat.getColor(this, R.color.text_gray),
                    android.graphics.PorterDuff.Mode.SRC_IN);
            tvScan.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.text_gray));
        }

        // Highlight Profile
        if (ivProfile != null && tvProfile != null) {
            ivProfile.setColorFilter(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green),
                    android.graphics.PorterDuff.Mode.SRC_IN);
            tvProfile.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserStats();
    }

    private void loadUserStats() {
        SharedPreferences userPrefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        
        // Use realistic defaults simulating an active user if no data is present yet
        int totalCattle = userPrefs.getInt("total_cattle", 0);
        int totalScans = userPrefs.getInt("total_scans", 0);
        String memberSince = userPrefs.getString("member_since", "Jan 2026");
        String userName = userPrefs.getString("user_name", "Rajesh Kumar");
        String userPhone = userPrefs.getString("user_phone", "+91 98765 43210");

        // If 'member_since' was not set upon registration, generate a mock date
        if (!userPrefs.contains("member_since")) {
            long currentTime = System.currentTimeMillis();
            SimpleDateFormat sdf = new SimpleDateFormat("MMM yyyy", Locale.getDefault());
            memberSince = sdf.format(new Date(currentTime));
            userPrefs.edit().putString("member_since", memberSince).apply();
            userPrefs.edit().putInt("total_cattle", totalCattle).apply();
            userPrefs.edit().putInt("total_scans", totalScans).apply();
        }

        TextView tvTotalCattle = findViewById(R.id.tv_total_cattle);
        TextView tvTotalScans = findViewById(R.id.tv_total_scans);
        TextView tvMemberSince = findViewById(R.id.tv_member_since);
        TextView tvProfileName = findViewById(R.id.tv_profile_name);
        TextView tvProfilePhone = findViewById(R.id.tv_profile_phone);

        if (tvTotalCattle != null) tvTotalCattle.setText(String.valueOf(totalCattle));
        if (tvTotalScans != null) tvTotalScans.setText(String.valueOf(totalScans));
        if (tvMemberSince != null) tvMemberSince.setText(memberSince);
        if (tvProfileName != null) tvProfileName.setText(userName);
        if (tvProfilePhone != null) tvProfilePhone.setText(userPhone);
    }
}
