package com.nearcart.models.shopOwner;

public class ShopProductModel {
    public String id;
    public String name;
    public String brand;
    public String category;
    public String sizeBadge;
    public String variant;
    public int price;
    public int mrp;
    public int stock;
    public String status;
    public String imageUrl;
    public String storeName = "Fresh Local Mart";

    public ShopProductModel() {
    }

    public ShopProductModel(String id, String name, String brand, String category, String sizeBadge, String variant, int price, int mrp, int stock, String status) {
        this(id, name, brand, category, sizeBadge, variant, price, mrp, stock, status, "", "Fresh Local Mart");
    }

    public ShopProductModel(String id, String name, String brand, String category, String sizeBadge, String variant, int price, int mrp, int stock, String status, String imageUrl) {
        this(id, name, brand, category, sizeBadge, variant, price, mrp, stock, status, imageUrl, "Fresh Local Mart");
    }

    public ShopProductModel(String id, String name, String brand, String category, String sizeBadge, String variant, int price, int mrp, int stock, String status, String imageUrl, String storeName) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.sizeBadge = sizeBadge;
        this.variant = variant;
        this.price = price;
        this.mrp = mrp;
        this.stock = stock;
        this.status = status;
        this.imageUrl = imageUrl;
        this.storeName = storeName != null && !storeName.isEmpty() ? storeName : "Fresh Local Mart";
    }
}
