package com.example.cattlebiomarkers;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddDeviceActivity extends BaseActivity {

    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_device);

        prefs = getSharedPreferences("UserPrefs", android.content.Context.MODE_PRIVATE);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        Button btnAdd = findViewById(R.id.btn_add_device_submit);
        EditText etDeviceId = findViewById(R.id.et_device_id);
        EditText etDeviceType = findViewById(R.id.et_device_type);
        EditText etCattleId = findViewById(R.id.et_cattle_id);
        EditText etCattleName = findViewById(R.id.et_cattle_name);

        TextView tvErrDeviceId = findViewById(R.id.tv_err_device_id);
        TextView tvErrDeviceType = findViewById(R.id.tv_err_device_type);
        TextView tvErrCattleId = findViewById(R.id.tv_err_cattle_id);
        TextView tvErrCattleName = findViewById(R.id.tv_err_cattle_name);

        btnAdd.setOnClickListener(v -> {
            boolean isValid = true;
            String deviceId = etDeviceId.getText().toString().trim();
            String deviceType = etDeviceType.getText().toString().trim();
            String cattleId = etCattleId.getText().toString().trim();
            String cattleName = etCattleName.getText().toString().trim();

            if (deviceId.isEmpty()) {
                etDeviceId.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrDeviceId.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etDeviceId.setBackgroundResource(R.drawable.bg_input_field);
                tvErrDeviceId.setVisibility(View.GONE);
            }

            if (deviceType.isEmpty()) {
                etDeviceType.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrDeviceType.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etDeviceType.setBackgroundResource(R.drawable.bg_input_field);
                tvErrDeviceType.setVisibility(View.GONE);
            }
            
            if (cattleId.isEmpty()) {
                etCattleId.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrCattleId.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etCattleId.setBackgroundResource(R.drawable.bg_input_field);
                tvErrCattleId.setVisibility(View.GONE);
            }

            if (cattleName.isEmpty()) {
                etCattleName.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrCattleName.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etCattleName.setBackgroundResource(R.drawable.bg_input_field);
                tvErrCattleName.setVisibility(View.GONE);
            }

            if (isValid) {
                int currentAdded = prefs.getInt("added_devices_count", 0);
                prefs.edit().putInt("added_devices_count", currentAdded + 1)
                     .putString("latest_device_name", deviceType)
                     .putString("latest_device_id", deviceId)
                     .putString("latest_cattle_name", cattleName)
                     .putBoolean("new_device_added", true)
                     .apply();
                
                Toast.makeText(this, "Device Added Successfully", Toast.LENGTH_SHORT).show();
                finish(); // Return to IoT Devices Activity where it will be picked up
            }
        });
    }
}
