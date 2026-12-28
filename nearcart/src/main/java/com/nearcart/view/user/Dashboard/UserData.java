package com.nearcart.view.user.Dashboard;

import java.util.ArrayList;

public class UserData {

    // Customer profile details
    public static String customerName = "Customer";
    public static String customerEmail = "customer@nearcart.com";
    public static String customerPhone = "";
    public static String deliveryAddress = "Select Delivery Address";
    public static double customerLat = 18.4585;
    public static double customerLng = 73.8310;
    public static boolean isDarkMode = false;

    // Cart Item
    public static class CartItem {
        public String name;
        public String brand;
        public String sizeBadge;
        public int price;
        public int qty;

        public CartItem(String name, String brand, String sizeBadge, int price, int qty) {
            this.name = name;
            this.brand = brand;
            this.sizeBadge = sizeBadge;
            this.price = price;
            this.qty = qty;
        }
    }

    // Customer Order
    public static class CustomerOrder {
        public String orderId;
        public String date;
        public String itemsSummary;
        public int totalAmount;
        public String status; // "Placed", "Delivered"

        public CustomerOrder(String orderId, String date, String itemsSummary, int totalAmount, String status) {
            this.orderId = orderId;
            this.date = date;
            this.itemsSummary = itemsSummary;
            this.totalAmount = totalAmount;
            this.status = status;
        }
    }

    // Empty lists (No dummy data)
    public static ArrayList<CartItem> cartList = new ArrayList<>();
    public static ArrayList<CustomerOrder> orderList = new ArrayList<>();
    public static ArrayList<String> prescriptionList = new ArrayList<>();

    public static int getCartItemCount() {
        int count = 0;
        for (int i = 0; i < cartList.size(); i++) {
            count += cartList.get(i).qty;
        }
        return count;
    }

    public static int getCartTotal() {
        int total = 0;
        for (int i = 0; i < cartList.size(); i++) {
            total += cartList.get(i).price * cartList.get(i).qty;
        }
        return total;
    }
}
