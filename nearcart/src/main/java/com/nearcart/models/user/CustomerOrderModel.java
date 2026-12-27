package com.nearcart.models.user;

public class CustomerOrderModel {
    public String orderId;
    public String customerEmail;
    public String date;
    public String itemsSummary;
    public int totalAmount;
    public String status;

    public CustomerOrderModel() {
    }

    public CustomerOrderModel(String orderId, String customerEmail, String date, String itemsSummary, int totalAmount, String status) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.date = date;
        this.itemsSummary = itemsSummary;
        this.totalAmount = totalAmount;
        this.status = status;
    }
}
