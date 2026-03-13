package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.example.cattlebiomarkers.network.ApiClient;
import com.example.cattlebiomarkers.network.ApiService;
import java.util.Map;
import java.util.HashMap;

public class LoginActivity extends BaseActivity {

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etPhone = findViewById(R.id.et_phone);
        EditText etPassword = findViewById(R.id.et_password);
        ImageView ivTogglePassword = findViewById(R.id.iv_toggle_password);
        TextView tvForgotPassword = findViewById(R.id.tv_forgot_password);

        // Retrieve selected language from SharedPreferences
        android.content.SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        String selectedLanguage = prefs.getString("SelectedLanguage", "en");
        android.widget.Toast.makeText(this, "Selected Language: " + selectedLanguage, android.widget.Toast.LENGTH_SHORT)
                .show();

        findViewById(R.id.btn_login).setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (phone.isEmpty() || password.isEmpty()) {
                android.widget.Toast.makeText(LoginActivity.this, "Please enter phone and password",
                        android.widget.Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone.length() != 10) {
                android.widget.Toast.makeText(LoginActivity.this, "Please enter a valid 10-digit phone number",
                        android.widget.Toast.LENGTH_SHORT).show();
                return;
            }

            ApiService apiService = ApiClient.getClient().create(ApiService.class);
            Map<String, Object> credentials = new HashMap<>();
            credentials.put("phone_number", phone);
            credentials.put("password", password);

            apiService.loginUser(credentials).enqueue(new Callback<Map<String, Object>>() {
                @Override
                public void onResponse(Call<Map<String, Object>> call, Response<Map<String, Object>> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        // Successful login
                        android.content.SharedPreferences userPrefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                        
                        // Just use generic name if real name isn't returned for now
                        String returnedName = "Farmer User"; 
                        
                        userPrefs.edit()
                            .putString("user_phone", "+91 " + phone)
                            .putString("user_name", returnedName)
                            .apply();

                        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    } else {
                        // Fallback to check local SharedPreferences in case backend is down or not synced
                        android.content.SharedPreferences regPrefs = getSharedPreferences("RegisteredUsersPrefs", MODE_PRIVATE);
                        String savedPassword = regPrefs.getString(phone + "_password", null);
                        
                        if (savedPassword != null && savedPassword.equals(password)) {
                            // Local fallback successful
                            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                            finish();
                        } else {
                            android.widget.Toast.makeText(LoginActivity.this, "Invalid credentials or Server Error", android.widget.Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<Map<String, Object>> call, Throwable t) {
                    // Fallback to local
                    android.content.SharedPreferences regPrefs = getSharedPreferences("RegisteredUsersPrefs", MODE_PRIVATE);
                    String savedPassword = regPrefs.getString(phone + "_password", null);
                    
                    if (savedPassword != null && savedPassword.equals(password)) {
                        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    } else {
                        android.widget.Toast.makeText(LoginActivity.this, "Network Error: " + t.getMessage(), android.widget.Toast.LENGTH_SHORT).show();
                    }
                }
            });
        });

        TextView tvRegister = findViewById(R.id.tv_register);

        ivTogglePassword.setOnClickListener(v -> {
            isPasswordVisible = !isPasswordVisible;
            if (isPasswordVisible) {
                etPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                // Optionally change icon to eye_off
            } else {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                // Optionally change icon to eye
            }
            etPassword.setSelection(etPassword.getText().length());
        });

        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
