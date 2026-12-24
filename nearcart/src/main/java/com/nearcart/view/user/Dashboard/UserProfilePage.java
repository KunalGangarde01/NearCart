package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class UserProfilePage {

    public VBox getProfileView(String customerName, String email) {
        VBox heading = UserDashboardComponents.createPageHeading(
                "Profile & Settings", "Manage your personal details, saved addresses and preferences.");
        Button personalTab = createTab("Personal Info");
        Button addressTab = createTab("Saved Addresses");
        Button notificationTab = createTab("Notification Settings");
        HBox tabs = new HBox(8, personalTab, addressTab, notificationTab);
        VBox tabContent = new VBox();

        personalTab.setOnAction(e -> {
            setActiveTab(personalTab, personalTab, addressTab, notificationTab);
            tabContent.getChildren().setAll(createPersonalInfo(customerName, email));
        });
        addressTab.setOnAction(e -> {
            setActiveTab(addressTab, personalTab, addressTab, notificationTab);
            tabContent.getChildren().setAll(createSavedAddresses());
        });
        notificationTab.setOnAction(e -> {
            setActiveTab(notificationTab, personalTab, addressTab, notificationTab);
            tabContent.getChildren().setAll(createNotificationSettings());
        });
        personalTab.fire();
        return new VBox(16, heading, tabs, tabContent);
    }

    private VBox createPersonalInfo(String customerName, String email) {
        TextField nameField = createField("Full Name", customerName);
        TextField emailField = createField("Email Address", email);
        TextField phoneField = createField("Mobile Number", "");
        phoneField.setPromptText("Enter your mobile number");
        Button saveButton = createSaveButton();
        Label message = createDemoMessage();
        saveButton.setOnAction(e -> message.setText("Personal information saved for this demo."));
        VBox card = new VBox(12,
                createFieldLabel("Full Name"), nameField,
                createFieldLabel("Email Address"), emailField,
                createFieldLabel("Mobile Number"), phoneField,
                saveButton, message);
        styleCard(card);
        return card;
    }

    private VBox createSavedAddresses() {
        VBox addressList = new VBox(10,
                createAddress("⌂  Home", "Flat 402, Baner Road, Pune 411045", "Default"),
                createAddress("▣  Work", "Aundh Road, Pune 411007", "Work"));
        Button addButton = new Button("+  Add New Address");
        addButton.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label message = createDemoMessage();
        addButton.setOnAction(e -> message.setText(
                "New address entry is not connected in this frontend demo."));
        VBox card = new VBox(12, addressList, addButton, message);
        styleCard(card);
        return card;
    }

    private HBox createAddress(String title, String address, String tag) {
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 11px; -fx-font-weight: bold;");
        Label addressLabel = new Label(address);
        addressLabel.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        VBox details = new VBox(5, titleLabel, addressLabel);
        Label tagLabel = new Label(tag);
        tagLabel.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 12px; -fx-padding: 5px 8px; -fx-font-size: 9px;");
        HBox row = new HBox(12, details, tagLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(details, javafx.scene.layout.Priority.ALWAYS);
        row.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 9px; -fx-padding: 12px;");
        return row;
    }

    private VBox createNotificationSettings() {
        CheckBox orderUpdates = new CheckBox("Order status and delivery updates");
        CheckBox offers = new CheckBox("Deals and nearby store offers");
        CheckBox autoBooking = new CheckBox("Daily auto-booking reminders");
        orderUpdates.setSelected(true);
        offers.setSelected(true);
        autoBooking.setSelected(true);
        Button saveButton = createSaveButton();
        Label message = createDemoMessage();
        saveButton.setOnAction(e -> message.setText("Notification preferences saved for this demo."));
        VBox card = new VBox(14,
                orderUpdates, offers, autoBooking, saveButton, message);
        styleCard(card);
        return card;
    }

    private TextField createField(String label, String value) {
        TextField field = new TextField(value);
        field.setPromptText(label);
        field.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 9px;");
        return field;
    }

    private Label createFieldLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: #334155; -fx-font-size: 10px; -fx-font-weight: bold;");
        return label;
    }

    private Button createTab(String text) {
        Button tab = new Button(text);
        tab.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #475569; -fx-background-radius: 8px; -fx-border-color: #e5e7eb; -fx-border-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px;");
        return tab;
    }

    private void setActiveTab(Button active, Button personal, Button address, Button notification) {
        for (Button tab : new Button[]{personal, address, notification}) {
            tab.setStyle(tab == active
                    ? "-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 8px; -fx-border-color: #c7d2fe; -fx-border-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px; -fx-font-weight: bold;"
                    : "-fx-background-color: #ffffff; -fx-text-fill: #475569; -fx-background-radius: 8px; -fx-border-color: #e5e7eb; -fx-border-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px;");
        }
    }

    private Button createSaveButton() {
        Button button = new Button("Save Changes");
        button.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-background-radius: 8px; -fx-padding: 10px 16px; -fx-font-size: 10px; -fx-font-weight: bold; -fx-cursor: hand;");
        return button;
    }

    private Label createDemoMessage() {
        Label message = new Label("Changes are saved for this demo only.");
        message.setStyle("-fx-text-fill: #64748b; -fx-font-size: 9px;");
        return message;
    }

    private void styleCard(VBox card) {
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 18px;");
    }
}
