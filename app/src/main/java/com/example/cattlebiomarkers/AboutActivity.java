package com.example.cattlebiomarkers;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        LinearLayout btnHome = findViewById(R.id.btn_nav_home);
        LinearLayout btnScan = findViewById(R.id.btn_nav_scan);
        LinearLayout btnHistory = findViewById(R.id.btn_nav_history);
        LinearLayout btnProfile = findViewById(R.id.btn_nav_profile);

        if (btnHome != null) btnHome.setOnClickListener(v -> finish());
        // Add specific intents if necessary to route to other activities
    }
}
