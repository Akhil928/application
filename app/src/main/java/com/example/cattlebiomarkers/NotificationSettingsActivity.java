package com.example.cattlebiomarkers;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class NotificationSettingsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification_settings);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        SharedPreferences prefs = getSharedPreferences("NotificationPrefs", Context.MODE_PRIVATE);

        Switch switchHealth = findViewById(R.id.switch_health);
        Switch switchVaccination = findViewById(R.id.switch_vaccination);
        Switch switchAnalysis = findViewById(R.id.switch_analysis);
        Switch switchIot = findViewById(R.id.switch_iot);
        Switch switchSound = findViewById(R.id.switch_sound);
        Switch switchVibration = findViewById(R.id.switch_vibration);

        // Load current prefs
        switchHealth.setChecked(prefs.getBoolean("health_alerts", true));
        switchVaccination.setChecked(prefs.getBoolean("vaccination_reminders", true));
        switchAnalysis.setChecked(prefs.getBoolean("analysis_complete", true));
        switchIot.setChecked(prefs.getBoolean("iot_alerts", true));
        switchSound.setChecked(prefs.getBoolean("notif_sound", true));
        switchVibration.setChecked(prefs.getBoolean("notif_vibration", true));

        Button btnSave = findViewById(R.id.btn_save_notifications);
        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                prefs.edit()
                     .putBoolean("health_alerts", switchHealth.isChecked())
                     .putBoolean("vaccination_reminders", switchVaccination.isChecked())
                     .putBoolean("analysis_complete", switchAnalysis.isChecked())
                     .putBoolean("iot_alerts", switchIot.isChecked())
                     .putBoolean("notif_sound", switchSound.isChecked())
                     .putBoolean("notif_vibration", switchVibration.isChecked())
                     .apply();

                Toast.makeText(this, "Notification settings saved", Toast.LENGTH_SHORT).show();
                finish();
            });
        }

        setupBottomNavigation();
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
