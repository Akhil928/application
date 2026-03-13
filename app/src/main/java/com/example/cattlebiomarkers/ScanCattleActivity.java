package com.example.cattlebiomarkers;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class ScanCattleActivity extends BaseActivity {

    private LinearLayout llEmptyState;
    private FrameLayout flCapturedState;
    private LinearLayout llActionEmpty;
    private LinearLayout llActionCaptured;
    private ImageView ivCapturedPhoto;

    private ActivityResultLauncher<Void> takePhotoLauncher;
    private ActivityResultLauncher<String> pickGalleryLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan_cattle);

        // Register Activity Result Launchers
        takePhotoLauncher = registerForActivityResult(
                new ActivityResultContracts.TakePicturePreview(),
                result -> {
                    if (result != null) {
                        ivCapturedPhoto.setImageBitmap(result);
                        ivCapturedPhoto.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        showCapturedState();
                    }
                }
        );

        pickGalleryLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        ivCapturedPhoto.setImageURI(uri);
                        ivCapturedPhoto.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        showCapturedState();
                    }
                }
        );

        // Header Back Button
        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Setup States
        llEmptyState = findViewById(R.id.ll_empty_state);
        flCapturedState = findViewById(R.id.fl_captured_state);
        llActionEmpty = findViewById(R.id.ll_action_empty);
        llActionCaptured = findViewById(R.id.ll_action_captured);
        ivCapturedPhoto = findViewById(R.id.iv_captured_photo);

        // Action Buttons
        LinearLayout btnTakePhoto = findViewById(R.id.btn_take_photo);
        LinearLayout btnUploadGallery = findViewById(R.id.btn_upload_gallery);
        ImageView btnRemovePhoto = findViewById(R.id.btn_remove_photo);
        View btnTakeAnother = findViewById(R.id.btn_take_another);

        if (btnTakePhoto != null) {
            btnTakePhoto.setOnClickListener(v -> takePhotoLauncher.launch(null));
        }
        if (btnUploadGallery != null) {
            btnUploadGallery.setOnClickListener(v -> pickGalleryLauncher.launch("image/*"));
        }

        // Remove Photo action
        View.OnClickListener mockRemoveAction = v -> showEmptyState();
        if (btnRemovePhoto != null)
            btnRemovePhoto.setOnClickListener(mockRemoveAction);
        if (btnTakeAnother != null)
            btnTakeAnother.setOnClickListener(v -> takePhotoLauncher.launch(null));

        View btnAnalyze = findViewById(R.id.btn_analyze);
        if (btnAnalyze != null) {
            btnAnalyze.setOnClickListener(v -> {
                // Increment Global Scans Tracker
                android.content.SharedPreferences userPrefs = getSharedPreferences("UserPrefs", android.content.Context.MODE_PRIVATE);
                int currentScans = userPrefs.getInt("total_scans", 0);
                userPrefs.edit().putInt("total_scans", currentScans + 1).apply();

                Intent intent = new Intent(ScanCattleActivity.this, AnalysisProgressActivity.class);
                startActivity(intent);
            });
        }

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        LinearLayout btnHome = findViewById(R.id.btn_home_nav);
        LinearLayout btnHistory = findViewById(R.id.btn_history_nav);
        LinearLayout btnProfile = findViewById(R.id.btn_profile_nav);

        // Highlight Scan
        ImageView ivScan = findViewById(R.id.iv_scan_nav);
        android.widget.TextView tvScan = findViewById(R.id.tv_scan_nav);
        if (ivScan != null && tvScan != null) {
            ivScan.setColorFilter(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green),
                    android.graphics.PorterDuff.Mode.SRC_IN);
            tvScan.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.primary_green));
        }

        if (btnHome != null) {
            btnHome.setOnClickListener(v -> {
                Intent intent = new Intent(ScanCattleActivity.this, HomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            });
        }

        if (btnHistory != null) {
            btnHistory.setOnClickListener(v -> {
                Intent intent = new Intent(ScanCattleActivity.this, HistoryActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            });
        }

        if (btnProfile != null) {
            btnProfile.setOnClickListener(v -> {
                Intent intent = new Intent(ScanCattleActivity.this, ProfileActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            });
        }
    }

    private void showCapturedState() {
        llEmptyState.setVisibility(View.GONE);
        llActionEmpty.setVisibility(View.GONE);

        flCapturedState.setVisibility(View.VISIBLE);
        llActionCaptured.setVisibility(View.VISIBLE);
    }

    private void showEmptyState() {
        flCapturedState.setVisibility(View.GONE);
        llActionCaptured.setVisibility(View.GONE);

        llEmptyState.setVisibility(View.VISIBLE);
        llActionEmpty.setVisibility(View.VISIBLE);

        ivCapturedPhoto.setImageDrawable(null);
    }
}
