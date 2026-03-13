package com.example.cattlebiomarkers;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class EmergencyContactsActivity extends BaseActivity {

    private LinearLayout llContactsContainer;
    private TextView tvContactsCount;
    private List<Contact> contactList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_contacts);

        llContactsContainer = findViewById(R.id.ll_contacts_container);
        tvContactsCount = findViewById(R.id.tv_contacts_count);

        // Header Navigation
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        // Bottom Navigation
        setupBottomNavigation();

        // Add Contact Button
        findViewById(R.id.btn_add_contact).setOnClickListener(v -> navigateToAddContact(null, -1));

        // Load initial mock data
        loadMockContacts();
        renderContacts();
    }

    private void loadMockContacts() {
        contactList.add(new Contact("Dr. Rajesh Sharma", "General Veterinarian", "2.5 km", "+91 98765 12345"));
        contactList.add(new Contact("Dr. Priya Patel", "Cattle Specialist", "5.2 km", "+91 98765 67890"));
        contactList.add(new Contact("Animal Hospital", "Emergency Care", "8.0 km", "+91 98765 11111"));
    }

    private void renderContacts() {
        llContactsContainer.removeAllViews();
        tvContactsCount.setText("Veterinary Contacts (" + contactList.size() + ")");

        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < contactList.size(); i++) {
            Contact contact = contactList.get(i);
            View contactView = inflater.inflate(R.layout.item_veterinary_contact, llContactsContainer, false);

            TextView tvName = contactView.findViewById(R.id.tv_contact_name);
            TextView tvRole = contactView.findViewById(R.id.tv_contact_role);
            TextView tvDistance = contactView.findViewById(R.id.tv_distance);
            TextView tvCallNumber = contactView.findViewById(R.id.tv_call_number);

            tvName.setText(contact.name);
            tvRole.setText(contact.role);
            tvDistance.setText(contact.distance);
            tvCallNumber.setText("Call " + contact.phone);

            // Call Setup
            contactView.findViewById(R.id.btn_call_contact).setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + contact.phone.replaceAll("[^0-9+]", "")));
                startActivity(intent);
            });

            // Edit Setup
            final int editIndex = i;
            contactView.findViewById(R.id.btn_edit_contact).setOnClickListener(v -> {
                navigateToAddContact(contact, editIndex);
            });

            // Delete Setup (Mock - actually removes)
            final int index = i;
            contactView.findViewById(R.id.btn_delete_contact).setOnClickListener(v -> {
                contactList.remove(index);
                renderContacts();
                Toast.makeText(this, "Contact removed", Toast.LENGTH_SHORT).show();
            });

            llContactsContainer.addView(contactView);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        android.content.SharedPreferences prefs = getSharedPreferences("UserPrefs", android.content.Context.MODE_PRIVATE);
        if (prefs.getBoolean("new_contact_added", false)) {
            String name = prefs.getString("latest_contact_name", "");
            String role = prefs.getString("latest_contact_role", "");
            String phone = prefs.getString("latest_contact_phone", "");
            String distance = prefs.getString("latest_contact_distance", "");
            int editIndex = prefs.getInt("latest_contact_edit_index", -1);

            if (editIndex != -1 && editIndex < contactList.size()) {
                // Update existing
                contactList.set(editIndex, new Contact(name, role, distance, phone));
            } else {
                // Add new
                contactList.add(new Contact(name, role, distance, phone));
            }

            renderContacts();
            prefs.edit().putBoolean("new_contact_added", false).apply();
        }
    }

    private void navigateToAddContact(Contact existingContact, int index) {
        Intent intent = new Intent(this, AddContactActivity.class);
        if (existingContact != null) {
            intent.putExtra("EDIT_CONTACT_INDEX", index);
            intent.putExtra("EDIT_CONTACT_NAME", existingContact.name);
            intent.putExtra("EDIT_CONTACT_ROLE", existingContact.role);
            intent.putExtra("EDIT_CONTACT_PHONE", existingContact.phone);
            intent.putExtra("EDIT_CONTACT_DISTANCE", existingContact.distance);
        }
        startActivity(intent);
    }

    private void setupBottomNavigation() {
        View btnHome = findViewById(R.id.btn_home_nav);
        View btnScan = findViewById(R.id.btn_scan_nav);
        View btnHistory = findViewById(R.id.btn_history_nav);
        View btnProfile = findViewById(R.id.btn_profile_nav);

        if (btnHome != null)
            btnHome.setOnClickListener(v -> navigate(HomeActivity.class));
        if (btnScan != null)
            btnScan.setOnClickListener(v -> navigate(ScanCattleActivity.class));
        if (btnHistory != null)
            btnHistory.setOnClickListener(v -> navigate(HistoryActivity.class));
        if (btnProfile != null)
            btnProfile.setOnClickListener(v -> navigate(ProfileActivity.class));
    }

    private void navigate(Class<?> targetActivity) {
        Intent intent = new Intent(this, targetActivity);
        intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
        startActivity(intent);
        finish();
    }

    // Simple Data Model
    private static class Contact {
        String name;
        String role;
        String distance;
        String phone;

        Contact(String name, String role, String distance, String phone) {
            this.name = name;
            this.role = role;
            this.distance = distance;
            this.phone = phone;
        }
    }
}
