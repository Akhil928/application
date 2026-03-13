package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class AnalysisResultsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analysis_results);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        findViewById(R.id.btn_download).setOnClickListener(v -> {
            android.view.View rootView = findViewById(android.R.id.content);
            if (rootView != null) {
                saveViewAsImage(rootView);
            }
        });

        findViewById(R.id.btn_share).setOnClickListener(v -> {
            android.view.View rootView = findViewById(android.R.id.content);
            if (rootView != null) {
                shareViewAsImage(rootView);
            }
        });

        // Navigation to details screens
        findViewById(R.id.btn_breed_details).setOnClickListener(v -> {
            startActivity(new Intent(this, BreedDetailsActivity.class));
        });

        findViewById(R.id.btn_age_details).setOnClickListener(v -> {
            startActivity(new Intent(this, BreedDetailsActivity.class));
        });

        findViewById(R.id.btn_health_status).setOnClickListener(v -> {
            startActivity(new Intent(this, HealthStatusActivity.class));
        });

        findViewById(R.id.btn_disease_analysis).setOnClickListener(v -> {
            startActivity(new Intent(this, DiseaseAnalysisActivity.class));
        });

        findViewById(R.id.btn_view_vaccination).setOnClickListener(v -> {
            startActivity(new Intent(this, VaccinationScheduleActivity.class));
        });

        findViewById(R.id.btn_scan_another).setOnClickListener(v -> {
            Intent intent = new Intent(this, ScanCattleActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        // Bottom Navigation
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

    private void saveViewAsImage(android.view.View view) {
        android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(view.getWidth(), view.getHeight(), android.graphics.Bitmap.Config.ARGB_8888);
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
        view.draw(canvas);

        String fileName = "Analysis_Result_" + System.currentTimeMillis() + ".jpg";
        java.io.OutputStream fos = null;

        try {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                android.content.ContentResolver resolver = getContentResolver();
                android.content.ContentValues contentValues = new android.content.ContentValues();
                contentValues.put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, fileName);
                contentValues.put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "image/jpeg");
                contentValues.put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, android.os.Environment.DIRECTORY_PICTURES);
                android.net.Uri imageUri = resolver.insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                if (imageUri != null) {
                    fos = resolver.openOutputStream(imageUri);
                }
            } else {
                String imagesDir = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES).toString();
                java.io.File image = new java.io.File(imagesDir, fileName);
                fos = new java.io.FileOutputStream(image);
            }
            
            if (fos != null) {
                bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 100, fos);
                fos.flush();
                fos.close();
                android.widget.Toast.makeText(this, "Result saved to Pictures successfully", android.widget.Toast.LENGTH_SHORT).show();
            } else {
                android.widget.Toast.makeText(this, "Failed to save image", android.widget.Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            android.widget.Toast.makeText(this, "Failed to save image: " + e.getMessage(), android.widget.Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void shareViewAsImage(android.view.View view) {
        android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(view.getWidth(), view.getHeight(), android.graphics.Bitmap.Config.ARGB_8888);
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
        view.draw(canvas);

        try {
            java.io.File cachePath = new java.io.File(getCacheDir(), "images");
            cachePath.mkdirs(); // don't forget to make the directory
            java.io.File file = new java.io.File(cachePath, "shared_image.png");
            java.io.FileOutputStream stream = new java.io.FileOutputStream(file); // overwrites this image every time
            bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, stream);
            stream.close();

            android.net.Uri contentUri = androidx.core.content.FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file);

            if (contentUri != null) {
                Intent shareIntent = new Intent();
                shareIntent.setAction(Intent.ACTION_SEND);
                shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION); // temp permission for receiving app to read this file
                shareIntent.setDataAndType(contentUri, getContentResolver().getType(contentUri));
                shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri);
                startActivity(Intent.createChooser(shareIntent, "Share Analysis Results"));
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
            android.widget.Toast.makeText(this, "Failed to share image", android.widget.Toast.LENGTH_SHORT).show();
        }
    }
}
