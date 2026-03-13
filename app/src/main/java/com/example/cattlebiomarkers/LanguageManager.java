package com.example.cattlebiomarkers;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import java.util.Locale;

public class LanguageManager {

    public static Context setLocale(Context context) {
        return updateResources(context, getLanguage(context));
    }

    public static Context setNewLocale(Context context, String language) {
        persistLanguage(context, language);
        return updateResources(context, language);
    }

    private static String getLanguage(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("SettingsPrefs", Context.MODE_PRIVATE);
        // By default returning "en" if "english" is saved, handling old global string formats vs Locale codes
        String lang = prefs.getString("selected_language", "english");
        
        if ("telugu".equals(lang) || "te".equals(lang)) return "te";
        if ("hindi".equals(lang) || "hi".equals(lang)) return "hi";
        return "en";
    }

    private static void persistLanguage(Context context, String language) {
        SharedPreferences prefs = context.getSharedPreferences("SettingsPrefs", Context.MODE_PRIVATE);
        // Save using the existing string convention expected by the Settings activity
        String stringLang = "english";
        if ("te".equals(language)) stringLang = "telugu";
        else if ("hi".equals(language)) stringLang = "hindi";
        
        prefs.edit().putString("selected_language", stringLang).apply();
    }

    private static Context updateResources(Context context, String language) {
        Locale locale = new Locale(language);
        Locale.setDefault(locale);
        
        Resources res = context.getResources();
        Configuration config = new Configuration(res.getConfiguration());
        
        config.setLocale(locale);
        context = context.createConfigurationContext(config);
        
        return context;
    }
}
