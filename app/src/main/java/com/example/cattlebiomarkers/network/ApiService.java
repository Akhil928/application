package com.example.cattlebiomarkers.network;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import java.util.Map;

public interface ApiService {

    @POST("api/accounts/login/")
    Call<Map<String, Object>> loginUser(@Body Map<String, Object> credentials);

    @POST("api/accounts/register/")
    Call<Map<String, Object>> registerUser(@Body Map<String, Object> userData);

    @POST("api/herd/cattle/")
    Call<Map<String, Object>> addCattle(@Body Map<String, Object> cattleData);

}
