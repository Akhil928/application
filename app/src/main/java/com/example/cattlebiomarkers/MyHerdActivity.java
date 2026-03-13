package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MyHerdActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_herd);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        Button btnAddNewCattle = findViewById(R.id.btn_add_new_cattle);
        if (btnAddNewCattle != null) {
            btnAddNewCattle.setOnClickListener(v -> {
                Intent intent = new Intent(this, AddCattleActivity.class);
                startActivity(intent);
            });
        }

        View cattleCard1 = findViewById(R.id.cattle_card_1);
        View cattleCard2 = findViewById(R.id.cattle_card_2);
        View btnDelete1 = findViewById(R.id.btn_delete_cattle_1);
        View btnDelete2 = findViewById(R.id.btn_delete_cattle_2);

        if (btnDelete1 != null && cattleCard1 != null) {
            btnDelete1.setOnClickListener(v -> showDeleteConfirmation(cattleCard1));
        }
        if (btnDelete2 != null && cattleCard2 != null) {
            btnDelete2.setOnClickListener(v -> showDeleteConfirmation(cattleCard2));
        }

        setupBottomNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        
        android.content.SharedPreferences prefs = getSharedPreferences("NewCattlePrefs", android.content.Context.MODE_PRIVATE);
        if (prefs.getBoolean("hasNewCattle", false)) {
            String name = prefs.getString("name", "Unknown");
            String breed = prefs.getString("breed", "Unknown");
            String id = prefs.getString("id", "---");
            String age = prefs.getString("age", "--");

            android.widget.LinearLayout list = findViewById(R.id.ll_cattle_list);
            if (list != null) {
                android.view.View newCard = getLayoutInflater().inflate(R.layout.item_cattle_card, list, false);
                
                android.widget.TextView tvName = newCard.findViewById(R.id.tv_cattle_name);
                android.widget.TextView tvBreed = newCard.findViewById(R.id.tv_cattle_breed);
                android.widget.TextView tvInfo = newCard.findViewById(R.id.tv_cattle_info);
                android.view.View btnDelete = newCard.findViewById(R.id.btn_delete_cattle);

                tvName.setText(name);
                tvBreed.setText(breed);
                tvInfo.setText("ID: #" + id + " • Age: " + age + "y");

                btnDelete.setOnClickListener(v -> showDeleteConfirmation(newCard));

                list.addView(newCard, 1); // Add right below the "Add New Cattle" button
            }

            // Clear the flag so it doesn't get added again
            prefs.edit().clear().apply();
        }
    }

    private void showDeleteConfirmation(View cardToRemove) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Cattle")
                .setMessage("Are you sure you want to remove this cattle from your herd?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    cardToRemove.setVisibility(View.GONE);
                })
                .setNegativeButton("Cancel", null)
                .show();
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
    }
}
