package com.example.cattlebiomarkers;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.example.cattlebiomarkers.network.ApiClient;
import com.example.cattlebiomarkers.network.ApiService;
import java.util.Map;
import java.util.HashMap;

public class RegisterActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        ImageView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish()); // Go back to previous screen

        android.widget.EditText etName = findViewById(R.id.et_name);
        android.widget.EditText etPhone = findViewById(R.id.et_phone_reg);
        android.widget.EditText etLocation = findViewById(R.id.et_location);
        android.widget.EditText etPassword = findViewById(R.id.et_password_reg);

        findViewById(R.id.btn_register).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String location = etLocation.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty() || location.isEmpty() || password.isEmpty()) {
                android.widget.Toast.makeText(this, "Please fill all fields", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone.length() != 10) {
                android.widget.Toast
                        .makeText(this, "Please enter a valid 10-digit phone number", android.widget.Toast.LENGTH_SHORT)
                        .show();
                return;
            }

            // Retrofit API Call
            ApiService apiService = ApiClient.getClient().create(ApiService.class);
            Map<String, Object> userData = new HashMap<>();
            userData.put("full_name", name);
            userData.put("phone_number", phone);
            userData.put("location", location);
            userData.put("password", password);

            apiService.registerUser(userData).enqueue(new Callback<Map<String, Object>>() {
                @Override
                public void onResponse(Call<Map<String, Object>> call, Response<Map<String, Object>> response) {
                    if (response.isSuccessful()) {
                        // Fallback local save
                        android.content.SharedPreferences regPrefs = getSharedPreferences("RegisteredUsersPrefs", MODE_PRIVATE);
                        regPrefs.edit()
                                .putString(phone + "_name", name)
                                .putString(phone + "_password", password)
                                .apply();

                        android.widget.Toast.makeText(RegisterActivity.this, "Registration Successful!", android.widget.Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        android.widget.Toast.makeText(RegisterActivity.this, "Registration Failed", android.widget.Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Map<String, Object>> call, Throwable t) {
                    android.widget.Toast.makeText(RegisterActivity.this, "Network Error: " + t.getMessage(), android.widget.Toast.LENGTH_LONG).show();
                }
            });
        });
    }
}
