package com.nearcart.view.admin.Dashboard;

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

public class AdminSetting {

    public ScrollPane getSettingView() {

        Label pageHeading = new Label("Platform Settings & Controls");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Configure marketplace commission, delivery fees, city hub, and maintenance mode");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        // Maintenance Card
        Label maintTitle = new Label("⏻  Platform Maintenance Mode");
        maintTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold;");
        Label maintSub = new Label("When enabled, new customer checkouts are paused across the platform.");
        maintSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px;");
        VBox maintLeft = new VBox(3, maintTitle, maintSub);

        CheckBox maintCheck = new CheckBox("Maintenance Mode");
        maintCheck.setSelected(AdminData.maintenanceMode);
        maintCheck.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12px; -fx-font-weight: bold; -fx-cursor: hand;");
        maintCheck.setOnAction(e -> {
            AdminData.maintenanceMode = maintCheck.isSelected();
            if (AdminSideNavBar.refreshSidebar != null) AdminSideNavBar.refreshSidebar.run();
        });

        BorderPane maintCard = new BorderPane();
        maintCard.setLeft(maintLeft);
        maintCard.setRight(maintCheck);
        maintCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");

        // Settings Form Card
        String fieldStyle = "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 12px; -fx-font-size: 12.5px;";

        TextField cityField = new TextField(AdminData.cityHub);
        cityField.setStyle(fieldStyle);
        VBox cityBox = new VBox(6, createLbl("Active City Operations"), cityField);

        TextField commField = new TextField(AdminData.commissionRate);
        commField.setStyle(fieldStyle);
        VBox commBox = new VBox(6, createLbl("Platform Commission (%)"), commField);
        HBox.setHgrow(commBox, Priority.ALWAYS);

        TextField feeField = new TextField(AdminData.deliveryFee);
        feeField.setStyle(fieldStyle);
        VBox feeBox = new VBox(6, createLbl("Base Delivery Fee (₹)"), feeField);
        HBox.setHgrow(feeBox, Priority.ALWAYS);

        HBox row1 = new HBox(16, commBox, feeBox);

        TextField phoneField = new TextField(AdminData.supportPhone);
        phoneField.setStyle(fieldStyle);
        VBox phoneBox = new VBox(6, createLbl("24/7 Support Helpline"), phoneField);

        VBox formCard = new VBox(14, cityBox, row1, phoneBox);
        formCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 20px;");

        Label statusMsg = new Label();
        statusMsg.setVisible(false);

        Button saveBtn = new Button("💾 Save Platform Settings");
        saveBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 10px 20px; -fx-background-radius: 8px; -fx-cursor: hand;");
        saveBtn.setOnAction(e -> {
            AdminData.cityHub = cityField.getText().trim();
            AdminData.commissionRate = commField.getText().trim();
            AdminData.deliveryFee = feeField.getText().trim();
            AdminData.supportPhone = phoneField.getText().trim();
            AdminData.maintenanceMode = maintCheck.isSelected();

            if (AdminSideNavBar.refreshSidebar != null) AdminSideNavBar.refreshSidebar.run();
            statusMsg.setText("✓ Platform settings saved!");
            statusMsg.setStyle("-fx-text-fill: #059669; -fx-font-size: 12px; -fx-font-weight: bold;");
            statusMsg.setVisible(true);
        });

        HBox btnRow = new HBox(14, statusMsg, saveBtn);
        btnRow.setAlignment(Pos.CENTER_RIGHT);

        VBox mainContent = new VBox(18, headerBox, maintCard, formCard, btnRow);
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
