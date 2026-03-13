package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        ImageView btnBack = findViewById(R.id.btn_back);
        TextView tvBackToLogin = findViewById(R.id.tv_back_to_login);

        btnBack.setOnClickListener(v -> finish());
        tvBackToLogin.setOnClickListener(v -> finish());

        android.widget.EditText etPhone = findViewById(R.id.et_phone);

        findViewById(R.id.btn_send_otp).setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();
            if (phone.isEmpty()) {
                android.widget.Toast.makeText(this, "Please enter your phone number", android.widget.Toast.LENGTH_SHORT)
                        .show();
                return;
            }

            if (phone.length() != 10) {
                android.widget.Toast
                        .makeText(this, "Please enter a valid 10-digit phone number", android.widget.Toast.LENGTH_SHORT)
                        .show();
                return;
            }

            Intent intent = new Intent(ForgotPasswordActivity.this, EnterOtpActivity.class);
            intent.putExtra("phone", phone);
            startActivity(intent);
            finish();
        });
    }
}
