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
    public static int todayEarnings = 840;
    public static int walletBalance = 2450;
    public static int completedToday = 9;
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

    static {
        taskList.add(new DeliveryTask(
                "TSK-101", "#ORD-2406-008",
                "Pune Daily Mart", "Shop 14, Baner Road, Pune",
                "Sneha Kulkarni", "Flat 402, Balewadi High St", "+91 98230 11223",
                "2.4 km", 65, "2x Amul Taaza Milk, 1x Brown Bread", "Available", "2 mins ago"
        ));
        taskList.add(new DeliveryTask(
                "TSK-102", "#ORD-2406-009",
                "Fresh Basket Supermart", "Near Jupiter Hospital, Baner",
                "Amit Deshmukh", "B-12, Sus Road, Pashan", "+91 97654 22110",
                "3.1 km", 80, "1x Aashirvaad Atta 5kg, 2x Tata Salt", "Available", "5 mins ago"
        ));
        taskList.add(new DeliveryTask(
                "TSK-103", "#ORD-2406-005",
                "Pune Daily Mart", "Shop 14, Baner Road, Pune",
                "Rohan Joshi", "Baner Pashan Link Rd, Flat 105", "+91 97654 88990",
                "1.8 km", 55, "3x Maggi Noodles, 1x Tata Tea Gold", "On the Way", "11 mins ago"
        ));
        taskList.add(new DeliveryTask(
                "TSK-104", "#ORD-2406-001",
                "Aundh Dairy Hub", "DP Road, Aundh, Pune",
                "Rahul Sharma", "Lane 3, Baner Road", "+91 98112 77889",
                "2.0 km", 60, "2x Amul Paneer, 1x Butter 500g", "Delivered", "1 hr ago"
        ));
        taskList.add(new DeliveryTask(
                "TSK-105", "#ORD-2405-998",
                "Wellness Pharmacy", "Main Chowk, Balewadi",
                "Priya K.", "Park Grandeur, Balewadi", "+91 98901 33445",
                "1.5 km", 50, "2x First Aid & Essentials", "Delivered", "2 hrs ago"
        ));

        payoutList.add(new PayoutRecord("#RPY-4410", "08 Dec - 14 Dec 2026", "58 trips", "₹3,480", "+₹620", "₹4,100", "PAID"));
        payoutList.add(new PayoutRecord("#RPY-4302", "01 Dec - 07 Dec 2026", "52 trips", "₹3,120", "+₹480", "₹3,600", "PAID"));
        payoutList.add(new PayoutRecord("#RPY-4195", "24 Nov - 30 Nov 2026", "64 trips", "₹3,840", "+₹750", "₹4,590", "PAID"));
    }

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
