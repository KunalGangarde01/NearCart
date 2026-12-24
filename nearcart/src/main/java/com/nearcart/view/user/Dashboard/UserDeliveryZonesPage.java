package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class UserDeliveryZonesPage {

    public VBox getDeliveryZonesView() {
        VBox heading = UserDashboardComponents.createPageHeading(
                "Delivery Zones", "Choose a saved address or check a new delivery location.");
        RadioButton homeAddress = new RadioButton("Home  ·  Flat 402, Baner Road, Pune 411045");
        RadioButton workAddress = new RadioButton("Work  ·  Aundh Road, Pune 411007");
        ToggleGroup addresses = new ToggleGroup();
        homeAddress.setToggleGroup(addresses);
        workAddress.setToggleGroup(addresses);
        homeAddress.setSelected(true);
        VBox savedAddresses = new VBox(14,
                createAddressOption(homeAddress, "Default delivery address"),
                createAddressOption(workAddress, "Office"));
        savedAddresses.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 16px;");

        Label mapIcon = new Label("📍");
        mapIcon.setStyle("-fx-font-size: 30px;");
        Label mapText = new Label("Map preview");
        mapText.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: bold;");
        Label mapDetail = new Label("Baner, Pune · NearCart delivery area");
        mapDetail.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        VBox mapPlaceholder = new VBox(8, mapIcon, mapText, mapDetail);
        mapPlaceholder.setAlignment(Pos.CENTER);
        mapPlaceholder.setMinHeight(190);
        mapPlaceholder.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 12px; -fx-border-color: #e2e8f0; -fx-border-radius: 12px;");

        Button gpsButton = new Button("◎  Use my current location");
        gpsButton.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #4f46e5; -fx-background-radius: 8px; -fx-border-color: #c7d2fe; -fx-border-radius: 8px; -fx-padding: 9px 12px; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label message = new Label("Delivery available in Baner · 15-20 min");
        message.setStyle("-fx-text-fill: #047857; -fx-font-size: 10px;");
        gpsButton.setOnAction(e -> message.setText(
                "Location access is not connected in this demo. Choose a saved address."));
        Button confirmButton = new Button("Confirm Delivery Address");
        confirmButton.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-background-radius: 8px; -fx-padding: 9px 14px; -fx-font-size: 10px; -fx-font-weight: bold;");
        confirmButton.setOnAction(e -> {
            RadioButton selected = (RadioButton) addresses.getSelectedToggle();
            message.setText("Delivery address confirmed: " + selected.getText().split("  ·  ")[0]);
        });
        HBox actions = new HBox(10, gpsButton, confirmButton);
        actions.setAlignment(Pos.CENTER_LEFT);
        VBox leftColumn = new VBox(12,
                new Label("Saved Addresses"), savedAddresses, actions, message);
        ((Label) leftColumn.getChildren().get(0)).setStyle(
                "-fx-text-fill: #111827; -fx-font-size: 13px; -fx-font-weight: bold;");
        VBox rightColumn = new VBox(10,
                new Label("Check the delivery area"), mapPlaceholder);
        ((Label) rightColumn.getChildren().get(0)).setStyle(
                "-fx-text-fill: #111827; -fx-font-size: 13px; -fx-font-weight: bold;");
        HBox columns = new HBox(16, leftColumn, rightColumn);
        HBox.setHgrow(leftColumn, Priority.ALWAYS);
        HBox.setHgrow(rightColumn, Priority.ALWAYS);
        leftColumn.prefWidthProperty().bind(columns.widthProperty().multiply(0.50));
        rightColumn.prefWidthProperty().bind(columns.widthProperty().multiply(0.47));
        return new VBox(16, heading, columns);
    }

    private VBox createAddressOption(RadioButton option, String label) {
        Label type = new Label(label);
        type.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px;");
        option.setStyle("-fx-text-fill: #334155; -fx-font-size: 10px;");
        VBox details = new VBox(6, type, option);
        return details;
    }
}
