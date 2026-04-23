package com.lunova.app.utils;

import android.content.Context;
import android.net.Uri;

import com.lunova.app.models.UploadUrlResponse;
import com.lunova.app.network.ApiClient;
import com.lunova.app.network.ApiService;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ImageUploadHelper {

    public interface UploadCallback {
        void onSuccess(String finalUrl);
        void onError(String error);
    }

    public static void uploadImage(Context context, Uri imageUri, UploadCallback callback) {
        ApiService api = ApiClient.getClient(context).create(ApiService.class);
        
        // 1. Compress
        byte[] compressedData = ImageCompressor.compressImage(context, imageUri, 80);
        if (compressedData == null) {
            callback.onError("Failed to compress image");
            return;
        }

        // 2. Direct Multipart Upload
        RequestBody requestFile = RequestBody.create(MediaType.parse("image/jpeg"), compressedData);
        MultipartBody.Part body = MultipartBody.Part.createFormData("image", "room.jpg", requestFile);

        api.uploadImage(body).enqueue(new Callback<UploadUrlResponse>() {
            @Override
            public void onResponse(Call<UploadUrlResponse> call, Response<UploadUrlResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body().getFinalUrl());
                } else {
                    callback.onError("Upload failed: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<UploadUrlResponse> call, Throwable t) {
                callback.onError("Network error: " + t.getMessage());
            }
        });
    }
}
