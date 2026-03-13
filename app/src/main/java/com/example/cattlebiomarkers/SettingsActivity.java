package com.example.cattlebiomarkers;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends BaseActivity {

    private TextView tvCurrentLanguage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        tvCurrentLanguage = findViewById(R.id.tv_current_language);

        findViewById(R.id.btn_menu_language).setOnClickListener(v -> {
            startActivity(new Intent(this, LanguageSettingsActivity.class));
        });

        findViewById(R.id.btn_menu_notifications).setOnClickListener(v -> {
            startActivity(new Intent(this, NotificationSettingsActivity.class));
        });

        findViewById(R.id.btn_menu_offline).setOnClickListener(v -> {
            startActivity(new Intent(this, OfflineSyncActivity.class));
        });

        findViewById(R.id.btn_menu_contacts).setOnClickListener(v -> {
            startActivity(new Intent(this, EmergencyContactsActivity.class));
        });

        setupBottomNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh language display on resume
        SharedPreferences prefs = getSharedPreferences("SettingsPrefs", Context.MODE_PRIVATE);
        String selectedLang = prefs.getString("selected_language", "english");
        
        if ("telugu".equals(selectedLang)) {
            tvCurrentLanguage.setText("Telugu");
        } else if ("hindi".equals(selectedLang)) {
            tvCurrentLanguage.setText("Hindi");
        } else {
            tvCurrentLanguage.setText("English");
        }
    }

    private void setupBottomNavigation() {
        View btnHome = findViewById(R.id.btn_home_nav);
        View btnScan = findViewById(R.id.btn_scan_nav);
        View btnHistory = findViewById(R.id.btn_history_nav);
        View btnProfile = findViewById(R.id.btn_profile_nav);

        if (btnHome != null) {
            btnHome.setOnClickListener(v -> {
                Intent intent = new Intent(this, HomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
                finish();
            });
        }

        if (btnScan != null) {
            btnScan.setOnClickListener(v -> {
                Intent intent = new Intent(this, ScanCattleActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
                finish();
            });
        }

        if (btnHistory != null) {
            btnHistory.setOnClickListener(v -> {
                Intent intent = new Intent(this, HistoryActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
                finish();
            });
        }

        if (btnProfile != null) {
            btnProfile.setOnClickListener(v -> {
                Intent intent = new Intent(this, ProfileActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
                finish();
            });
        }

        // Highlight Profile tab since Settings belongs to Profile
        android.widget.ImageView ivProfile = findViewById(R.id.iv_profile_nav);
        android.widget.TextView tvProfile = findViewById(R.id.tv_profile_nav);
        if (ivProfile != null && tvProfile != null) {
            ivProfile.setColorFilter(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green),
                    android.graphics.PorterDuff.Mode.SRC_IN);
            tvProfile.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green));
        }
    }
}
