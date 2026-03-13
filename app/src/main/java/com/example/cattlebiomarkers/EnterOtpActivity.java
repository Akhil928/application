package com.example.cattlebiomarkers;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class EnterOtpActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enter_otp);

        String phoneNum = getIntent().getStringExtra("phone");
        if (phoneNum != null && !phoneNum.isEmpty()) {
            android.widget.TextView tvPhone = findViewById(R.id.tv_phone_number_sent);
            if (tvPhone != null) {
                tvPhone.setText("+91 " + phoneNum);
            }
        }

        ImageView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        android.widget.EditText et1 = findViewById(R.id.et_otp_1);
        android.widget.EditText et2 = findViewById(R.id.et_otp_2);
        android.widget.EditText et3 = findViewById(R.id.et_otp_3);
        android.widget.EditText et4 = findViewById(R.id.et_otp_4);

        setupOtpInput(et1, et2, null);
        setupOtpInput(et2, et3, et1);
        setupOtpInput(et3, et4, et2);
        setupOtpInput(et4, null, et3);

        findViewById(R.id.btn_verify_otp).setOnClickListener(v -> {
            String otp1 = et1.getText().toString().trim();
            String otp2 = et2.getText().toString().trim();
            String otp3 = et3.getText().toString().trim();
            String otp4 = et4.getText().toString().trim();

            if (otp1.isEmpty() || otp2.isEmpty() || otp3.isEmpty() ||
                    otp4.isEmpty()) {
                android.widget.Toast
                        .makeText(this, "Please enter the complete 4-digit OTP", android.widget.Toast.LENGTH_SHORT)
                        .show();
                return;
            }

            // Next mapped screen: Reset Password
            Intent intent = new Intent(EnterOtpActivity.this, ResetPasswordActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void setupOtpInput(android.widget.EditText currentBox, android.widget.EditText nextBox,
            android.widget.EditText prevBox) {
        currentBox.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {
                if (s.length() == 1 && nextBox != null) {
                    nextBox.requestFocus();
                }
            }
        });

        currentBox.setOnKeyListener((v, keyCode, event) -> {
            if (event.getAction() == android.view.KeyEvent.ACTION_DOWN
                    && keyCode == android.view.KeyEvent.KEYCODE_DEL) {
                if (currentBox.getText().toString().isEmpty() && prevBox != null) {
                    prevBox.requestFocus();
                    prevBox.setText("");
                    return true;
                }
            }
            return false;
        });
    }
}
