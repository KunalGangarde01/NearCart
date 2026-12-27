package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

final class UserDashboardComponents {

    private UserDashboardComponents() {
    }

    static VBox createStoresSection() {
        Label title = new Label("Nearby Stores in Local Zone");
        title.setStyle("-fx-text-fill: #111827; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label count = new Label("3 featured stores");
        count.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #047857; -fx-background-radius: 14px; -fx-padding: 6px 9px; -fx-font-size: 9px; -fx-font-weight: bold;");
        HBox heading = new HBox(10, title, count);
        heading.setAlignment(Pos.CENTER_LEFT);

        HBox stores = new HBox(12,
                createStoreCard("🥬", "Fresh Organic Hub", "Groceries · Fresh Produce", "4.9 ★ · 200+ reviews", "15-20 min · 1.2 km"),
                createStoreCard("💊", "Local Zone Medical Store", "Pharmacy · Health", "4.8 ★ · 120+ reviews", "15 min · 0.8 km"),
                createStoreCard("🛒", "Daily Needs Kirana", "Groceries · Daily Needs", "4.7 ★ · 95+ reviews", "20 min · 1.5 km"));
        VBox card = new VBox(14, heading, stores);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 16px; -fx-border-color: #e5e7eb; -fx-border-radius: 16px; -fx-padding: 18px;");
        return card;
    }

    static VBox createPageHeading(String title, String subtitle) {
        Label heading = new Label(title);
        heading.setStyle("-fx-text-fill: #111827; -fx-font-size: 20px; -fx-font-weight: bold;");
        Label description = new Label(subtitle);
        description.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");
        return new VBox(5, heading, description);
    }

    static Button createFilterButton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #475569; -fx-background-radius: 16px; -fx-border-color: #e2e8f0; -fx-border-radius: 16px; -fx-padding: 7px 10px; -fx-font-size: 9px; -fx-cursor: hand;");
        return button;
    }

    static VBox createStoreCard(String icon, String name, String category, String rating, String delivery) {
        Label storeIcon = new Label(icon);
        StackPane iconBox = new StackPane(storeIcon);
        iconBox.setPrefSize(42, 42);
        iconBox.setStyle("-fx-background-color: #eef2ff; -fx-background-radius: 12px;");

        Label storeName = new Label(name);
        storeName.setStyle("-fx-text-fill: #111827; -fx-font-size: 12px; -fx-font-weight: bold;");
        Label storeCategory = new Label(category);
        storeCategory.setStyle("-fx-text-fill: #64748b; -fx-font-size: 9px;");
        VBox storeDetails = new VBox(4, storeName, storeCategory);
        HBox storeTop = new HBox(9, iconBox, storeDetails);
        storeTop.setAlignment(Pos.CENTER_LEFT);

        Label storeRating = new Label(rating);
        storeRating.setStyle("-fx-background-color: #fffbeb; -fx-text-fill: #b45309; -fx-background-radius: 12px; -fx-padding: 5px 7px; -fx-font-size: 8px; -fx-font-weight: bold;");
        Label deliveryInfo = new Label("⚡ " + delivery);
        deliveryInfo.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #047857; -fx-background-radius: 12px; -fx-padding: 5px 7px; -fx-font-size: 8px; -fx-font-weight: bold;");
        HBox badges = new HBox(6, storeRating, deliveryInfo);
        badges.setAlignment(Pos.CENTER_LEFT);

        Button viewButton = new Button("View Store  →");
        viewButton.setMaxWidth(Double.MAX_VALUE);
        viewButton.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-background-radius: 8px; -fx-padding: 8px; -fx-font-size: 9px; -fx-font-weight: bold; -fx-cursor: hand;");

        VBox card = new VBox(12, storeTop, badges, viewButton);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 14px;");
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    static HBox createProductChip(String icon, String name, String price) {
        Label product = new Label(icon + "  " + name + "  " + price);
        product.setStyle("-fx-text-fill: #334155; -fx-font-size: 10px; -fx-font-weight: bold;");
        HBox chip = new HBox(product);
        chip.setAlignment(Pos.CENTER);
        chip.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 18px; -fx-padding: 10px 12px;");
        HBox.setHgrow(chip, Priority.ALWAYS);
        return chip;
    }

    static VBox createCategoryCard(String icon, String name, String count, boolean selected) {
        StackPane iconCircle = new StackPane(new Label(icon));
        iconCircle.setPrefSize(40, 40);
        iconCircle.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 20px;");
        Label categoryName = new Label(name);
        categoryName.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label storeCount = new Label(count);
        storeCount.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px;");
        VBox card = new VBox(6, iconCircle, categoryName, storeCount);
        card.setAlignment(Pos.CENTER);
        card.setStyle(selected
                ? "-fx-background-color: #fafaff; -fx-background-radius: 12px; -fx-border-color: #8b5cf6; -fx-border-radius: 12px; -fx-padding: 10px;"
                : "-fx-background-color: #f8fafc; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 10px;");
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }
}
