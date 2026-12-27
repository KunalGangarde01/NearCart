package com.nearcart.models.shopOwner;

public class ShopOrderModel {
    public String orderId;
    public String date;
    public String customerName;
    public String customerPhone;
    public String address;
    public String itemsText;
    public int totalAmount;
    public String courierName;
    public String status;

    public ShopOrderModel() {
    }

    public ShopOrderModel(String orderId, String date, String customerName, String customerPhone, String address, String itemsText, int totalAmount, String courierName, String status) {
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
