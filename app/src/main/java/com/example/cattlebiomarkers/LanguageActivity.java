package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class LanguageActivity extends BaseActivity {

    private ConstraintLayout cardEnglish, cardTelugu, cardHindi;
    private ImageView radioEnglish, radioTelugu, radioHindi;
    private View btnContinue;
    private String selectedLanguage = null; // No default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language);

        cardEnglish = findViewById(R.id.card_english);
        cardTelugu = findViewById(R.id.card_telugu);
        cardHindi = findViewById(R.id.card_hindi);

        radioEnglish = findViewById(R.id.radio_english);
        radioTelugu = findViewById(R.id.radio_telugu);
        radioHindi = findViewById(R.id.radio_hindi);

        btnContinue = findViewById(R.id.btn_continue);

        // Set click listeners
        cardEnglish.setOnClickListener(v -> selectLanguage("en"));
        cardTelugu.setOnClickListener(v -> selectLanguage("te"));
        cardHindi.setOnClickListener(v -> selectLanguage("hi"));


        btnContinue.setOnClickListener(v -> {
            if (selectedLanguage == null) {
                android.widget.Toast
                        .makeText(LanguageActivity.this, "Please select a language", android.widget.Toast.LENGTH_SHORT)
                        .show();
                return;
            }

            // Save language preference globally
            android.content.SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
            prefs.edit().putString("SelectedLanguage", selectedLanguage).apply();

            Intent intent = new Intent(LanguageActivity.this, LoginActivity.class);
            // Optionally pass explicitly to the next activity
            intent.putExtra("SelectedLanguage", selectedLanguage);
            startActivity(intent);
        });
    }

    private void selectLanguage(String lang) {
        selectedLanguage = lang;

        // Reset all
        cardEnglish.setBackgroundResource(R.drawable.bg_card_unselected);
        cardTelugu.setBackgroundResource(R.drawable.bg_card_unselected);
        cardHindi.setBackgroundResource(R.drawable.bg_card_unselected);

        radioEnglish.setVisibility(View.GONE);
        radioTelugu.setVisibility(View.GONE);
        radioHindi.setVisibility(View.GONE);

        // Select chosen
        switch (lang) {
            case "en":
                cardEnglish.setBackgroundResource(R.drawable.bg_card_selected);
                radioEnglish.setVisibility(View.VISIBLE);
                break;
            case "te":
                cardTelugu.setBackgroundResource(R.drawable.bg_card_selected);
                radioTelugu.setVisibility(View.VISIBLE);
                break;
            case "hi":
                cardHindi.setBackgroundResource(R.drawable.bg_card_selected);
                radioHindi.setVisibility(View.VISIBLE);
                break;
        }
    }
}
