package com.lunova.app.network;

import com.lunova.app.models.UploadUrlResponse;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Query;
import retrofit2.http.Url;

public interface ImageUploadApi {
    // 1. Get presigned URL
    @GET("upload/presigned-url")
    Call<UploadUrlResponse> getPresignedUrl(@Query("filename") String filename);

    // 2a. Multipart upload (If using POST presigned URL or direct backend upload)
    @Multipart
    @POST
    Call<ResponseBody> uploadImageMultipart(@Url String url, @Part MultipartBody.Part file);

    // 2b. Direct S3 PUT upload (If using PUT presigned URL)
    @PUT
    Call<ResponseBody> uploadImageDirect(@Url String url, @Body RequestBody file);
}
