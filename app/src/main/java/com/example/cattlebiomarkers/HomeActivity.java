package com.example.cattlebiomarkers;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Quick Actions Grid
        View btnScanCattleGrid = findViewById(R.id.btn_scan_cattle_grid);
        if (btnScanCattleGrid != null) {
            btnScanCattleGrid.setOnClickListener(v -> {
                startActivity(new Intent(this, ScanCattleActivity.class));
            });
        }

        View btnMyHerd = findViewById(R.id.btn_my_herd);
        if (btnMyHerd != null) {
            btnMyHerd.setOnClickListener(v -> {
                startActivity(new Intent(this, MyHerdActivity.class));
            });
        }

        View btnIotDevices = findViewById(R.id.btn_iot_devices);
        if (btnIotDevices != null) {
            btnIotDevices.setOnClickListener(v -> {
                startActivity(new Intent(this, IotDevicesActivity.class));
            });
        }

        View btnReports = findViewById(R.id.btn_reports);
        if (btnReports != null) {
            btnReports.setOnClickListener(v -> {
                startActivity(new Intent(this, ReportsActivity.class));
            });
        }

        View btnViewVaccination = findViewById(R.id.btn_view_vaccination);
        if (btnViewVaccination != null) {
            btnViewVaccination.setOnClickListener(v -> {
                startActivity(new Intent(this, VaccinationScheduleActivity.class));
            });
        }

        // Notification Bell Icon
        ImageView ivBell = findViewById(R.id.iv_bell);
        if (ivBell != null) {
            ivBell.setOnClickListener(v -> {
                startActivity(new Intent(this, NotificationsActivity.class));
            });
        }

        // IoT Status Card Header
        View cardIotStatus = findViewById(R.id.card_iot_status);
        if (cardIotStatus != null) {
            cardIotStatus.setOnClickListener(v -> {
                startActivity(new Intent(this, IotDevicesActivity.class));
            });
        }

        setupBottomNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateAlertVisibility();
        loadDashboardStats();
    }

    private void loadDashboardStats() {
        SharedPreferences userPrefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        
        int totalCattle = userPrefs.getInt("total_cattle", 0);
        int healthy = userPrefs.getInt("healthy_cattle", 0);
        int needsCare = userPrefs.getInt("needs_care", 0);
        String avgMilk = userPrefs.getString("avg_milk", "0L");
        int iotDevices = userPrefs.getInt("iot_devices_count", 2);

        TextView tvTotalCattle = findViewById(R.id.tv_total_cattle);
        TextView tvHealthy = findViewById(R.id.tv_healthy);
        TextView tvNeedsCare = findViewById(R.id.tv_needs_care);
        TextView tvAvgMilk = findViewById(R.id.tv_avg_milk);
        TextView tvIotStatus = findViewById(R.id.tv_iot_status);

        if (tvTotalCattle != null) tvTotalCattle.setText(String.valueOf(totalCattle));
        if (tvHealthy != null) tvHealthy.setText(String.valueOf(healthy));
        if (tvNeedsCare != null) tvNeedsCare.setText(String.valueOf(needsCare));
        if (tvAvgMilk != null) tvAvgMilk.setText(avgMilk);
        if (tvIotStatus != null) tvIotStatus.setText(iotDevices + " IoT Devices Active");
    }

    private void updateAlertVisibility() {
        SharedPreferences prefs = getSharedPreferences("NotificationPrefs", Context.MODE_PRIVATE);
        boolean showHealthAlerts = prefs.getBoolean("health_alerts", true);
        boolean showVaccinationReminders = prefs.getBoolean("vaccination_reminders", true);

        View alertVaccination = findViewById(R.id.alert_vaccination);
        View alertHealth = findViewById(R.id.alert_health);
        View tvAlertsTitle = findViewById(R.id.tv_alerts_title);

        if (alertVaccination != null) {
            alertVaccination.setVisibility(showVaccinationReminders ? View.VISIBLE : View.GONE);
            alertVaccination.setOnClickListener(v -> {
                startActivity(new Intent(this, NotificationsActivity.class));
            });
        }

        if (alertHealth != null) {
            alertHealth.setVisibility(showHealthAlerts ? View.VISIBLE : View.GONE);
            alertHealth.setOnClickListener(v -> {
                startActivity(new Intent(this, NotificationsActivity.class));
            });
        }

        // Hide title if both are hidden
        if (tvAlertsTitle != null) {
            if (!showHealthAlerts && !showVaccinationReminders) {
                tvAlertsTitle.setVisibility(View.GONE);
            } else {
                tvAlertsTitle.setVisibility(View.VISIBLE);
            }
        }
    }

    private void setupBottomNavigation() {
        LinearLayout btnHome = findViewById(R.id.btn_home_nav);
        LinearLayout btnScan = findViewById(R.id.btn_scan_nav);
        LinearLayout btnHistory = findViewById(R.id.btn_history_nav);
        LinearLayout btnProfile = findViewById(R.id.btn_profile_nav);

        // Highlight Home
        ImageView ivHome = findViewById(R.id.iv_home_nav);
        TextView tvHome = findViewById(R.id.tv_home_nav);
        if (ivHome != null && tvHome != null) {
            ivHome.setColorFilter(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green),
                    android.graphics.PorterDuff.Mode.SRC_IN);
            tvHome.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green));
        }

        if (btnScan != null) {
            btnScan.setOnClickListener(v -> {
                Intent intent = new Intent(HomeActivity.this, ScanCattleActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            });
        }

        if (btnHistory != null) {
            btnHistory.setOnClickListener(v -> {
                Intent intent = new Intent(HomeActivity.this, HistoryActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            });
        }

        if (btnProfile != null) {
            btnProfile.setOnClickListener(v -> {
                Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            });
        }
    }
}
