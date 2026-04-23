package com.lunova.app.network;

import com.lunova.app.models.DesignGenerateRequest;
import com.lunova.app.models.DesignGenerateResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface DesignApi {
    @POST("design/generate")
    Call<DesignGenerateResponse> generateDesign(@Body DesignGenerateRequest request);
}
