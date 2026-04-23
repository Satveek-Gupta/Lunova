package com.lunova.app.models;

public class UploadUrlResponse {
    private String status;
    private String upload_url;
    private String file_url;

    public String getPresignedUrl() { return upload_url; }
    public String getFinalUrl() { return file_url; }
}
