package com.example.cattlebiomarkers;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class LanguageSettingsActivity extends BaseActivity {

    private String pendingLanguage = "english";
    private String currentLanguage = "english";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language_settings);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        SharedPreferences prefs = getSharedPreferences("SettingsPrefs", Context.MODE_PRIVATE);
        currentLanguage = prefs.getString("selected_language", "english");
        pendingLanguage = currentLanguage;

        updateUi();

        findViewById(R.id.ll_lang_english).setOnClickListener(v -> confirmLanguageChange("english", prefs));
        findViewById(R.id.ll_lang_telugu).setOnClickListener(v -> confirmLanguageChange("telugu", prefs));
        findViewById(R.id.ll_lang_hindi).setOnClickListener(v -> confirmLanguageChange("hindi", prefs));

        // Save button has been removed from XML, handling is direct now

        setupBottomNavigation();
    }

    private void updateUi() {
        TextView tvCurrentLangDisplay = findViewById(R.id.tv_current_language_display);
        if ("english".equals(currentLanguage)) tvCurrentLangDisplay.setText("English");
        else if ("telugu".equals(currentLanguage)) tvCurrentLangDisplay.setText("Telugu");
        else if ("hindi".equals(currentLanguage)) tvCurrentLangDisplay.setText("Hindi");

        LinearLayout llEnglish = findViewById(R.id.ll_lang_english);
        LinearLayout llTelugu = findViewById(R.id.ll_lang_telugu);
        LinearLayout llHindi = findViewById(R.id.ll_lang_hindi);

        View badgeEnglish = findViewById(R.id.badge_english);
        View badgeTelugu = findViewById(R.id.badge_telugu);
        View badgeHindi = findViewById(R.id.badge_hindi);

        // Reset all
        llEnglish.setBackgroundResource(R.drawable.bg_lang_unselected);
        llTelugu.setBackgroundResource(R.drawable.bg_lang_unselected);
        llHindi.setBackgroundResource(R.drawable.bg_lang_unselected);

        badgeEnglish.setVisibility(View.GONE);
        badgeTelugu.setVisibility(View.GONE);
        badgeHindi.setVisibility(View.GONE);

        // Apply selected
        if ("english".equals(pendingLanguage)) {
            llEnglish.setBackgroundResource(R.drawable.bg_lang_selected);
            badgeEnglish.setVisibility(View.VISIBLE);
        } else if ("telugu".equals(pendingLanguage)) {
            llTelugu.setBackgroundResource(R.drawable.bg_lang_selected);
            badgeTelugu.setVisibility(View.VISIBLE);
        } else if ("hindi".equals(pendingLanguage)) {
            llHindi.setBackgroundResource(R.drawable.bg_lang_selected);
            badgeHindi.setVisibility(View.VISIBLE);
        }
    }

    private void confirmLanguageChange(String newLanguage, SharedPreferences prefs) {
        if (newLanguage.equals(currentLanguage)) return;

        final String langName;
        if ("telugu".equals(newLanguage)) langName = "Telugu";
        else if ("hindi".equals(newLanguage)) langName = "Hindi";
        else langName = "English";

        new AlertDialog.Builder(this)
            .setTitle("Change Language")
            .setMessage("Are you sure you want to change the app language to " + langName + "?")
            .setPositiveButton("Yes", (dialog, which) -> {
                pendingLanguage = newLanguage;
                
                String localeCode = "en";
                if ("telugu".equals(newLanguage)) localeCode = "te";
                else if ("hindi".equals(newLanguage)) localeCode = "hi";
                
                LanguageManager.setNewLocale(this, localeCode);
                
                currentLanguage = pendingLanguage;
                Toast.makeText(this, "Language updated to " + langName, Toast.LENGTH_SHORT).show();
                
                // Restart app to home screen to apply language globally
                Intent intent = new Intent(this, HomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            })
            .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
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
