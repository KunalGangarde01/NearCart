package com.nearcart.view.admin.Dashboard;

import java.util.ArrayList;

public class AdminData {

    // Platform Settings
    public static String platformName = "NearCart";
    public static String cityHub = "India Operations";
    public static String adminName = "Admin User";
    public static String commissionRate = "5.0";
    public static String deliveryFee = "20";
    public static String supportPhone = "1800-NEAR-CART";
    public static boolean maintenanceMode = false;
    public static boolean isDarkMode = false;

    // Master Catalog Item (Admin adds these so Shop Owners can select quickly)
    public static class MasterItem {
        public String name;
        public String brand;
        public String category;
        public String sizeBadge;
        public String variant;
        public int price;
        public int mrp;
        public String imageUrl = "";

        public MasterItem(String name, String brand, String category, String sizeBadge, String variant, int price, int mrp) {
            this.name = name;
            this.brand = brand;
            this.category = category;
            this.sizeBadge = sizeBadge;
            this.variant = variant;
            this.price = price;
            this.mrp = mrp;
        }

        public MasterItem(String name, String brand, String category, String sizeBadge, String variant, int price, int mrp, String imageUrl) {
            this(name, brand, category, sizeBadge, variant, price, mrp);
            this.imageUrl = imageUrl != null ? imageUrl : "";
        }
    }

    // Approval Request
    public static class ApprovalItem {
        public String name;
        public String type; // "Shop" or "Rider"
        public String ownerOrVehicle;
        public String area;
        public String status; // "Pending", "Approved", "Rejected"

        public ApprovalItem(String name, String type, String ownerOrVehicle, String area, String status) {
            this.name = name;
            this.type = type;
            this.ownerOrVehicle = ownerOrVehicle;
            this.area = area;
            this.status = status;
        }
    }

    // User Account
    public static class UserItem {
        public String name;
        public String role; // "Customer", "Shop Owner", "Delivery Rider"
        public String email;
        public String phone;
        public String status; // "Active", "Blocked"

        public UserItem(String name, String role, String email, String phone, String status) {
            this.name = name;
            this.role = role;
            this.email = email;
            this.phone = phone;
            this.status = status;
        }
    }

    // Platform Order
    public static class AdminOrderItem {
        public String orderId;
        public String storeName;
        public String customerName;
        public String amount;
        public String status;

        public AdminOrderItem(String orderId, String storeName, String customerName, String amount, String status) {
            this.orderId = orderId;
            this.storeName = storeName;
            this.customerName = customerName;
            this.amount = amount;
            this.status = status;
        }
    }

    // Dispute / Support Ticket
    public static class DisputeItem {
        public String ticketId;
        public String orderId;
        public String raisedBy;
        public String issue;
        public String status; // "Open", "Resolved"

        public DisputeItem(String ticketId, String orderId, String raisedBy, String issue, String status) {
            this.ticketId = ticketId;
            this.orderId = orderId;
            this.raisedBy = raisedBy;
            this.issue = issue;
            this.status = status;
        }
    }

    // Empty lists (No dummy data)
    public static ArrayList<MasterItem> masterCatalogList = new ArrayList<>();
    public static ArrayList<ApprovalItem> approvalList = new ArrayList<>();
    public static ArrayList<UserItem> userList = new ArrayList<>();
    public static ArrayList<AdminOrderItem> orderList = new ArrayList<>();
    public static ArrayList<DisputeItem> disputeList = new ArrayList<>();

    public static int getPendingApprovalsCount() {
        int count = 0;
        for (int i = 0; i < approvalList.size(); i++) {
            if (approvalList.get(i).status.equals("Pending")) {
                count++;
            }
        }
        return count;
    }

    public static int getOpenDisputesCount() {
        int count = 0;
        for (int i = 0; i < disputeList.size(); i++) {
            if (disputeList.get(i).status.equals("Open")) {
                count++;
            }
        }
        return count;
    }
}
