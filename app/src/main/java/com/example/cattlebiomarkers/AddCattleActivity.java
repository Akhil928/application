package com.example.cattlebiomarkers;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.example.cattlebiomarkers.network.ApiClient;
import com.example.cattlebiomarkers.network.ApiService;
import java.util.Map;
import java.util.HashMap;

public class AddCattleActivity extends BaseActivity {

    private ActivityResultLauncher<Intent> photoLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_cattle);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        Button btnCancel = findViewById(R.id.btn_cancel);
        if (btnCancel != null) {
            btnCancel.setOnClickListener(v -> finish());
        }

        photoLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Toast.sendMessage(this, "Photo loaded successfully", Toast.LENGTH_SHORT).show();
                }
            }
        );

        LinearLayout llUploadPhoto = findViewById(R.id.ll_upload_photo);
        if (llUploadPhoto != null) {
            llUploadPhoto.setOnClickListener(v -> showUploadOptionsDialog());
        }

        Button btnAdd = findViewById(R.id.btn_add_to_herd);
        if (btnAdd != null) {
            btnAdd.setOnClickListener(v -> {
                android.widget.EditText etName = findViewById(R.id.et_cattle_name);
                android.widget.EditText etId = findViewById(R.id.et_cattle_id);
                android.widget.EditText etBreed = findViewById(R.id.et_cattle_breed);
                android.widget.EditText etGender = findViewById(R.id.et_cattle_gender);
                android.widget.EditText etAge = findViewById(R.id.et_cattle_age);
                android.widget.EditText etWeight = findViewById(R.id.et_cattle_weight);

                boolean isValid = true;
                if (etName != null && etName.getText().toString().trim().isEmpty())
                    isValid = false;
                if (etId != null && etId.getText().toString().trim().isEmpty())
                    isValid = false;
                if (etBreed != null && etBreed.getText().toString().trim().isEmpty())
                    isValid = false;
                if (etGender != null && etGender.getText().toString().trim().isEmpty())
                    isValid = false;
                if (etAge != null && etAge.getText().toString().trim().isEmpty())
                    isValid = false;
                if (etWeight != null && etWeight.getText().toString().trim().isEmpty())
                    isValid = false;

                if (!isValid) {
                    Toast.sendMessage(this, "Please fill in all required details", Toast.LENGTH_SHORT).show();
                    return;
                }

                ApiService apiService = ApiClient.getClient().create(ApiService.class);
                Map<String, Object> cattleData = new HashMap<>();
                cattleData.put("name", etName.getText().toString().trim());
                cattleData.put("cattle_id", etId.getText().toString().trim());
                cattleData.put("breed", etBreed.getText().toString().trim());
                cattleData.put("gender", etGender.getText().toString().trim());
                cattleData.put("age", etAge.getText().toString().trim());
                cattleData.put("weight", etWeight.getText().toString().trim());

                apiService.addCattle(cattleData).enqueue(new Callback<Map<String, Object>>() {
                    @Override
                    public void onResponse(Call<Map<String, Object>> call, Response<Map<String, Object>> response) {
                        if (response.isSuccessful()) {
                            // Fallback save for local mocking support
                            android.content.SharedPreferences prefs = getSharedPreferences("NewCattlePrefs", android.content.Context.MODE_PRIVATE);
                            android.content.SharedPreferences.Editor editor = prefs.edit();
                            editor.putBoolean("hasNewCattle", true);
                            editor.putString("name", etName.getText().toString().trim());
                            editor.putString("breed", etBreed.getText().toString().trim());
                            editor.putString("id", etId.getText().toString().trim());
                            editor.putString("age", etAge.getText().toString().trim());
                            editor.apply();

                            android.content.SharedPreferences userPrefs = getSharedPreferences("UserPrefs", android.content.Context.MODE_PRIVATE);
                            int currentCattleCount = userPrefs.getInt("total_cattle", 0);
                            userPrefs.edit().putInt("total_cattle", currentCattleCount + 1).apply();

                            Toast.sendMessage(AddCattleActivity.this, "Added to Herd!", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.sendMessage(AddCattleActivity.this, "Failed to Add Cattle", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call, Throwable t) {
                        Toast.sendMessage(AddCattleActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            });
        }

        setupBottomNavigation();
    }

    private void showUploadOptionsDialog() {
        BottomSheetDialog dialog = new BottomSheetDialog(this);
        View view = getLayoutInflater().inflate(R.layout.layout_bottom_sheet_upload, null);
        dialog.setContentView(view);

        View optionCamera = view.findViewById(R.id.ll_option_camera);
        View optionGallery = view.findViewById(R.id.ll_option_gallery);
        View optionFiles = view.findViewById(R.id.ll_option_files);

        if (optionCamera != null) {
            optionCamera.setOnClickListener(v -> {
                dialog.dismiss();
                Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                    photoLauncher.launch(takePictureIntent);
                } else {
                    Toast.sendMessage(this, "No Camera App Found", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (optionGallery != null) {
            optionGallery.setOnClickListener(v -> {
                dialog.dismiss();
                Intent pickPhoto = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                photoLauncher.launch(pickPhoto);
            });
        }

        if (optionFiles != null) {
            optionFiles.setOnClickListener(v -> {
                dialog.dismiss();
                Intent getFile = new Intent(Intent.ACTION_GET_CONTENT);
                getFile.setType("image/*");
                photoLauncher.launch(getFile);
            });
        }

        dialog.show();
    }

    // Custom Toast Wrapper implementation if actual method differs
    private static class Toast {
        public static final int LENGTH_SHORT = 0;

        public static android.widget.Toast sendMessage(android.content.Context ctx, CharSequence text, int duration) {
            return android.widget.Toast.makeText(ctx, text, duration);
        }
    }

    private void setupBottomNavigation() {
        LinearLayout btnHome = findViewById(R.id.btn_nav_home);
        if (btnHome != null)
            btnHome.setOnClickListener(v -> finish());
    }
}
