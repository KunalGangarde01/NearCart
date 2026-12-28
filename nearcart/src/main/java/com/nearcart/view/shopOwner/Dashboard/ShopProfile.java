package com.nearcart.view.shopOwner.Dashboard;

import com.nearcart.config.LocationHelper;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ShopProfile {

    public ScrollPane getShopProfileView() {

        // 1. PAGE HEADER
        Label pageHeading = new Label("Store Profile & Settings");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");

        Label pageSubHeading = new Label("Configure your store operating hours, local delivery radius, minimum basket, and holiday mode");
        pageSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");

        VBox headerBox = new VBox(3, pageHeading, pageSubHeading);

        // 2. HOLIDAY / VACATION MODE CARD
        Label powerIcon = new Label("⏻");
        powerIcon.setStyle("-fx-text-fill: #059669; -fx-font-size: 14px; -fx-font-weight: bold;");

        Label holidayTitle = new Label("Store Live Status");
        holidayTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox holidayTitleRow = new HBox(6, powerIcon, holidayTitle);
        holidayTitleRow.setAlignment(Pos.CENTER_LEFT);

        Label holidaySub = new Label("When unchecked, your store shows as \"Temporarily Closed\" on customer search and no new orders can be placed.");
        holidaySub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px; -fx-font-family: System;");

        VBox holidayLeft = new VBox(3, holidayTitleRow, holidaySub);

        CheckBox storeActiveCheck = new CheckBox("Store Active");
        storeActiveCheck.setSelected(ShopData.isStoreLive);
        storeActiveCheck.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12px; -fx-font-weight: bold; -fx-font-family: System; -fx-cursor: hand;");
        storeActiveCheck.setOnAction(e -> {
            ShopData.isStoreLive = storeActiveCheck.isSelected();
            if (ShopSidebarNavbar.refreshSidebar != null) {
                ShopSidebarNavbar.refreshSidebar.run();
            }
        });

        BorderPane holidayCard = new BorderPane();
        holidayCard.setLeft(holidayLeft);
        holidayCard.setRight(storeActiveCheck);
        holidayCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");

        // 3. GENERAL BUSINESS INFORMATION CARD
        Label generalTitle = new Label("General Business Information");
        generalTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        Label nameLabel = new Label("Store Public Name");
        nameLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500; -fx-font-family: System;");
        TextField nameField = new TextField(ShopData.storeName);
        nameField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px; -fx-text-fill: #1e293b;");
        VBox nameBox = new VBox(6, nameLabel, nameField);

        Label addressLabel = new Label("Physical Street Address");
        addressLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500; -fx-font-family: System;");
        TextField addressField = new TextField(ShopData.storeAddress);
        addressField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px; -fx-text-fill: #1e293b;");
        VBox addressBox = new VBox(6, addressLabel, addressField);

        Label contactLabel = new Label("Official Contact Number");
        contactLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500; -fx-font-family: System;");
        TextField contactField = new TextField(ShopData.storePhone);
        contactField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px; -fx-text-fill: #1e293b;");
        VBox contactBox = new VBox(6, contactLabel, contactField);

        VBox generalCard = new VBox(14, generalTitle, nameBox, addressBox, contactBox);
        generalCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 20px;");

        // 4. OPERATING PARAMETERS CARD
        Label opTitle = new Label("Operating Parameters");
        opTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        Label timingsLabel = new Label("Store Timings");
        timingsLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500; -fx-font-family: System;");
        TextField timingsField = new TextField(ShopData.storeTimings);
        timingsField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px; -fx-text-fill: #1e293b;");
        VBox timingsBox = new VBox(6, timingsLabel, timingsField);
        HBox.setHgrow(timingsBox, Priority.ALWAYS);

        Label radiusLabel = new Label("Delivery Radius (km)");
        radiusLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500; -fx-font-family: System;");
        TextField radiusField = new TextField(ShopData.deliveryRadius);
        radiusField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px; -fx-text-fill: #1e293b;");
        VBox radiusBox = new VBox(6, radiusLabel, radiusField);
        HBox.setHgrow(radiusBox, Priority.ALWAYS);

        HBox timingRadiusRow = new HBox(16, timingsBox, radiusBox);

        Label minOrderLabel = new Label("Minimum Order Amount (₹)");
        minOrderLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500; -fx-font-family: System;");
        TextField minOrderField = new TextField(ShopData.minOrderAmount);
        minOrderField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px; -fx-text-fill: #1e293b;");
        VBox minOrderBox = new VBox(6, minOrderLabel, minOrderField);

        // Store Geolocation Pin & Map View
        Label geoLabel = new Label("Store Geolocation Pin");
        geoLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500; -fx-font-family: System;");
        Button detectStoreLocBtn = new Button("📍 Use Current Location");
        detectStoreLocBtn.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 5px 10px; -fx-background-radius: 6px; -fx-cursor: hand;");
        BorderPane geoTop = new BorderPane();
        geoTop.setLeft(geoLabel);
        geoTop.setRight(detectStoreLocBtn);

        BorderPane mapPane = new BorderPane();
        mapPane.setPrefHeight(180);
        mapPane.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 10px; -fx-padding: 12px;");

        Label mapPlaceholderText = new Label("Local Zone Cluster • Delivery Radius: " + ShopData.deliveryRadius + " km");
        mapPlaceholderText.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        BorderPane.setAlignment(mapPlaceholderText, Pos.TOP_RIGHT);
        mapPane.setTop(mapPlaceholderText);

        Label mapPin = new Label("📍\n" + ShopData.storeName);
        mapPin.setStyle("-fx-background-color: #1e293b; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-border-color: #6366f1; -fx-border-radius: 8px; -fx-alignment: center;");
        StackPane mapCenterBox = new StackPane(mapPin);
        mapPane.setCenter(mapCenterBox);

        Label coordLabel = new Label("📍 " + ShopData.storeLat + ", " + ShopData.storeLng);
        coordLabel.setStyle("-fx-background-color: #1e293b; -fx-text-fill: #cbd5e1; -fx-font-size: 10.5px; -fx-padding: 4px 10px; -fx-background-radius: 6px; -fx-font-family: System;");
        BorderPane.setAlignment(coordLabel, Pos.BOTTOM_LEFT);
        mapPane.setBottom(coordLabel);

        detectStoreLocBtn.setOnAction(e -> {
            detectStoreLocBtn.setDisable(true);
            detectStoreLocBtn.setText("Detecting...");
            new Thread(() -> {
                LocationHelper.LocationResult loc = LocationHelper.detectCurrentLocation();
                Platform.runLater(() -> {
                    detectStoreLocBtn.setDisable(false);
                    detectStoreLocBtn.setText("📍 Use Current Location");
                    if (loc != null) {
                        addressField.setText(loc.fullAddress);
                        ShopData.storeAddress = loc.fullAddress;
                        ShopData.storeLat = loc.lat;
                        ShopData.storeLng = loc.lng;
                        ShopData.storeLatNum = loc.latNum;
                        ShopData.storeLngNum = loc.lngNum;
                        coordLabel.setText("📍 " + loc.lat + ", " + loc.lng);
                        mapPlaceholderText.setText(loc.city + " • Delivery Radius: " + ShopData.deliveryRadius + " km");
                    }
                });
            }).start();
        });

        VBox mapBox = new VBox(6, geoTop, mapPane);

        VBox operatingCard = new VBox(14, opTitle, timingRadiusRow, minOrderBox, mapBox);
        operatingCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 20px;");

        // 5. BOTTOM SAVE ACTION BUTTON + STATUS MESSAGE
        Label statusMsg = new Label();
        statusMsg.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-font-family: System;");
        statusMsg.setVisible(false);

        Button updateBtn = new Button("💾 Update Store Settings");
        updateBtn.setStyle("-fx-background-color: #6366f1; -fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 10px 20px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        updateBtn.setOnAction(e -> {
            String newName = nameField.getText().trim();
            String newAddr = addressField.getText().trim();
            String newPhone = contactField.getText().trim();
            String newTimings = timingsField.getText().trim();
            String newRadius = radiusField.getText().trim();
            String newMinOrder = minOrderField.getText().trim();

            if (newName.isEmpty() || newAddr.isEmpty() || newPhone.isEmpty()) {
                statusMsg.setText("Store name, address, and contact number cannot be empty.");
                statusMsg.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 12px; -fx-font-weight: bold;");
                statusMsg.setVisible(true);
                return;
            }

            ShopData.storeName = newName;
            ShopData.storeAddress = newAddr;
            ShopData.storePhone = newPhone;
            ShopData.storeTimings = newTimings;
            ShopData.deliveryRadius = newRadius;
            ShopData.minOrderAmount = newMinOrder;
            ShopData.isStoreLive = storeActiveCheck.isSelected();

            mapPin.setText("📍\n" + ShopData.storeName);
            mapPlaceholderText.setText("Local Zone Cluster • Delivery Radius: " + ShopData.deliveryRadius + " km");

            if (ShopSidebarNavbar.refreshSidebar != null) {
                ShopSidebarNavbar.refreshSidebar.run();
            }

            statusMsg.setText("✓ Store settings updated successfully!");
            statusMsg.setStyle("-fx-text-fill: #059669; -fx-font-size: 12px; -fx-font-weight: bold;");
            statusMsg.setVisible(true);
        });

        HBox buttonRow = new HBox(14, statusMsg, updateBtn);
        buttonRow.setAlignment(Pos.CENTER_RIGHT);

        VBox mainContent = new VBox(18, headerBox, holidayCard, generalCard, operatingCard, buttonRow);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");

        return scroll;
    }
}
