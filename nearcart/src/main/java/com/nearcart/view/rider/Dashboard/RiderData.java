package com.nearcart.view.rider.Dashboard;

import java.util.ArrayList;

public class RiderData {

    // Rider profile & live status
    public static String riderName = "Ravi Jadhav";
    public static String riderId = "RDR-402";
    public static String riderPhone = "+91 98224 55667";
    public static String vehicleModel = "Honda Activa 6G";
    public static String vehicleNumber = "MH-12-TR-4821";
    public static String zoneName = "Baner - Balewadi Cluster";
    public static boolean isOnline = true;
    public static boolean isDarkMode = false;

    // Earnings & stats
    public static int todayEarnings = 0;
    public static int walletBalance = 0;
    public static int completedToday = 0;
    public static int dailyTarget = 12;

    // Simple DeliveryTask class
    public static class DeliveryTask {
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
        public String status; // "Available", "Picked Up", "On the Way", "Delivered"
        public String timeAgo;
        public double shopLat = 18.5590;
        public double shopLng = 73.7868;
        public double dropLat = 18.5712;
        public double dropLng = 73.7795;

        public DeliveryTask(String taskId, String orderId, String shopName, String shopAddress,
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

    // Simple Payout class
    public static class PayoutRecord {
        public String payoutId;
        public String period;
        public String trips;
        public String basePay;
        public String bonusAndTips;
        public String netAmount;
        public String status;

        public PayoutRecord(String payoutId, String period, String trips, String basePay, String bonusAndTips, String netAmount, String status) {
            this.payoutId = payoutId;
            this.period = period;
            this.trips = trips;
            this.basePay = basePay;
            this.bonusAndTips = bonusAndTips;
            this.netAmount = netAmount;
            this.status = status;
        }
    }

    public static ArrayList<DeliveryTask> taskList = new ArrayList<>();
    public static ArrayList<PayoutRecord> payoutList = new ArrayList<>();

    public static int getAvailableCount() {
        int count = 0;
        for (int i = 0; i < taskList.size(); i++) {
            if (taskList.get(i).status.equals("Available")) {
                count++;
            }
        }
        return count;
    }

    public static int getInProgressCount() {
        int count = 0;
        for (int i = 0; i < taskList.size(); i++) {
            String st = taskList.get(i).status;
            if (st.equals("Picked Up") || st.equals("On the Way")) {
                count++;
            }
        }
        return count;
    }

    public static int getDeliveredCount() {
        int count = 0;
        for (int i = 0; i < taskList.size(); i++) {
            if (taskList.get(i).status.equals("Delivered")) {
                count++;
            }
        }
        return count;
    }

    public static DeliveryTask getFirstActiveTask() {
        for (int i = 0; i < taskList.size(); i++) {
            String st = taskList.get(i).status;
            if (st.equals("Picked Up") || st.equals("On the Way")) {
                return taskList.get(i);
            }
        }
        return null;
    }
}
