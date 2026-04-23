package com.lunova.app.network;

import com.lunova.app.models.AuthResponse;
import com.lunova.app.models.DesignGenerateRequest;
import com.lunova.app.models.DesignGenerateResponse;
import com.lunova.app.models.LoginRequest;
import com.lunova.app.models.SignupRequest;

import com.lunova.app.models.UploadUrlResponse;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.PUT;
import retrofit2.http.Url;

public interface ApiService {

    // Auth
    @POST("auth/login")
    Call<AuthResponse> login(@Body LoginRequest request);

    @POST("auth/signup")
    Call<AuthResponse> signup(@Body SignupRequest request);

    // Design
    @POST("design/generate")
    Call<DesignGenerateResponse> generateDesign(@Body DesignGenerateRequest request);

    // Image Upload
    @Multipart
    @POST("upload")
    Call<UploadUrlResponse> uploadImage(@Part MultipartBody.Part image);

    @GET("upload/presigned-url?file_type=image/jpeg")
    Call<UploadUrlResponse> getPresignedUrl();

    @PUT
    Call<ResponseBody> uploadImageToS3(@Url String url, @Body RequestBody image);
}
