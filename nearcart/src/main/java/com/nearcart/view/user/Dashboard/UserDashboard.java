package com.nearcart.view.user.Dashboard;

import com.nearcart.config.CloudinaryConfig;
import com.nearcart.view.shopOwner.Dashboard.ShopData;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class UserDashboard {

    public Scene getDashboardScene(String email, Runnable backToLogin) {
        UserSidebarNavbar sidebarNavbar = new UserSidebarNavbar();
        return sidebarNavbar.getUserShellScene(email, backToLogin);
    }

    public ScrollPane getUserDashboardView(String customerName) {

        int availableProducts = ShopData.productList.size();
        int cartCount = UserData.getCartItemCount();
        int ordersCount = UserData.orderList.size();

        // 1. HEADER
        Label pageHeading = new Label("Welcome, " + customerName);
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSub = new Label("Order groceries, dairy & essentials from local stores across India • " + ShopData.storeName);
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox titleBox = new VBox(2, pageHeading, pageSub);

        Button browseBtn = new Button("📦 Browse Catalog (" + availableProducts + ")");
        browseBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
        browseBtn.setOnAction(e -> {
            if (UserSidebarNavbar.goCatalog != null) UserSidebarNavbar.goCatalog.run();
        });

        Button viewCartBtn = new Button("🛒 View Cart (" + cartCount + ")");
        viewCartBtn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand;");
        viewCartBtn.setOnAction(e -> {
            if (UserSidebarNavbar.goCart != null) UserSidebarNavbar.goCart.run();
        });

        HBox headerBtns = new HBox(10, browseBtn, viewCartBtn);
        headerBtns.setAlignment(Pos.CENTER_RIGHT);

        BorderPane headerRow = new BorderPane();
        headerRow.setLeft(titleBox);
        headerRow.setRight(headerBtns);

        // 2. METRIC CARDS (3 Cards)
        VBox m1 = createMetricCard("STORE STATUS", "🏪", "#059669", "#ecfdf5",
                ShopData.isStoreLive ? "Open Now" : "Closed", ShopData.storeName + " • " + ShopData.storeTimings, "#10b981");
        VBox m2 = createMetricCard("ITEMS IN CART", "🛒", "#4f46e5", "#eef2ff",
                cartCount + " Items", "Total: ₹" + UserData.getCartTotal(), "#4f46e5");
        VBox m3 = createMetricCard("YOUR ORDERS", "📄", "#2563eb", "#eff6ff",
                ordersCount + " Orders", "Active & past orders", "#3b82f6");

        HBox statsRow = new HBox(16, m1, m2, m3);

        // 3. BLINKIT-STYLE PRODUCT CARDS GRID
        Label prodTitle = new Label("Shop Fresh Products");
        prodTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 16px; -fx-font-weight: bold;");
        Label prodSub = new Label("Delivered in 15 minutes from " + ShopData.storeName);
        prodSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");
        VBox prodHead = new VBox(2, prodTitle, prodSub);

        Button seeAllBtn = new Button("See All Products →");
        seeAllBtn.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 6px; -fx-cursor: hand;");
        seeAllBtn.setOnAction(e -> {
            if (UserSidebarNavbar.goCatalog != null) UserSidebarNavbar.goCatalog.run();
        });

        BorderPane prodTop = new BorderPane();
        prodTop.setLeft(prodHead);
        prodTop.setRight(seeAllBtn);

        FlowPane productsGrid = new FlowPane();
        productsGrid.setHgap(14);
        productsGrid.setVgap(14);

        if (ShopData.productList.isEmpty()) {
            Label emptyLbl = new Label("No products listed by the shop yet. Ask Shop Owner to add products.");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 12.5px; -fx-padding: 24px 0;");
            productsGrid.getChildren().add(emptyLbl);
        } else {
            int limit = Math.min(8, ShopData.productList.size());
            for (int i = 0; i < limit; i++) {
                productsGrid.getChildren().add(createBlinkitCard(ShopData.productList.get(i)));
            }
        }

        VBox productsSection = new VBox(14, prodTop, productsGrid);

        VBox mainContent = new VBox(20, headerRow, statsRow, productsSection);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private VBox createBlinkitCard(ShopData.ProductItem p) {
        // Image Box
        StackPane imgBox = new StackPane();
        imgBox.setPrefSize(190, 120);
        imgBox.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 10px;");
        if (p.imageUrl != null && !p.imageUrl.isEmpty()) {
            ImageView imgView = new ImageView(CloudinaryConfig.getFastImage(p.imageUrl, 160, 110));
            imgBox.getChildren().add(imgView);
        } else {
            Label fallback = new Label("📦");
            fallback.setStyle("-fx-font-size: 36px;");
            imgBox.getChildren().add(fallback);
        }

        Label etaBadge = new Label("⏱ 15 MINS");
        etaBadge.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #334155; -fx-font-size: 9.5px; -fx-font-weight: bold; -fx-padding: 2px 6px; -fx-background-radius: 4px;");

        Label nameLbl = new Label(p.name);
        nameLbl.setWrapText(true);
        nameLbl.setPrefHeight(34);
        nameLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold;");

        Label sizeLbl = new Label(p.sizeBadge + " " + p.variant);
        sizeLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");

        Label priceLbl = new Label("₹" + p.price);
        priceLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold;");
        Label mrpLbl = new Label("₹" + p.mrp);
        mrpLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10.5px; -fx-strikethrough: true;");
        mrpLbl.setVisible(p.mrp > p.price);
        VBox priceBox = new VBox(1, priceLbl, mrpLbl);

        Button addBtn = new Button(p.stock <= 0 ? "OUT" : "ADD");
        addBtn.setDisable(p.stock <= 0);
        addBtn.setStyle(p.stock <= 0
                ? "-fx-background-color: #f1f5f9; -fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 6px 14px; -fx-background-radius: 8px;"
                : "-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-border-color: #10b981; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 16px; -fx-cursor: hand;");

        addBtn.setOnAction(e -> {
            addToCart(p);
            addBtn.setText("✓ ADDED");
            addBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-background-radius: 8px; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 6px 12px;");
        });

        BorderPane bottomRow = new BorderPane();
        bottomRow.setLeft(priceBox);
        bottomRow.setRight(addBtn);

        VBox card = new VBox(7, imgBox, etaBadge, nameLbl, sizeLbl, bottomRow);
        card.setPrefWidth(214);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e2e8f0; -fx-border-radius: 12px; -fx-padding: 12px;");
        return card;
    }

    private void addToCart(ShopData.ProductItem p) {
        for (int i = 0; i < UserData.cartList.size(); i++) {
            UserData.CartItem c = UserData.cartList.get(i);
            if (c.name.equals(p.name) && c.sizeBadge.equals(p.sizeBadge)) {
                c.qty++;
                if (UserSidebarNavbar.refreshHeader != null) UserSidebarNavbar.refreshHeader.run();
                return;
            }
        }
        UserData.cartList.add(new UserData.CartItem(p.name, p.brand, p.sizeBadge, p.price, 1));
        if (UserSidebarNavbar.refreshHeader != null) UserSidebarNavbar.refreshHeader.run();
    }

    private VBox createMetricCard(String title, String icon, String iconColor, String iconBg, String value, String sub, String subColor) {
        Label mTitle = new Label(title);
        mTitle.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold;");
        Label mIcon = new Label(icon);
        mIcon.setStyle("-fx-text-fill: " + iconColor + "; -fx-font-size: 13px; -fx-font-weight: bold;");
        StackPane iconBox = new StackPane(mIcon);
        iconBox.setPrefSize(28, 28);
        iconBox.setStyle("-fx-background-color: " + iconBg + "; -fx-background-radius: 14px;");
        BorderPane top = new BorderPane();
        top.setLeft(mTitle);
        top.setRight(iconBox);

        Label mVal = new Label(value);
        mVal.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold;");
        Label mSub = new Label(sub);
        mSub.setStyle("-fx-text-fill: " + subColor + "; -fx-font-size: 11px; -fx-font-weight: bold;");

        VBox card = new VBox(6, top, mVal, mSub);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }
}
