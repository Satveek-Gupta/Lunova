package com.lunova.app.models;

import java.io.Serializable;

public class FurnitureItem implements Serializable {
    private String name;
    private double price;
    private String affiliate_link;
    private String image_url;

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getAffiliateLink() { return affiliate_link; }
    public String getImageUrl() { return image_url; }
}
