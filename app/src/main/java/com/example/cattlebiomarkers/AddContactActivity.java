package com.example.cattlebiomarkers;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddContactActivity extends BaseActivity {

    private SharedPreferences prefs;
    private int editIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        prefs = getSharedPreferences("UserPrefs", android.content.Context.MODE_PRIVATE);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        Button btnSave = findViewById(R.id.btn_save_contact);
        TextView tvHeaderTitle = findViewById(R.id.tv_header_title);

        EditText etName = findViewById(R.id.et_contact_name);
        EditText etSpecialty = findViewById(R.id.et_contact_specialty);
        EditText etPhone = findViewById(R.id.et_contact_phone);
        EditText etDistance = findViewById(R.id.et_contact_distance);

        TextView tvErrName = findViewById(R.id.tv_err_contact_name);
        TextView tvErrPhone = findViewById(R.id.tv_err_contact_phone);

        // Check if we are editing an existing contact
        editIndex = getIntent().getIntExtra("EDIT_CONTACT_INDEX", -1);
        if (editIndex != -1) {
            tvHeaderTitle.setText("Edit Contact");
            btnSave.setText("Save Changes");
            
            etName.setText(getIntent().getStringExtra("EDIT_CONTACT_NAME"));
            etSpecialty.setText(getIntent().getStringExtra("EDIT_CONTACT_ROLE"));
            etPhone.setText(getIntent().getStringExtra("EDIT_CONTACT_PHONE"));
            String distance = getIntent().getStringExtra("EDIT_CONTACT_DISTANCE");
            if (distance != null && distance.equals("N/A")) {
                etDistance.setText("");
            } else if (distance != null) {
                etDistance.setText(distance.replace(" km", ""));
            }
        }

        btnSave.setOnClickListener(v -> {
            boolean isValid = true;
            String name = etName.getText().toString().trim();
            String specialty = etSpecialty.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String distance = etDistance.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrName.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etName.setBackgroundResource(R.drawable.bg_input_field);
                tvErrName.setVisibility(View.GONE);
            }

            if (phone.isEmpty()) {
                etPhone.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrPhone.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etPhone.setBackgroundResource(R.drawable.bg_input_field);
                tvErrPhone.setVisibility(View.GONE);
            }

            if (isValid) {
                if (distance.isEmpty()) {
                    distance = "N/A";
                } else if (!distance.endsWith("km") && !distance.endsWith("km ")) {
                    distance = distance + " km";
                }

                // Pass data back via SharedPreferences for simplicity, matching previous pattern
                prefs.edit().putString("latest_contact_name", name)
                     .putString("latest_contact_role", specialty)
                     .putString("latest_contact_phone", phone)
                     .putString("latest_contact_distance", distance)
                     .putInt("latest_contact_edit_index", editIndex)
                     .putBoolean("new_contact_added", true)
                     .apply();
                     
                Toast.makeText(this, editIndex != -1 ? "Contact updated successfully" : "Contact added successfully", Toast.LENGTH_SHORT).show();
                finish(); // Return to EmergencyContactsActivity
            }
        });
    }
}
