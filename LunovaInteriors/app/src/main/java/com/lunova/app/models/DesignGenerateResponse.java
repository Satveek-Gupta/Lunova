package com.lunova.app.models;

import java.io.Serializable;
import java.util.List;

public class DesignGenerateResponse implements Serializable {
    private String generated_image_url;
    private String concept;

    public String getGeneratedImageUrl() { return generated_image_url; }
    public String getConcept() { return concept; }
}
