package com.example.cattlebiomarkers.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    // Note: If using a physical device, replace 10.0.2.2 with your computer's local IP address (e.g., 192.168.1.X)
    private static final String BASE_URL = "http://10.0.2.2:8000/";
    private static Retrofit retrofit;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
