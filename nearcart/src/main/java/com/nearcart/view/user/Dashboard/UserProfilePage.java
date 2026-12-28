package com.nearcart.view.user.Dashboard;

import com.nearcart.config.LocationHelper;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class UserProfilePage {

    public ScrollPane getProfileView() {

        Label pageHeading = new Label("Customer Profile & Delivery Address");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Update your name, contact number, and delivery address across India");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        String fieldStyle = "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px;";

        TextField nameField = new TextField(UserData.customerName);
        nameField.setStyle(fieldStyle);
        TextField phoneField = new TextField(UserData.customerPhone);
        phoneField.setPromptText("+91 98XXXXXXXX");
        phoneField.setStyle(fieldStyle);
        TextField addrField = new TextField(UserData.deliveryAddress);
        addrField.setStyle(fieldStyle);
        HBox.setHgrow(addrField, Priority.ALWAYS);

        Button detectLocBtn = new Button("📍 Current Location");
        detectLocBtn.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 8px 12px; -fx-background-radius: 8px; -fx-cursor: hand;");
        detectLocBtn.setOnAction(e -> {
            detectLocBtn.setDisable(true);
            detectLocBtn.setText("Detecting...");
            new Thread(() -> {
                LocationHelper.LocationResult loc = LocationHelper.detectCurrentLocation();
                Platform.runLater(() -> {
                    detectLocBtn.setDisable(false);
                    detectLocBtn.setText("📍 Current Location");
                    if (loc != null) {
                        addrField.setText(loc.fullAddress);
                        UserData.deliveryAddress = loc.fullAddress;
                        UserData.customerLat = loc.latNum;
                        UserData.customerLng = loc.lngNum;
                        if (UserSidebarNavbar.refreshHeader != null) UserSidebarNavbar.refreshHeader.run();
                    }
                });
            }).start();
        });

        HBox addrRow = new HBox(10, addrField, detectLocBtn);

        VBox card = new VBox(14,
                createLbl("Full Name"), nameField,
                createLbl("Mobile Number"), phoneField,
                createLbl("Delivery Address"), addrRow
        );
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 20px;");

        Label statusMsg = new Label();
        statusMsg.setVisible(false);

        Button saveBtn = new Button("💾 Save Profile");
        saveBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 10px 20px; -fx-background-radius: 8px; -fx-cursor: hand;");
        saveBtn.setOnAction(e -> {
            if (nameField.getText().trim().isEmpty()) {
                statusMsg.setText("Name cannot be empty.");
                statusMsg.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 12px; -fx-font-weight: bold;");
                statusMsg.setVisible(true);
                return;
            }
            UserData.customerName = nameField.getText().trim();
            UserData.customerPhone = phoneField.getText().trim();
            UserData.deliveryAddress = addrField.getText().trim();

            if (UserSidebarNavbar.refreshHeader != null) UserSidebarNavbar.refreshHeader.run();
            statusMsg.setText("✓ Profile & address saved!");
            statusMsg.setStyle("-fx-text-fill: #059669; -fx-font-size: 12px; -fx-font-weight: bold;");
            statusMsg.setVisible(true);
        });

        HBox btnRow = new HBox(14, statusMsg, saveBtn);
        btnRow.setAlignment(Pos.CENTER_RIGHT);

        VBox mainContent = new VBox(18, headerBox, card, btnRow);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private Label createLbl(String text) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: 500;");
        return lbl;
    }
}
