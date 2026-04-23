package com.lunova.app.network;

import android.content.Context;
import com.lunova.app.utils.TokenManager;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {
    private TokenManager tokenManager;

    public AuthInterceptor(Context context) {
        this.tokenManager = new TokenManager(context);
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builder = request.newBuilder();

        // Bypass AWS S3 URLs to prevent SignatureDoesNotMatch errors caused by JWT headers
        if (request.url().host().contains("amazonaws.com")) {
            return chain.proceed(builder.build());
        }

        String token = tokenManager.getToken();
        if (token != null && !token.isEmpty()) {
            builder.addHeader("Authorization", "Bearer " + token);
        }

        return chain.proceed(builder.build());
    }
}
