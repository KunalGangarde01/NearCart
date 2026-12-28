package com.nearcart.view.shopOwner.Dashboard;

import java.util.ArrayList;

public class ShopData {

    // Store profile details
    public static String storeName = "Fresh Local Mart";
    public static String branchName = "Narhe Branch, Pune";
    public static String ownerName = "Vikram Patil";
    public static String storeAddress = "Shop 14, Narhe Road, Narhe, Pune, Maharashtra 411041";
    public static String storePhone = "+91 98765 01234";
    public static String storeTimings = "08:00 AM - 10:00 PM";
    public static String deliveryRadius = "5";
    public static String minOrderAmount = "150";
    public static String storeLat = "18.4481° N";
    public static String storeLng = "73.8226° E";
    public static double storeLatNum = 18.4481;
    public static double storeLngNum = 73.8226;
    public static boolean isStoreLive = true;

    // Simple theme flag for dark mode toggle
    public static boolean isDarkMode = false;

    // Simple Order class
    public static class OrderItem {
        public String orderId;
        public String date;
        public String customerName;
        public String customerPhone;
        public String address;
        public String itemsText;
        public int totalAmount;
        public String courierName;
        public String status; // "New", "Accepted", "Preparing", "Out for Delivery", "Completed"

        public OrderItem(String orderId, String date, String customerName, String customerPhone, String address, String itemsText, int totalAmount, String courierName, String status) {
            this.orderId = orderId;
            this.date = date;
            this.customerName = customerName;
            this.customerPhone = customerPhone;
            this.address = address;
            this.itemsText = itemsText;
            this.totalAmount = totalAmount;
            this.courierName = courierName;
            this.status = status;
        }
    }

    // Simple Product class
    public static class ProductItem {
        public String name;
        public String brand;
        public String category;
        public String sizeBadge;
        public String variant;
        public int price;
        public int mrp;
        public int stock;
        public String status; // "Active", "Out of Stock", "Paused"
        public String imageUrl = "";
        public String storeName = "Fresh Local Mart";

        public ProductItem(String name, String brand, String category, String sizeBadge, String variant, int price, int mrp, int stock, String status) {
            this.name = name;
            this.brand = brand;
            this.category = category;
            this.sizeBadge = sizeBadge;
            this.variant = variant;
            this.price = price;
            this.mrp = mrp;
            this.stock = stock;
            this.status = status;
        }

        public ProductItem(String name, String brand, String category, String sizeBadge, String variant, int price, int mrp, int stock, String status, String imageUrl) {
            this(name, brand, category, sizeBadge, variant, price, mrp, stock, status);
            this.imageUrl = imageUrl != null ? imageUrl : "";
        }

        public ProductItem(String name, String brand, String category, String sizeBadge, String variant, int price, int mrp, int stock, String status, String imageUrl, String storeName) {
            this(name, brand, category, sizeBadge, variant, price, mrp, stock, status, imageUrl);
            this.storeName = storeName != null && !storeName.isEmpty() ? storeName : "Fresh Local Mart";
        }
    }

    // Simple Offer class
    public static class OfferItem {
        public String code;
        public String title;
        public String discountText;
        public String minOrderText;
        public String validTill;
        public int usedCount;
        public boolean isActive;

        public OfferItem(String code, String title, String discountText, String minOrderText, String validTill, int usedCount, boolean isActive) {
            this.code = code;
            this.title = title;
            this.discountText = discountText;
            this.minOrderText = minOrderText;
            this.validTill = validTill;
            this.usedCount = usedCount;
            this.isActive = isActive;
        }
    }

    // Simple Review class
    public static class ReviewItem {
        public String customerName;
        public String avatarLetter;
        public String avatarColor;
        public int rating;
        public String date;
        public String comment;
        public String orderTag;
        public String ownerReply;

        public ReviewItem(String customerName, String avatarLetter, String avatarColor, int rating, String date, String comment, String orderTag, String ownerReply) {
            this.customerName = customerName;
            this.avatarLetter = avatarLetter;
            this.avatarColor = avatarColor;
            this.rating = rating;
            this.date = date;
            this.comment = comment;
            this.orderTag = orderTag;
            this.ownerReply = ownerReply;
        }
    }

    public static ArrayList<OrderItem> orderList = new ArrayList<>();
    public static ArrayList<ProductItem> productList = new ArrayList<>();
    public static ArrayList<OfferItem> offerList = new ArrayList<>();
    public static ArrayList<ReviewItem> reviewList = new ArrayList<>();

    public static int getOrderCountByStatus(String status) {
        int count = 0;
        for (int i = 0; i < orderList.size(); i++) {
            if (orderList.get(i).status.equals(status)) {
                count++;
            }
        }
        return count;
    }

    public static int getLowStockCount() {
        int count = 0;
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).stock <= 5) {
                count++;
            }
        }
        return count;
    }

    public static int getActiveOfferCount() {
        int count = 0;
        for (int i = 0; i < offerList.size(); i++) {
            if (offerList.get(i).isActive) {
                count++;
            }
        }
        return count;
    }

    public static int getExpiredOfferCount() {
        int count = 0;
        for (int i = 0; i < offerList.size(); i++) {
            if (!offerList.get(i).isActive) {
                count++;
            }
        }
        return count;
    }
}
