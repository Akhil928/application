package com.example.cattlebiomarkers;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class OfflineSyncActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offline_sync);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        SharedPreferences prefs = getSharedPreferences("OfflineSyncPrefs", Context.MODE_PRIVATE);

        Switch switchAutoSync = findViewById(R.id.switch_auto_sync);
        Switch switchMobileData = findViewById(R.id.switch_mobile_data);
        Switch switchBgSync = findViewById(R.id.switch_background_sync);

        // Load preferences
        switchAutoSync.setChecked(prefs.getBoolean("auto_sync", true));
        switchMobileData.setChecked(prefs.getBoolean("mobile_data_sync", false));
        switchBgSync.setChecked(prefs.getBoolean("background_sync", true));

        // Listeners for setting checkboxes straight to preference so we don't need a separate save button
        switchAutoSync.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("auto_sync", isChecked).apply();
        });
        
        switchMobileData.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("mobile_data_sync", isChecked).apply();
        });
        
        switchBgSync.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("background_sync", isChecked).apply();
        });

        Button btnSyncNow = findViewById(R.id.btn_sync_now);
        if (btnSyncNow != null) {
            btnSyncNow.setOnClickListener(v -> {
                btnSyncNow.setText("Syncing...");
                btnSyncNow.setEnabled(false);
                
                // Simulate a sync operation
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    btnSyncNow.setText("Sync Now");
                    btnSyncNow.setEnabled(true);
                    Toast.makeText(this, "Data successfully synchronized!", Toast.LENGTH_SHORT).show();
                    
                    // Hide the pending uploads card as it's now synced
                    View cardPending = findViewById(R.id.card_pending_uploads);
                    if (cardPending != null) {
                        cardPending.setVisibility(View.GONE);
                    }
                }, 2000); // 2 second mock delay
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
