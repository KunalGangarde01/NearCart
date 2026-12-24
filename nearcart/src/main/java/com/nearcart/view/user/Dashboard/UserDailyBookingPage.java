package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class UserDailyBookingPage {

    public VBox getDailyBookingView() {
        Label title = new Label("Daily Auto Product Booking");
        title.setStyle("-fx-text-fill: #111827; -fx-font-size: 21px; -fx-font-weight: bold;");
        Label subtitle = new Label("Auto-scheduled morning deliveries from Pune neighborhood stores.");
        subtitle.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");
        VBox heading = new VBox(5, title, subtitle);
        Button newBooking = new Button("+  New Auto-Booking");
        newBooking.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-background-radius: 9px; -fx-padding: 10px 14px; -fx-font-size: 10px; -fx-font-weight: bold;");
        HBox header = new HBox(12, heading, newBooking);
        header.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(heading, Priority.ALWAYS);

        HBox summary = new HBox(12,
                createSummaryCard("ACTIVE SUBSCRIPTIONS", "2 Items", "Scheduled & auto-delivered"),
                createSummaryCard("NEXT DELIVERY WINDOW", "Tomorrow, 6:00 AM", "Early morning doorstep drop"),
                createSummaryCard("AUTO-PAY PROTECTION", "UPI AutoPay Active", "Billed upon doorstep delivery"));

        Button bookingsTab = new Button("My Auto-Bookings (2)");
        Button timelineTab = new Button("7-Day Delivery Timeline");
        Button essentialsTab = new Button("Popular Daily Essentials");
        newBooking.setOnAction(e -> essentialsTab.fire());
        for (Button tab : new Button[]{bookingsTab, timelineTab, essentialsTab}) {
            tab.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #475569; -fx-background-radius: 8px; -fx-border-color: #e5e7eb; -fx-border-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px;");
        }
        bookingsTab.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 8px; -fx-border-color: #c7d2fe; -fx-border-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px; -fx-font-weight: bold;");
        HBox tabs = new HBox(8, bookingsTab, timelineTab, essentialsTab);
        VBox subscriptions = new VBox(12,
                createBookingCard("🥛", "Amul Taaza Milk", "Amul · 500 ml pouch · Toned",
                        "Every day", "Early Morning (6:00 AM - 7:30 AM)", "₹54 / drop", 2),
                createBookingCard("🍞", "Brown Whole Wheat Bread", "The Baker's Dozen · 400 g",
                        "Alternate days", "Morning (7:30 AM - 9:00 AM)", "₹55 / drop", 1));
        VBox tabContent = new VBox(12);
        tabContent.getChildren().setAll(subscriptions.getChildren());
        bookingsTab.setOnAction(e -> {
            setActiveTab(bookingsTab, bookingsTab, timelineTab, essentialsTab);
            tabContent.getChildren().setAll(subscriptions.getChildren());
        });
        timelineTab.setOnAction(e -> {
            setActiveTab(timelineTab, bookingsTab, timelineTab, essentialsTab);
            tabContent.getChildren().setAll(
                    createTimelineItem("Today", "6:00 AM - 7:30 AM", "Amul Taaza Milk · 2 pouches"),
                    createTimelineItem("Tomorrow", "6:00 AM - 7:30 AM", "Milk delivery scheduled"),
                    createTimelineItem("Day 3", "7:30 AM - 9:00 AM", "Brown bread delivery scheduled"),
                    createTimelineItem("Day 4", "6:00 AM - 7:30 AM", "Milk delivery scheduled"));
        });
        essentialsTab.setOnAction(e -> {
            setActiveTab(essentialsTab, bookingsTab, timelineTab, essentialsTab);
            tabContent.getChildren().setAll(
                    createEssentialCard("🥛", "Amul Taaza Milk", "500 ml · ₹27"),
                    createEssentialCard("🍞", "Whole Wheat Bread", "400 g · ₹55"),
                    createEssentialCard("🥚", "Farm Fresh Eggs", "12 pieces · ₹84"));
        });
        return new VBox(16, header, summary, tabs, tabContent);
    }

    private VBox createTimelineItem(String day, String time, String item) {
        Label dayLabel = new Label(day);
        dayLabel.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label detail = new Label(time + "  ·  " + item);
        detail.setStyle("-fx-text-fill: #475569; -fx-font-size: 10px;");
        VBox row = new VBox(6, dayLabel, detail);
        row.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-color: #e5e7eb; -fx-border-radius: 10px; -fx-padding: 13px;");
        return row;
    }

    private HBox createEssentialCard(String icon, String name, String price) {
        Label product = new Label(icon + "  " + name + "  ·  " + price);
        product.setStyle("-fx-text-fill: #334155; -fx-font-size: 10px; -fx-font-weight: bold;");
        Button add = new Button("Add to Auto-Booking");
        add.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 8px; -fx-padding: 8px 10px; -fx-font-size: 9px; -fx-font-weight: bold;");
        add.setOnAction(e -> add.setText("Added (demo)"));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox row = new HBox(10, product, spacer, add);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-color: #e5e7eb; -fx-border-radius: 10px; -fx-padding: 12px;");
        return row;
    }

    private void setActiveTab(Button active, Button bookings, Button timeline, Button essentials) {
        for (Button tab : new Button[]{bookings, timeline, essentials}) {
            tab.setStyle(tab == active
                    ? "-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 8px; -fx-border-color: #c7d2fe; -fx-border-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px; -fx-font-weight: bold;"
                    : "-fx-background-color: #ffffff; -fx-text-fill: #475569; -fx-background-radius: 8px; -fx-border-color: #e5e7eb; -fx-border-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px;");
        }
    }

    private VBox createSummaryCard(String title, String value, String detail) {
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill: #64748b; -fx-font-size: 9px; -fx-font-weight: bold;");
        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-text-fill: #111827; -fx-font-size: 14px; -fx-font-weight: bold;");
        Label detailLabel = new Label(detail);
        detailLabel.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px;");
        VBox card = new VBox(7, titleLabel, valueLabel, detailLabel);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 14px;");
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    private VBox createBookingCard(String icon, String name, String details,
            String frequency, String slot, String price, int startingQuantity) {
        Label status = new Label("● Auto-Delivering");
        status.setStyle("-fx-text-fill: #047857; -fx-font-size: 9px; -fx-font-weight: bold;");
        Label frequencyLabel = new Label(frequency);
        frequencyLabel.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-background-radius: 12px; -fx-padding: 5px 8px; -fx-font-size: 9px;");
        Button pauseButton = new Button("Pause");
        Button cancelButton = new Button("Cancel subscription");
        pauseButton.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #475569; -fx-background-radius: 8px; -fx-padding: 7px 10px; -fx-font-size: 9px;");
        cancelButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #dc2626; -fx-padding: 7px 10px; -fx-font-size: 9px;");
        pauseButton.setOnAction(e -> {
            boolean active = status.getText().contains("Auto-Delivering");
            status.setText(active ? "● Paused" : "● Auto-Delivering");
            status.setStyle(active
                    ? "-fx-text-fill: #c2410c; -fx-font-size: 9px; -fx-font-weight: bold;"
                    : "-fx-text-fill: #047857; -fx-font-size: 9px; -fx-font-weight: bold;");
            pauseButton.setText(active ? "Resume" : "Pause");
        });
        cancelButton.setOnAction(e -> {
            status.setText("Cancelled");
            status.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 9px; -fx-font-weight: bold;");
            pauseButton.setDisable(true);
            cancelButton.setDisable(true);
        });
        HBox actions = new HBox(6, pauseButton, cancelButton);
        actions.setAlignment(Pos.CENTER_RIGHT);
        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);
        HBox top = new HBox(10, status, frequencyLabel, topSpacer, actions);
        top.setAlignment(Pos.CENTER_LEFT);

        Label productIcon = new Label(icon);
        productIcon.setStyle("-fx-font-size: 28px;");
        Label productName = new Label(name);
        productName.setStyle("-fx-text-fill: #111827; -fx-font-size: 14px; -fx-font-weight: bold;");
        Label productDetails = new Label(details);
        productDetails.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        Label store = new Label("⌂  Local neighborhood store");
        store.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 9px;");
        VBox productInfo = new VBox(5, productName, productDetails, store);
        HBox productRow = new HBox(12, productIcon, productInfo);
        productRow.setAlignment(Pos.CENTER_LEFT);

        Label slotLabel = new Label("Delivery Slot:  " + slot);
        Label addressLabel = new Label("Deliver To:  Flat 402, Baner Road, Pune 411045");
        slotLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 10px;");
        addressLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 10px;");
        VBox deliveryInfo = new VBox(8, slotLabel, addressLabel);

        Label quantity = new Label(String.valueOf(startingQuantity));
        Button minus = new Button("−");
        Button plus = new Button("+");
        Label quantityTitle = new Label("Quantity:");
        minus.setOnAction(e -> {
            int value = Integer.parseInt(quantity.getText());
            if (value > 1) {
                quantity.setText(String.valueOf(value - 1));
            }
        });
        plus.setOnAction(e -> quantity.setText(
                String.valueOf(Integer.parseInt(quantity.getText()) + 1)));
        HBox quantityControl = new HBox(8, quantityTitle, minus, quantity, plus);
        quantityControl.setAlignment(Pos.CENTER_LEFT);
        Label priceLabel = new Label(price);
        priceLabel.setStyle("-fx-text-fill: #111827; -fx-font-size: 11px; -fx-font-weight: bold;");
        Button skipButton = new Button("Skip Tomorrow");
        skipButton.setOnAction(e -> skipButton.setText("Tomorrow Skipped"));
        Region bottomSpacer = new Region();
        HBox.setHgrow(bottomSpacer, Priority.ALWAYS);
        HBox bottom = new HBox(12, quantityControl, priceLabel, bottomSpacer, skipButton);
        bottom.setAlignment(Pos.CENTER_LEFT);
        VBox card = new VBox(14, top, productRow, deliveryInfo, bottom);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 16px;");
        return card;
    }
}
