package com.lunova.app.repository;

import android.content.Context;

import androidx.lifecycle.MutableLiveData;

import com.lunova.app.models.AuthResponse;
import com.lunova.app.models.LoginRequest;
import com.lunova.app.models.SignupRequest;
import com.lunova.app.network.ApiClient;
import com.lunova.app.network.ApiService;
import com.lunova.app.utils.TokenManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {
    private ApiService apiService;
    private TokenManager tokenManager;

    public AuthRepository(Context context, TokenManager tokenManager) {
        this.apiService = ApiClient.getClient(context).create(ApiService.class);
        this.tokenManager = tokenManager;
    }

    public void login(String email, String password, MutableLiveData<AuthResponse> loginResult, MutableLiveData<String> errorResult) {
        apiService.login(new LoginRequest(email, password)).enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    tokenManager.saveToken(response.body().getToken());
                    loginResult.postValue(response.body());
                } else {
                    errorResult.postValue("Login failed");
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                errorResult.postValue(t.getMessage());
            }
        });
    }

    public void signup(String email, String password, MutableLiveData<AuthResponse> signupResult, MutableLiveData<String> errorResult) {
        apiService.signup(new SignupRequest(email, password)).enqueue(new Callback<AuthResponse>() {
            @Override
            public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    tokenManager.saveToken(response.body().getToken());
                    signupResult.postValue(response.body());
                } else {
                    errorResult.postValue("Signup failed");
                }
            }

            @Override
            public void onFailure(Call<AuthResponse> call, Throwable t) {
                errorResult.postValue(t.getMessage());
            }
        });
    }
}
