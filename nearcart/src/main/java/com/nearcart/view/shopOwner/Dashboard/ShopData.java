package com.nearcart.view.shopOwner.Dashboard;

import java.util.ArrayList;

public class ShopData {

    // Store profile details
    public static String storeName = "Pune Daily Mart";
    public static String branchName = "Baner Road Branch";
    public static String ownerName = "Vikram Patil";
    public static String storeAddress = "Shop 14, Commercial Complex, Baner Road, Pune 411045";
    public static String storePhone = "+91 98765 01234";
    public static String storeTimings = "08:00 AM - 10:00 PM";
    public static String deliveryRadius = "5";
    public static String minOrderAmount = "150";
    public static String storeLat = "18.5590° N";
    public static String storeLng = "73.7868° E";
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

    static {
        // Default Orders
        orderList.add(new OrderItem("#ORD-2406-008", "15 Dec 2026", "Sneha Kulkarni", "+91 98230 11223", "Balewadi High St, Flat 402", "• 2x Amul Taaza Milk 500ml\n• 1x Brown Bread", 118, "Pending assignment", "New"));
        orderList.add(new OrderItem("#ORD-2406-005", "15 Dec 2026", "Rohan Joshi", "+91 97654 88990", "Baner Pashan Link Rd", "• 3x Maggi Noodles\n• 1x Tata Tea Gold 250g", 279, "Pending assignment", "Accepted"));
        orderList.add(new OrderItem("#ORD-2406-004", "15 Dec 2026", "Meera Nair", "+91 98901 44556", "Aundh DP Road, Plot 12", "• 1x Aashirvaad Atta 5kg\n• 1x Amul Paneer 200g", 323, "Courier: Amit Pawar", "Preparing"));
        orderList.add(new OrderItem("#ORD-2406-003", "15 Dec 2026", "Karan Verma", "+91 99220 33445", "Sus Road, Green Park", "• 2x Haldirams Bhujia 400g", 198, "Courier: Suresh Kale", "Out for Delivery"));
        orderList.add(new OrderItem("#ORD-2406-001", "14 Dec 2026", "Rahul Sharma", "+91 98112 77889", "Baner Road, Lane 3", "• 2x Tata Salt 1kg\n• 1x Aashirvaad Atta 5kg", 293, "Courier: Ravi Jadhav", "Completed"));

        // Default Products
        productList.add(new ProductItem("Tata Salt", "TATA", "Grocery", "1kg", "(Iodised)", 24, 26, 50, "Active"));
        productList.add(new ProductItem("Tata Salt", "TATA", "Grocery", "1kg", "(Rock Salt)", 35, 38, 30, "Active"));
        productList.add(new ProductItem("Aashirvaad Atta", "AASHIRVAAD", "Grocery", "5 kg", "(Whole Wheat)", 245, 265, 25, "Active"));
        productList.add(new ProductItem("Fortune Sunflower Oil", "FORTUNE", "Grocery", "1L", "(Sunflower)", 142, 155, 0, "Out of Stock"));
        productList.add(new ProductItem("Maggi Noodles", "MAGGI", "Snacks", "70 g (Pack of 4)", "(Masala)", 58, 60, 100, "Active"));
        productList.add(new ProductItem("Amul Paneer", "AMUL", "Dairy", "200 g", "(Fresh)", 78, 80, 20, "Active"));
        productList.add(new ProductItem("Amul Taaza Milk", "AMUL", "Dairy", "500 ml", "(Toned)", 27, 28, 4, "Active"));
        productList.add(new ProductItem("Tata Tea Gold", "TATA TEA", "Beverages", "250 g", "(Gold)", 105, 115, 40, "Active"));
        productList.add(new ProductItem("Surf Excel Easy Wash", "SURF EXCEL", "Household", "1 kg", "(Easy Wash)", 115, 130, 30, "Active"));
        productList.add(new ProductItem("Dove Beauty Bar", "DOVE", "Personal Care", "100 g (Pack of 3)", "(Original)", 159, 175, 25, "Active"));
        productList.add(new ProductItem("Haldirams Bhujia", "HALDIRAMS", "Snacks", "400 g", "(Aloo Bhujia)", 99, 110, 35, "Active"));

        // Default Offers
        offerList.add(new OfferItem("BANER15", "Weekend Grocery Saver", "15% OFF (Max ₹100)", "Min order ₹499", "31 Dec 2026", 42, true));
        offerList.add(new OfferItem("FRESH50", "Flat ₹50 Off on Dairy & Bread", "₹50 Flat Discount", "Min order ₹299", "25 Dec 2026", 28, true));
        offerList.add(new OfferItem("DIWALI20", "Festive Mega Basket Offer", "20% OFF", "Min order ₹999", "15 Nov 2026", 115, false));

        // Default Reviews
        reviewList.add(new ReviewItem("Priya K.", "P", "#ec4899", 5, "12 Dec 2026", "\"Fast delivery, fresh items! Everything was well-packed and reached within 15 minutes of dispatch. Really satisfied with the quality of dairy and bread.\"", "Order #ORD-2406-005 • Baner Road", ""));
        reviewList.add(new ReviewItem("Rahul Sharma", "R", "#3b82f6", 5, "10 Dec 2026", "\"Original retail prices and genuine groceries. No marked-up rates unlike other apps. The rider brought items properly packed in sealed brown bags.\"", "Order #ORD-2406-001 • Aundh Cluster", "Thank you Rahul! Glad you liked our packaging."));
        reviewList.add(new ReviewItem("Aniket Deshmukh", "A", "#10b981", 4, "08 Dec 2026", "\"Good experience overall. Sunflower oil and atta packets were in perfect seal condition. Only minor issue was courier took 5 mins extra during peak rain hours.\"", "Order #ORD-2405-982 • Balewadi High Street", ""));
    }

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
