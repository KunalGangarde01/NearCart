package com.nearcart.models.rider;

public class RiderTaskModel {
    public String taskId;
    public String orderId;
    public String shopName;
    public String shopAddress;
    public String customerName;
    public String customerAddress;
    public String customerPhone;
    public String distanceKm;
    public int payoutAmount;
    public String itemsSummary;
    public String status;
    public String timeAgo;

    public RiderTaskModel() {
    }

    public RiderTaskModel(String taskId, String orderId, String shopName, String shopAddress,
                          String customerName, String customerAddress, String customerPhone,
                          String distanceKm, int payoutAmount, String itemsSummary, String status, String timeAgo) {
        this.taskId = taskId;
        this.orderId = orderId;
        this.shopName = shopName;
        this.shopAddress = shopAddress;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.customerPhone = customerPhone;
        this.distanceKm = distanceKm;
        this.payoutAmount = payoutAmount;
        this.itemsSummary = itemsSummary;
        this.status = status;
        this.timeAgo = timeAgo;
    }
}
