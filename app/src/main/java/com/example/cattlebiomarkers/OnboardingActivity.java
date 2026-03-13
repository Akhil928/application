package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends BaseActivity {

    private Handler handler;
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        handler = new Handler(Looper.getMainLooper());
        runnable = () -> {
            startNextActivity();
        };

        // Auto transition to Language Screen after 2.5 seconds
        handler.postDelayed(runnable, 2500);

        // Allow clicking anywhere to skip
        findViewById(R.id.onboarding_root).setOnClickListener(v -> {
            handler.removeCallbacks(runnable);
            startNextActivity();
        });
    }

    private void startNextActivity() {
        Intent intent = new Intent(OnboardingActivity.this, LanguageActivity.class);
        startActivity(intent);
        finish();
    }
}
