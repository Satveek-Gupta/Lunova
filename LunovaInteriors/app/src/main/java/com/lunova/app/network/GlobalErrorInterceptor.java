package com.lunova.app.network;

import android.util.Log;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Response;

public class GlobalErrorInterceptor implements Interceptor {
    @Override
    public Response intercept(Chain chain) throws IOException {
        Response response = chain.proceed(chain.request());

        if (!response.isSuccessful()) {
            Log.e("API_ERROR", "Global Error Handling -> HTTP " + response.code() + ": " + response.message());
            // Global error logic checking specific status codes
            if (response.code() == 401) {
                // E.g. token expired, broadcast token expiration to trigger logout flow natively
                Log.e("API_ERROR", "Unauthorized Action Detected");
            }
        }

        return response;
    }
}
