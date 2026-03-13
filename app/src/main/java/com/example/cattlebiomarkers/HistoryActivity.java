package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HistoryActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        setupBottomNavigation();
        setupSearch();
    }

    private void setupSearch() {
        android.widget.EditText etSearch = findViewById(R.id.et_search_history);
        if (etSearch == null)
            return;

        LinearLayout item1 = findViewById(R.id.history_item_1);
        LinearLayout item2 = findViewById(R.id.history_item_2);
        LinearLayout item3 = findViewById(R.id.history_item_3);
        LinearLayout item4 = findViewById(R.id.history_item_4);

        // Data for the mockup items (changed to effectively final arrays to be modified
        // inside lambda)
        // Quick workaround for lambdas modifying variables
        final String[] textData = new String[] {
                "Holstein #1234 Healthy Feb 25, 2026 BCS: 3.5 ID: #001".toLowerCase(),
                "Jersey #5678 Needs Care Feb 20, 2026 BCS: 2.8 ID: #002".toLowerCase(),
                "Holstein #1234 Healthy Feb 15, 2026 BCS: 3.4 ID: #003".toLowerCase(),
                "Gir #9012 Healthy Feb 10, 2026 BCS: 3.2 ID: #004".toLowerCase()
        };

        // Click listeners to open Analysis Results
        View.OnClickListener clickListener = v -> {
            Intent intent = new Intent(this, AnalysisResultsActivity.class);
            startActivity(intent);
        };

        if (item1 != null)
            item1.setOnClickListener(clickListener);
        if (item2 != null)
            item2.setOnClickListener(clickListener);
        if (item3 != null)
            item3.setOnClickListener(clickListener);
        if (item4 != null)
            item4.setOnClickListener(clickListener);

        // Click listeners for removing items
        View btnClose1 = findViewById(R.id.btn_close_history_1);
        View btnClose2 = findViewById(R.id.btn_close_history_2);
        View btnClose3 = findViewById(R.id.btn_close_history_3);
        View btnClose4 = findViewById(R.id.btn_close_history_4);

        if (btnClose1 != null)
            btnClose1.setOnClickListener(v -> {
                if (item1 != null)
                    item1.setVisibility(View.GONE);
                textData[0] = ""; // Remove from search
            });
        if (btnClose2 != null)
            btnClose2.setOnClickListener(v -> {
                if (item2 != null)
                    item2.setVisibility(View.GONE);
                textData[1] = "";
            });
        if (btnClose3 != null)
            btnClose3.setOnClickListener(v -> {
                if (item3 != null)
                    item3.setVisibility(View.GONE);
                textData[2] = "";
            });
        if (btnClose4 != null)
            btnClose4.setOnClickListener(v -> {
                if (item4 != null)
                    item4.setVisibility(View.GONE);
                textData[3] = "";
            });

        etSearch.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();

                if (item1 != null)
                    item1.setVisibility(
                            textData[0].contains(query) && !textData[0].isEmpty() ? View.VISIBLE : View.GONE);
                if (item2 != null)
                    item2.setVisibility(
                            textData[1].contains(query) && !textData[1].isEmpty() ? View.VISIBLE : View.GONE);
                if (item3 != null)
                    item3.setVisibility(
                            textData[2].contains(query) && !textData[2].isEmpty() ? View.VISIBLE : View.GONE);
                if (item4 != null)
                    item4.setVisibility(
                            textData[3].contains(query) && !textData[3].isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
            }
        });
    }

    private void setupBottomNavigation() {
        View btnHome = findViewById(R.id.btn_home_nav);
        View btnScan = findViewById(R.id.btn_scan_nav);
        View btnProfile = findViewById(R.id.btn_profile_nav);

        // Highlight History
        ImageView ivHistory = findViewById(R.id.iv_history_nav);
        TextView tvHistory = findViewById(R.id.tv_history_nav);
        if (ivHistory != null && tvHistory != null) {
            ivHistory.setColorFilter(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green),
                    android.graphics.PorterDuff.Mode.SRC_IN);
            tvHistory.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green));
        }

        // Current tab in bottom nav is "History". Note this is assumed to be index 2.
        // Let's highlight the history icon in bottom nav (if the ID exists).
        // Since we are reusing layout_bottom_nav, we need to check how it's defined.
        // We will assume `btn_history_nav` or similar exists. Let's find out.
        // Assuming a standard layout based on the mockup.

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
