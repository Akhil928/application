package com.example.cattlebiomarkers;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VaccinationScheduleActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vaccination_schedule);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());



        // Counters and Views
        android.widget.TextView tvUpcomingCount = findViewById(R.id.tv_upcoming_count);
        android.widget.TextView tvCompletedCount = findViewById(R.id.tv_completed_count);
        android.view.View cardFmd = findViewById(R.id.card_fmd);
        android.view.View cardBru = findViewById(R.id.card_brucellosis);
        android.view.View cardAn = findViewById(R.id.card_anthrax);
        android.view.View cardBq = findViewById(R.id.card_black_quarter);

        final int[] upcomingCount = { 1 };
        final int[] completedCount = { 3 };

        Runnable updateCounts = () -> {
            if (tvUpcomingCount != null)
                tvUpcomingCount.setText(String.valueOf(upcomingCount[0]));
            if (tvCompletedCount != null)
                tvCompletedCount.setText(String.valueOf(completedCount[0]));
        };

        // Initialize counts
        updateCounts.run();

        // Check static FMD card for past-due status
        android.widget.TextView tvFmdInfo1 = findViewById(R.id.tv_fmd_info1);
        if (tvFmdInfo1 != null) {
            String fmdText = tvFmdInfo1.getText().toString();
            String fmdDateStr = fmdText.split("•")[0].trim();
            checkAndCompletePastDue(cardFmd, fmdDateStr, upcomingCount, completedCount, updateCounts);
        }

        // Add Vaccination Logic
        findViewById(R.id.btn_add_vaccination).setOnClickListener(v -> navigateToAddVaccination());

        // FMD Reminder & Complete logic
        findViewById(R.id.btn_set_reminder_fmd).setOnClickListener(v -> {
            androidx.appcompat.widget.AppCompatButton btn = (androidx.appcompat.widget.AppCompatButton) v;
            btn.setText("Reminder Set ✓");
            btn.setBackgroundResource(R.drawable.bg_btn_gray); // Change to a generic disabled look
            Toast.makeText(this, "Reminder set for FMD Booster", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_complete_fmd).setOnClickListener(v -> {
            // Update Card Appearance
            cardFmd.setBackgroundResource(R.drawable.bg_btn_green_light);
            findViewById(R.id.tv_fmd_badge).setVisibility(android.view.View.GONE);
            findViewById(R.id.ll_fmd_buttons).setVisibility(android.view.View.GONE);
            findViewById(R.id.iv_fmd_check).setVisibility(android.view.View.VISIBLE);
            
            findViewById(R.id.btn_delete_fmd).setVisibility(android.view.View.VISIBLE);

            // Move Card to bottom (Completed section)
            android.view.ViewGroup parent = (android.view.ViewGroup) cardFmd.getParent();
            if (parent != null) {
                parent.removeView(cardFmd);
                parent.addView(cardFmd);
            }

            if (upcomingCount[0] > 0)
                upcomingCount[0]--;
            completedCount[0]++;
            updateCounts.run();
            Toast.makeText(this, "FMD Booster Complete", Toast.LENGTH_SHORT).show();
        });

        // Delete Icons Logic
        findViewById(R.id.btn_delete_fmd).setOnClickListener(v -> {
            cardFmd.setVisibility(android.view.View.GONE);
            if (upcomingCount[0] > 0)
                upcomingCount[0]--;
            updateCounts.run();
            Toast.makeText(this, "FMD Booster Deleted", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_delete_bru).setOnClickListener(v -> {
            cardBru.setVisibility(android.view.View.GONE);
            if (completedCount[0] > 0)
                completedCount[0]--;
            updateCounts.run();
            Toast.makeText(this, "Brucellosis Deleted", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_delete_an).setOnClickListener(v -> {
            cardAn.setVisibility(android.view.View.GONE);
            if (completedCount[0] > 0)
                completedCount[0]--;
            updateCounts.run();
            Toast.makeText(this, "Anthrax Deleted", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_delete_bq).setOnClickListener(v -> {
            cardBq.setVisibility(android.view.View.GONE);
            if (completedCount[0] > 0)
                completedCount[0]--;
            updateCounts.run();
            Toast.makeText(this, "Black Quarter Deleted", Toast.LENGTH_SHORT).show();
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

    @Override
    protected void onResume() {
        super.onResume();
        android.content.SharedPreferences prefs = getSharedPreferences("UserPrefs", android.content.Context.MODE_PRIVATE);
        if (prefs.getBoolean("new_vaccine_added", false)) {
            String name = prefs.getString("latest_vaccine_name", "");
            String date = prefs.getString("latest_vaccine_date", "");
            String cattleCount = prefs.getString("latest_vaccine_cattle_count", "");
            String vet = prefs.getString("latest_vaccine_vet", "");

            // Fetch counts
            android.widget.TextView tvUpcomingCount = findViewById(R.id.tv_upcoming_count);
            android.widget.TextView tvCompletedCount = findViewById(R.id.tv_completed_count);
            int[] upcomingCount = {0};
            int[] completedCount = {0};
            
            try {
               if(tvUpcomingCount != null) upcomingCount[0] = Integer.parseInt(tvUpcomingCount.getText().toString());
               if(tvCompletedCount != null) completedCount[0] = Integer.parseInt(tvCompletedCount.getText().toString());
            } catch(Exception e) {}

            Runnable updateCounts = () -> {
                if (tvUpcomingCount != null)
                    tvUpcomingCount.setText(String.valueOf(upcomingCount[0]));
                if (tvCompletedCount != null)
                    tvCompletedCount.setText(String.valueOf(completedCount[0]));
            };

            // Create new layout programmatically
            android.view.View newCard = getLayoutInflater().inflate(R.layout.item_upcoming_vaccination, null);
            android.widget.TextView tvTitle = newCard.findViewById(R.id.tv_vaccination_title);
            android.widget.TextView tvDateCattle = newCard.findViewById(R.id.tv_date_cattle);
            
            tvTitle.setText(name);
            tvDateCattle.setText(date + "   \uD83D\uDC04 " + cattleCount + " cattle"); // Escaped emoji

            if (!vet.isEmpty()) {
                android.widget.TextView tvVet = newCard.findViewById(R.id.tv_vet_name);
                android.view.View llInfo2 = newCard.findViewById(R.id.ll_info2);
                if (tvVet != null && llInfo2 != null) {
                    tvVet.setText(vet);
                    llInfo2.setVisibility(android.view.View.VISIBLE);
                }
            }

            try {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.US);
                java.util.Date targetDate = sdf.parse(date);
                if (targetDate != null) {
                    java.util.Calendar todayCal = java.util.Calendar.getInstance();
                    todayCal.set(java.util.Calendar.HOUR_OF_DAY, 0);
                    todayCal.set(java.util.Calendar.MINUTE, 0);
                    todayCal.set(java.util.Calendar.SECOND, 0);
                    todayCal.set(java.util.Calendar.MILLISECOND, 0);
                    
                    long diff = targetDate.getTime() - todayCal.getTimeInMillis();
                    long daysObj = diff / (1000 * 60 * 60 * 24);
                    
                    android.widget.TextView tvBadge = newCard.findViewById(R.id.tv_badge);
                    if (daysObj <= 3) {
                        newCard.setBackgroundResource(R.drawable.bg_card_red_outline);
                        if (tvBadge != null) {
                            tvBadge.setBackgroundResource(R.drawable.bg_badge_red);
                            tvBadge.setText("Urgent");
                        }
                    } else {
                        newCard.setBackgroundResource(R.drawable.bg_card_orange_outline);
                        if (tvBadge != null) {
                            tvBadge.setBackgroundResource(R.drawable.bg_badge_orange);
                            tvBadge.setText("Upcoming");
                        }
                    }
                }
            } catch (Exception e) {}

            android.widget.LinearLayout list = findViewById(R.id.ll_vaccination_list);
            android.view.View completedHeader = findViewById(R.id.ll_completed_header);
            if (list != null) {
                int index = list.indexOfChild(completedHeader);
                
                android.widget.LinearLayout.LayoutParams params = new android.widget.LinearLayout.LayoutParams(
                        android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 
                        android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
                params.setMargins(0, 0, 0, (int)(24 * getResources().getDisplayMetrics().density));
                newCard.setLayoutParams(params);

                if (index != -1) {
                    list.addView(newCard, index);
                } else {
                    list.addView(newCard); // Fallback
                }
            }

            upcomingCount[0]++;
            updateCounts.run();

            // Reminder button logic
            newCard.findViewById(R.id.btn_set_reminder).setOnClickListener(vRemind -> {
                androidx.appcompat.widget.AppCompatButton btn = (androidx.appcompat.widget.AppCompatButton) vRemind;
                btn.setText("Reminder Set ✓");
                btn.setBackgroundResource(R.drawable.bg_btn_gray);
                android.widget.Toast.makeText(this, "Reminder set for " + name, android.widget.Toast.LENGTH_SHORT).show();
            });

            // Handle complete button of dynamic card exactly like FMD card
            newCard.findViewById(R.id.btn_complete).setOnClickListener(v2 -> {
                newCard.setBackgroundResource(R.drawable.bg_btn_green_light);
                newCard.findViewById(R.id.tv_badge).setVisibility(android.view.View.GONE);
                newCard.findViewById(R.id.ll_buttons).setVisibility(android.view.View.GONE);
                newCard.findViewById(R.id.iv_check).setVisibility(android.view.View.VISIBLE);
                
                android.view.View btnDelete = newCard.findViewById(R.id.btn_delete);
                if(btnDelete != null) btnDelete.setVisibility(android.view.View.VISIBLE);

                // Move to bottom
                if (list != null) {
                    list.removeView(newCard);
                    list.addView(newCard);
                }

                if (upcomingCount[0] > 0) upcomingCount[0]--;
                completedCount[0]++;
                updateCounts.run();
                android.widget.Toast.makeText(this, name + " Complete", android.widget.Toast.LENGTH_SHORT).show();
            });
            
            // Add Delete Logic
            android.view.View btnDeleteObj = newCard.findViewById(R.id.btn_delete);
            if(btnDeleteObj != null) {
                btnDeleteObj.setOnClickListener(vDel -> {
                    newCard.setVisibility(android.view.View.GONE);
                    if (completedCount[0] > 0)
                        completedCount[0]--;
                    updateCounts.run();
                    android.widget.Toast.makeText(this, name + " Deleted", android.widget.Toast.LENGTH_SHORT).show();
                });
            }
            
            // Auto-complete if dynamically added date is already past due
            checkAndCompletePastDue(newCard, date, upcomingCount, completedCount, updateCounts);
            
            prefs.edit().putBoolean("new_vaccine_added", false).apply();
        }
    }

    private void navigateToAddVaccination() {
        startActivity(new Intent(this, AddVaccinationActivity.class));
    }

    private void checkAndCompletePastDue(android.view.View cardView, String dateStr, int[] upcomingCount, int[] completedCount, Runnable updateCounts) {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.US);
            java.util.Date targetDate = sdf.parse(dateStr);
            java.util.Date currentDate = new java.util.Date();
            
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.setTime(currentDate);
            cal.set(java.util.Calendar.HOUR_OF_DAY, 0);
            cal.set(java.util.Calendar.MINUTE, 0);
            cal.set(java.util.Calendar.SECOND, 0);
            cal.set(java.util.Calendar.MILLISECOND, 0);
            java.util.Date today = cal.getTime();

            if (targetDate != null && targetDate.before(today)) {
                // Past due! Move to completed automatically.
                cardView.setBackgroundResource(R.drawable.bg_btn_green_light);
                
                android.view.View badge = cardView.findViewById(R.id.tv_fmd_badge);
                if (badge == null) badge = cardView.findViewById(R.id.tv_badge);
                if (badge != null) badge.setVisibility(android.view.View.GONE);
                
                android.view.View buttons = cardView.findViewById(R.id.ll_fmd_buttons);
                if (buttons == null) buttons = cardView.findViewById(R.id.ll_buttons);
                if (buttons != null) buttons.setVisibility(android.view.View.GONE);
                
                android.view.View check = cardView.findViewById(R.id.iv_fmd_check);
                if (check == null) check = cardView.findViewById(R.id.iv_check);
                if (check != null) check.setVisibility(android.view.View.VISIBLE);
                
                // Force reveal Delete controls
                android.view.View delCmd = cardView.findViewById(R.id.btn_delete_fmd);
                if (delCmd == null) delCmd = cardView.findViewById(R.id.btn_delete);
                if (delCmd != null) delCmd.setVisibility(android.view.View.VISIBLE);

                android.widget.LinearLayout list = findViewById(R.id.ll_vaccination_list);
                if (list != null) {
                    list.removeView(cardView);
                    list.addView(cardView);
                }

                if (upcomingCount[0] > 0) upcomingCount[0]--;
                completedCount[0]++;
                updateCounts.run();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
