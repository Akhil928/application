package com.example.cattlebiomarkers;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class ReportsActivity extends BaseActivity {

    private TextView tabWeek, tabMonth;
    private TextView tvTotalScans, tvHealthyRate, tvScansTrend, tvHealthTrend, tvInsight;
    private int totalAnalyses = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        totalAnalyses = prefs.getInt("total_scans", 0);

        tabWeek = findViewById(R.id.tab_week);
        tabMonth = findViewById(R.id.tab_month);

        tvTotalScans = findViewById(R.id.tv_total_scans);
        tvHealthyRate = findViewById(R.id.tv_healthy_rate);
        tvScansTrend = findViewById(R.id.tv_scans_trend);
        tvHealthTrend = findViewById(R.id.tv_health_trend);
        tvInsight = findViewById(R.id.tv_insight);

        tabWeek.setOnClickListener(v -> updateTabSelection("week"));
        tabMonth.setOnClickListener(v -> updateTabSelection("month"));

        // Default selection
        updateTabSelection("month");

        findViewById(R.id.btn_filter).setOnClickListener(v -> {
            android.view.View reportContent = findViewById(R.id.ll_report_content);
            if (reportContent != null) {
                saveViewAsPdf(reportContent);
            }
        });

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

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

    private void updateTabSelection(String period) {
        // Reset all tabs
        resetTab(tabWeek);
        resetTab(tabMonth);

        // Set active tab
        if ("week".equals(period)) {
            setActiveTab(tabWeek);
            updateDataForWeek();
        } else if ("month".equals(period)) {
            setActiveTab(tabMonth);
            updateDataForMonth();
        }
    }

    private void resetTab(TextView tab) {
        tab.setBackground(null);
        tab.setTextColor(Color.parseColor("#FFFFFF"));
        tab.setTypeface(null, Typeface.NORMAL);
    }

    private void setActiveTab(TextView tab) {
        tab.setBackgroundResource(R.drawable.bg_toggle_selected);
        tab.setTextColor(Color.parseColor("#00C853"));
        tab.setTypeface(null, Typeface.BOLD);
    }

    private void updateDataForWeek() {
        int scans = totalAnalyses > 0 ? (int)(totalAnalyses * 0.3) : 56;
        tvTotalScans.setText(String.valueOf(scans));
        tvHealthyRate.setText("89.2%");
        tvScansTrend.setText("+8%");
        tvHealthTrend.setText("+2%");
        tvInsight.setText("Insight: Healthy cattle remained stable this week. 1 cattle needs immediate attention.");
    }

    private void updateDataForMonth() {
        int scans = totalAnalyses > 0 ? totalAnalyses : 248;
        tvTotalScans.setText(String.valueOf(scans));
        tvHealthyRate.setText("87.5%");
        tvScansTrend.setText("+12%");
        tvHealthTrend.setText("+5%");
        tvInsight.setText("Insight: Healthy cattle increased by 12% this month. 3 cattle need immediate attention.");
    }

    private void saveViewAsPdf(android.view.View view) {
        android.graphics.pdf.PdfDocument document = new android.graphics.pdf.PdfDocument();
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            android.widget.Toast.makeText(this, "View not fully rendered yet", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }

        android.graphics.pdf.PdfDocument.PageInfo pageInfo = new android.graphics.pdf.PdfDocument.PageInfo.Builder(width, height, 1).create();
        android.graphics.pdf.PdfDocument.Page page = document.startPage(pageInfo);

        android.graphics.Canvas canvas = page.getCanvas();
        canvas.drawColor(Color.parseColor("#FAFAFA"));
        view.draw(canvas);

        document.finishPage(page);

        String fileName = "Reports_" + System.currentTimeMillis() + ".pdf";
        java.io.OutputStream fos = null;

        try {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                android.content.ContentResolver resolver = getContentResolver();
                android.content.ContentValues contentValues = new android.content.ContentValues();
                contentValues.put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, fileName);
                contentValues.put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "application/pdf");
                contentValues.put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, android.os.Environment.DIRECTORY_DOWNLOADS);
                android.net.Uri pdfUri = resolver.insert(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                if (pdfUri != null) {
                    fos = resolver.openOutputStream(pdfUri);
                }
            } else {
                String downloadsDir = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS).toString();
                java.io.File pdfFile = new java.io.File(downloadsDir, fileName);
                fos = new java.io.FileOutputStream(pdfFile);
            }

            if (fos != null) {
                document.writeTo(fos);
                fos.flush();
                fos.close();
                document.close();
                android.widget.Toast.makeText(this, "Report saved as PDF to Downloads", android.widget.Toast.LENGTH_LONG).show();
            } else {
                android.widget.Toast.makeText(this, "Failed to create PDF", android.widget.Toast.LENGTH_SHORT).show();
                document.close();
            }
        } catch (Exception e) {
            android.widget.Toast.makeText(this, "Failed to save PDF: " + e.getMessage(), android.widget.Toast.LENGTH_SHORT).show();
            e.printStackTrace();
            document.close();
        }
    }
}

