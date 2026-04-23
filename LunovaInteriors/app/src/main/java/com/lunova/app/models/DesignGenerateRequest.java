package com.lunova.app.models;

public class DesignGenerateRequest {
    private String image_url;
    private String room_type;
    private String style;
    private String color_palette;
    private double budget;
    private String description;

    public DesignGenerateRequest(String image_url, String room_type, String style, String color_palette, double budget, String description) {
        this.image_url = image_url;
        this.room_type = room_type;
        this.style = style;
        this.color_palette = color_palette;
        this.budget = budget;
        this.description = description;
    }

    public String getImageUrl() { return image_url; }
    public String getRoomType() { return room_type; }
    public String getStyle() { return style; }
    public String getColorPalette() { return color_palette; }
    public double getBudget() { return budget; }
    public String getDescription() { return description; }
}
