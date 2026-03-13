package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class NotificationsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        android.widget.LinearLayout notif1 = findViewById(R.id.notification_1);
        android.widget.LinearLayout notif2 = findViewById(R.id.notification_2);
        android.widget.LinearLayout notif3 = findViewById(R.id.notification_3);

        findViewById(R.id.btn_close_1).setOnClickListener(v -> notif1.setVisibility(android.view.View.GONE));
        findViewById(R.id.btn_close_2).setOnClickListener(v -> notif2.setVisibility(android.view.View.GONE));
        findViewById(R.id.btn_close_3).setOnClickListener(v -> notif3.setVisibility(android.view.View.GONE));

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
}
