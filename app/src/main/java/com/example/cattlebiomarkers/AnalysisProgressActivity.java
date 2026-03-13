package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AnalysisProgressActivity extends BaseActivity {

    private int progressStatus = 0;
    private Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analysis_progress);

        TextView tvProgressPercent = findViewById(R.id.tv_progress_percent);
        ProgressBar pbAnalysis = findViewById(R.id.pb_analysis);

        // Fetch checklist container
        LinearLayout llChecklist = findViewById(R.id.ll_checklist);

        // Hide all children initially
        for (int i = 0; i < llChecklist.getChildCount(); i++) {
            llChecklist.getChildAt(i).setVisibility(View.INVISIBLE);
        }

        // Start from 0
        pbAnalysis.setProgress(0);
        tvProgressPercent.setText("0%");

        // Animate progress over 3 seconds (3000ms)
        // 100 steps -> 30ms per step
        new Thread(() -> {
            while (progressStatus < 100) {
                progressStatus += 1;
                // Update the progress bar and display on UI thread
                handler.post(() -> {
                    pbAnalysis.setProgress(progressStatus);
                    tvProgressPercent.setText(progressStatus + "%");

                    // Reveal checklist items dynamically
                    int childCount = llChecklist.getChildCount();
                    int itemsToReveal = (progressStatus * childCount) / 100;

                    for (int i = 0; i < itemsToReveal; i++) {
                        View child = llChecklist.getChildAt(i);
                        if (child.getVisibility() != View.VISIBLE) {
                            child.setVisibility(View.VISIBLE);
                        }
                    }
                });
                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            // Once 100% is reached, wait a fraction of a second, then open Results
            handler.postDelayed(() -> {
                Intent intent = new Intent(AnalysisProgressActivity.this, AnalysisResultsActivity.class);
                startActivity(intent);
                finish();
            }, 200);

        }).start();
    }
}
