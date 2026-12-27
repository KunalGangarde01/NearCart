package com.nearcart.view.rider.Dashboard;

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
import javafx.scene.layout.VBox;

public class RiderProfilePage {

    public ScrollPane getRiderProfileView() {

        // 1. PAGE HEADER
        Label pageHeading = new Label("Rider Profile & Vehicle Settings");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSubHeading = new Label("Manage your duty availability, delivery zone, vehicle details, and verified documents");
        pageSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox headerBox = new VBox(3, pageHeading, pageSubHeading);

        // 2. DUTY STATUS CARD
        Label dutyTitle = new Label("⏻  Rider Duty Availability");
        dutyTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold;");
        Label dutySub = new Label("Turn off when taking a break so new pickup requests are paused.");
        dutySub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px;");
        VBox dutyLeft = new VBox(3, dutyTitle, dutySub);

        CheckBox onlineCheck = new CheckBox("On Duty (Accepting Orders)");
        onlineCheck.setSelected(RiderData.isOnline);
        onlineCheck.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12px; -fx-font-weight: bold; -fx-cursor: hand;");
        onlineCheck.setOnAction(e -> {
            RiderData.isOnline = onlineCheck.isSelected();
            if (RiderSidebarNavber.refreshSidebar != null) {
                RiderSidebarNavber.refreshSidebar.run();
            }
        });

        BorderPane dutyCard = new BorderPane();
        dutyCard.setLeft(dutyLeft);
        dutyCard.setRight(onlineCheck);
        dutyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");

        // 3. PERSONAL & VEHICLE INFORMATION CARD
        Label infoTitle = new Label("Personal & Vehicle Information");
        infoTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");

        String fieldStyle = "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px; -fx-text-fill: #1e293b;";

        TextField nameField = new TextField(RiderData.riderName);
        nameField.setStyle(fieldStyle);
        VBox nameBox = new VBox(6, createFieldLabel("Full Name"), nameField);
        HBox.setHgrow(nameBox, Priority.ALWAYS);

        TextField phoneField = new TextField(RiderData.riderPhone);
        phoneField.setStyle(fieldStyle);
        VBox phoneBox = new VBox(6, createFieldLabel("Registered Mobile"), phoneField);
        HBox.setHgrow(phoneBox, Priority.ALWAYS);

        HBox row1 = new HBox(16, nameBox, phoneBox);

        TextField zoneField = new TextField(RiderData.zoneName);
        zoneField.setStyle(fieldStyle);
        HBox.setHgrow(zoneField, Priority.ALWAYS);
        Button detectZoneBtn = new Button("📍 Current Location");
        detectZoneBtn.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 8px 12px; -fx-background-radius: 8px; -fx-cursor: hand;");
        detectZoneBtn.setOnAction(e -> {
            detectZoneBtn.setDisable(true);
            detectZoneBtn.setText("Detecting...");
            new Thread(() -> {
                LocationHelper.LocationResult loc = LocationHelper.detectCurrentLocation();
                Platform.runLater(() -> {
                    detectZoneBtn.setDisable(false);
                    detectZoneBtn.setText("📍 Current Location");
                    if (loc != null) {
                        zoneField.setText(loc.city + " - " + loc.region + " Zone");
                        RiderData.zoneName = zoneField.getText();
                        if (RiderSidebarNavber.refreshSidebar != null) RiderSidebarNavber.refreshSidebar.run();
                    }
                });
            }).start();
        });
        HBox zoneRow = new HBox(10, zoneField, detectZoneBtn);
        VBox zoneBox = new VBox(6, createFieldLabel("Primary Delivery Zone"), zoneRow);

        TextField modelField = new TextField(RiderData.vehicleModel);
        modelField.setStyle(fieldStyle);
        VBox modelBox = new VBox(6, createFieldLabel("Vehicle Model"), modelField);
        HBox.setHgrow(modelBox, Priority.ALWAYS);

        TextField plateField = new TextField(RiderData.vehicleNumber);
        plateField.setStyle(fieldStyle);
        VBox plateBox = new VBox(6, createFieldLabel("License Plate Number"), plateField);
        HBox.setHgrow(plateBox, Priority.ALWAYS);

        HBox row2 = new HBox(16, modelBox, plateBox);

        VBox infoCard = new VBox(14, infoTitle, row1, zoneBox, row2);
        infoCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 20px;");

        // 4. VERIFIED DOCUMENTS CARD
        Label docTitle = new Label("KYC & Vehicle Documents");
        docTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");

        HBox docsRow = new HBox(14,
                createDocBadge("Driving License", "MH12-2021-004912"),
                createDocBadge("Vehicle RC", RiderData.vehicleNumber),
                createDocBadge("Aadhaar KYC", "Verified Partner")
        );

        VBox docsCard = new VBox(12, docTitle, docsRow);
        docsCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 20px;");

        // 5. SAVE BUTTON
        Label statusMsg = new Label();
        statusMsg.setVisible(false);

        Button saveBtn = new Button("💾 Save Rider Profile");
        saveBtn.setStyle("-fx-background-color: #6366f1; -fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 10px 20px; -fx-background-radius: 8px; -fx-cursor: hand;");
        saveBtn.setOnAction(e -> {
            String newName = nameField.getText().trim();
            String newPhone = phoneField.getText().trim();
            String newZone = zoneField.getText().trim();
            String newModel = modelField.getText().trim();
            String newPlate = plateField.getText().trim();

            if (newName.isEmpty() || newPhone.isEmpty() || newZone.isEmpty()) {
                statusMsg.setText("Name, phone, and zone cannot be empty.");
                statusMsg.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 12px; -fx-font-weight: bold;");
                statusMsg.setVisible(true);
                return;
            }

            RiderData.riderName = newName;
            RiderData.riderPhone = newPhone;
            RiderData.zoneName = newZone;
            RiderData.vehicleModel = newModel;
            RiderData.vehicleNumber = newPlate;
            RiderData.isOnline = onlineCheck.isSelected();

            if (RiderSidebarNavber.refreshSidebar != null) {
                RiderSidebarNavber.refreshSidebar.run();
            }

            statusMsg.setText("✓ Rider profile updated successfully!");
            statusMsg.setStyle("-fx-text-fill: #059669; -fx-font-size: 12px; -fx-font-weight: bold;");
            statusMsg.setVisible(true);
        });

        HBox btnRow = new HBox(14, statusMsg, saveBtn);
        btnRow.setAlignment(Pos.CENTER_RIGHT);

        VBox mainContent = new VBox(18, headerBox, dutyCard, infoCard, docsCard, btnRow);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private Label createFieldLabel(String text) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500; -fx-font-family: System;");
        return lbl;
    }

    private VBox createDocBadge(String title, String sub) {
        Label t = new Label(title);
        t.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");
        Label s = new Label(sub);
        s.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");
        Label v = new Label("✓ Verified");
        v.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-padding: 2px 8px; -fx-background-radius: 10px;");
        VBox box = new VBox(4, t, s, v);
        box.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 12px;");
        HBox.setHgrow(box, Priority.ALWAYS);
        return box;
    }
}
