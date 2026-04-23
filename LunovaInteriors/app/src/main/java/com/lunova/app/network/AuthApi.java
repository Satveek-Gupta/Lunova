package com.lunova.app.network;

import com.lunova.app.models.AuthResponse;
import com.lunova.app.models.LoginRequest;
import com.lunova.app.models.SignupRequest;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthApi {
    @POST("auth/login")
    Call<AuthResponse> login(@Body LoginRequest request);

    @POST("auth/signup")
    Call<AuthResponse> signup(@Body SignupRequest request);
}
