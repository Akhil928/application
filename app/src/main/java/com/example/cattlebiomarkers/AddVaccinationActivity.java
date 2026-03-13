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

public class AddVaccinationActivity extends BaseActivity {

    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_vaccination);

        prefs = getSharedPreferences("UserPrefs", android.content.Context.MODE_PRIVATE);

        ImageView btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        Button btnAdd = findViewById(R.id.btn_add_vaccination_submit);

        EditText etName = findViewById(R.id.et_vaccine_name);
        EditText etDate = findViewById(R.id.et_date);
        EditText etCattleCount = findViewById(R.id.et_cattle_count);
        EditText etVet = findViewById(R.id.et_vet);
        EditText etPriority = findViewById(R.id.et_priority);
        EditText etStatus = findViewById(R.id.et_status);
        EditText etNotes = findViewById(R.id.et_notes);

        TextView tvErrName = findViewById(R.id.tv_err_vaccine_name);
        TextView tvErrDate = findViewById(R.id.tv_err_date);
        TextView tvErrCattleCount = findViewById(R.id.tv_err_cattle_count);

        btnAdd.setOnClickListener(v -> {
            boolean isValid = true;
            String name = etName.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String cattleCount = etCattleCount.getText().toString().trim();
            String vet = etVet.getText().toString().trim();
            String priority = etPriority.getText().toString().trim();
            String status = etStatus.getText().toString().trim();
            String notes = etNotes.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrName.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etName.setBackgroundResource(R.drawable.bg_input_field);
                tvErrName.setVisibility(View.GONE);
            }

            if (date.isEmpty()) {
                etDate.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrDate.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etDate.setBackgroundResource(R.drawable.bg_input_field);
                tvErrDate.setVisibility(View.GONE);
            }

            if (cattleCount.isEmpty()) {
                etCattleCount.setBackgroundResource(R.drawable.bg_input_red_outline);
                tvErrCattleCount.setVisibility(View.VISIBLE);
                isValid = false;
            } else {
                etCattleCount.setBackgroundResource(R.drawable.bg_input_field);
                tvErrCattleCount.setVisibility(View.GONE);
            }

            if (isValid) {
                int currentAdded = prefs.getInt("added_vaccination_count", 0);
                prefs.edit().putInt("added_vaccination_count", currentAdded + 1)
                     .putString("latest_vaccine_name", name)
                     .putString("latest_vaccine_date", date)
                     .putString("latest_vaccine_cattle_count", cattleCount)
                     .putString("latest_vaccine_vet", vet)
                     .putBoolean("new_vaccine_added", true)
                     .apply();
                
                Toast.makeText(this, "Vaccination Added Successfully", Toast.LENGTH_SHORT).show();
                finish(); // Return to VaccinationScheduleActivity where it will be picked up
            }
        });
    }
}
