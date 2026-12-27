package com.nearcart.models.admin;

public class MasterItemModel {
    public String id;
    public String name;
    public String brand;
    public String category;
    public String sizeBadge;
    public String variant;
    public int price;
    public int mrp;
    public String imageUrl;

    public MasterItemModel() {
    }

    public MasterItemModel(String id, String name, String brand, String category, String sizeBadge, String variant, int price, int mrp) {
        this(id, name, brand, category, sizeBadge, variant, price, mrp, "");
    }

    public MasterItemModel(String id, String name, String brand, String category, String sizeBadge, String variant, int price, int mrp, String imageUrl) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.sizeBadge = sizeBadge;
        this.variant = variant;
        this.price = price;
        this.mrp = mrp;
        this.imageUrl = imageUrl;
    }
}
