package com.example.cattlebiomarkers;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;

public class IotDevicesActivity extends BaseActivity {

    private SharedPreferences prefs;

    private void updateTotalIotCount() {
        boolean d1 = prefs.getBoolean("device_1_deleted", false);
        boolean d2 = prefs.getBoolean("device_2_deleted", false);
        int added = prefs.getInt("added_devices_count", 0);
        int total = (!d1 ? 1 : 0) + (!d2 ? 1 : 0) + added;
        prefs.edit().putInt("iot_devices_count", Math.max(0, total)).apply();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iot_devices);
        prefs = getSharedPreferences("UserPrefs", android.content.Context.MODE_PRIVATE);
        updateTotalIotCount();

        // Header Back button
        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        Button btnAddDevice = findViewById(R.id.btn_add_device);
        btnAddDevice.setOnClickListener(v -> navigateToAddDevice());

        android.view.View deviceCard1 = findViewById(R.id.device_card_1);
        android.view.View deviceCard2 = findViewById(R.id.device_card_2);
        android.view.View btnDelete1 = findViewById(R.id.btn_delete_device_1);
        android.view.View btnDelete2 = findViewById(R.id.btn_delete_device_2);

        if (prefs.getBoolean("device_1_deleted", false)) {
            if (deviceCard1 != null) deviceCard1.setVisibility(android.view.View.GONE);
        }
        if (prefs.getBoolean("device_2_deleted", false)) {
            if (deviceCard2 != null) deviceCard2.setVisibility(android.view.View.GONE);
        }

        if (btnDelete1 != null && deviceCard1 != null) {
            btnDelete1.setOnClickListener(v -> {
                deviceCard1.setVisibility(android.view.View.GONE);
                prefs.edit().putBoolean("device_1_deleted", true).apply();
                updateTotalIotCount();
            });
        }
        if (btnDelete2 != null && deviceCard2 != null) {
            btnDelete2.setOnClickListener(v -> {
                deviceCard2.setVisibility(android.view.View.GONE);
                prefs.edit().putBoolean("device_2_deleted", true).apply();
                updateTotalIotCount();
            });
        }

        // Bottom Navigation logic
        findViewById(R.id.btn_home_nav).setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
        });

        findViewById(R.id.btn_scan_nav).setOnClickListener(v -> {
            Intent intent = new Intent(this, ScanCattleActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
        });

        findViewById(R.id.btn_history_nav).setOnClickListener(v -> {
            Intent intent = new Intent(this, HistoryActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
        });

        findViewById(R.id.btn_profile_nav).setOnClickListener(v -> {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (prefs.getBoolean("new_device_added", false)) {
            android.widget.LinearLayout list = findViewById(R.id.ll_device_list);
            if (list != null) {
                String deviceName = prefs.getString("latest_device_name", "");
                String deviceId = prefs.getString("latest_device_id", "");
                String cattleName = prefs.getString("latest_cattle_name", "");
                
                android.view.View newCard = getLayoutInflater().inflate(R.layout.item_iot_device, null);
                
                android.widget.TextView tvName = newCard.findViewById(R.id.tv_device_name);
                android.widget.TextView tvId = newCard.findViewById(R.id.tv_device_id);
                android.widget.TextView tvAssigned = newCard.findViewById(R.id.tv_assigned_cattle);
                android.view.View btnDeleteDevice = newCard.findViewById(R.id.btn_delete_device);

                tvName.setText(deviceName);
                tvId.setText("ID: " + deviceId);
                tvAssigned.setText("Assigned: " + cattleName);

                btnDeleteDevice.setOnClickListener(vDelete -> {
                    newCard.setVisibility(android.view.View.GONE);
                    int count = prefs.getInt("added_devices_count", 0);
                    prefs.edit().putInt("added_devices_count", Math.max(0, count - 1)).apply();
                    updateTotalIotCount();
                });

                // Add at index 1 to go directly beneath the Add btn
                list.addView(newCard, 1);
            }
            prefs.edit().putBoolean("new_device_added", false).apply();
            updateTotalIotCount();
        }
    }

    private void navigateToAddDevice() {
        startActivity(new Intent(this, AddDeviceActivity.class));
    }
}
