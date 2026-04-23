package com.lunova.app.viewmodel;

import android.app.Application;
import android.util.Patterns;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.lunova.app.models.AuthResponse;
import com.lunova.app.repository.AuthRepository;
import com.lunova.app.utils.TokenManager;

public class AuthViewModel extends AndroidViewModel {
    private AuthRepository repository;
    private MutableLiveData<AuthResponse> authResult = new MutableLiveData<>();
    private MutableLiveData<String> errorResult = new MutableLiveData<>();

    public AuthViewModel(@NonNull Application application) {
        super(application);
        TokenManager tokenManager = new TokenManager(application);
        repository = new AuthRepository(application, tokenManager);
    }

    public LiveData<AuthResponse> getAuthResult() { return authResult; }
    public LiveData<String> getErrorResult() { return errorResult; }

    public void login(String email, String password) {
        if (validateInput(email, password)) {
            // Restore live backend Retrofit Execution
            repository.login(email, password, authResult, errorResult); 
        }
    }

    public void signup(String email, String password) {
        if (validateInput(email, password)) {
            // Restore live backend Retrofit Execution
            repository.signup(email, password, authResult, errorResult);
        }
    }

    private boolean validateInput(String email, String password) {
        if (email == null || email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            errorResult.postValue("Invalid email address");
            return false;
        }
        if (password == null || password.length() < 8) {
            errorResult.postValue("Password must be at least 8 characters");
            return false;
        }
        return true;
    }
}
