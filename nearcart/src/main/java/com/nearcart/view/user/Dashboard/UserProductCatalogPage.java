package com.nearcart.view.user.Dashboard;

import com.nearcart.config.CloudinaryConfig;
import com.nearcart.view.shopOwner.Dashboard.ShopData;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class UserProductCatalogPage {

    public ScrollPane getProductCatalogView() {
        return getProductCatalogView("All Categories");
    }

    public ScrollPane getProductCatalogView(String initialCategory) {

        Label pageHeading = new Label("Product Catalog");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Browse live products from " + ShopData.storeName);
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox titleBox = new VBox(2, pageHeading, pageSub);

        Button goCartBtn = new Button("🛒 Go to Cart (" + UserData.getCartItemCount() + ")");
        goCartBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
        goCartBtn.setOnAction(e -> {
            if (UserSidebarNavbar.goCart != null) {
                UserSidebarNavbar.goCart.run();
            }
        });

        BorderPane headerRow = new BorderPane();
        headerRow.setLeft(titleBox);
        headerRow.setRight(goCartBtn);

        TextField searchField = new TextField();
        searchField.setPromptText("Search products by name or brand...");
        searchField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 14px; -fx-font-size: 12.5px;");
        HBox.setHgrow(searchField, Priority.ALWAYS);

        ComboBox<String> catCombo = new ComboBox<>();
        catCombo.getItems().addAll("All Categories", "Grocery", "Dairy", "Snacks", "Beverages", "Household", "Personal Care", "Fruits & Veg", "Pharmacy");
        catCombo.setValue(initialCategory != null ? initialCategory : "All Categories");
        catCombo.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 4px 8px; -fx-font-size: 12.5px;");

        ComboBox<String> storeCombo = new ComboBox<>();
        storeCombo.getItems().addAll("All Stores", "Fresh Local Mart", "Green Basket Market", "Apollo Care Pharmacy", "Daily Needs Superstore");
        storeCombo.setValue("All Stores");
        storeCombo.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 4px 8px; -fx-font-size: 12.5px;");

        HBox filterRow = new HBox(12, searchField, storeCombo, catCombo);

        FlowPane productsGrid = new FlowPane();
        productsGrid.setHgap(16);
        productsGrid.setVgap(16);

        loadProducts(productsGrid, searchField, storeCombo, catCombo, goCartBtn);

        searchField.textProperty().addListener((obs, o, n) -> loadProducts(productsGrid, searchField, storeCombo, catCombo, goCartBtn));
        storeCombo.setOnAction(e -> loadProducts(productsGrid, searchField, storeCombo, catCombo, goCartBtn));
        catCombo.setOnAction(e -> loadProducts(productsGrid, searchField, storeCombo, catCombo, goCartBtn));

        VBox mainContent = new VBox(18, headerRow, filterRow, productsGrid);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private void loadProducts(FlowPane productsGrid, TextField searchField, ComboBox<String> storeCombo, ComboBox<String> catCombo, Button goCartBtn) {
        productsGrid.getChildren().clear();
        String q = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase();
        String store = storeCombo.getValue();
        String cat = catCombo.getValue();
        int shown = 0;

        for (int i = 0; i < ShopData.productList.size(); i++) {
            ShopData.ProductItem p = ShopData.productList.get(i);
            boolean matchQ = q.isEmpty() || p.name.toLowerCase().contains(q) || p.brand.toLowerCase().contains(q);
            boolean matchStore = store.equals("All Stores") || (p.storeName != null && p.storeName.equalsIgnoreCase(store));
            boolean matchC = cat.equals("All Categories") || p.category.equalsIgnoreCase(cat);

            if (matchQ && matchStore && matchC) {
                productsGrid.getChildren().add(createBlinkitProductCard(p, goCartBtn));
                shown++;
            }
        }

        if (shown == 0) {
            Label emptyLbl = new Label("No products available right now.");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 36px;");
            productsGrid.getChildren().add(emptyLbl);
        }
    }

    private VBox createBlinkitProductCard(ShopData.ProductItem p, Button goCartBtn) {
        StackPane imgBox = new StackPane();
        imgBox.setPrefSize(195, 130);
        imgBox.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 10px;");
        if (p.imageUrl != null && !p.imageUrl.isEmpty()) {
            ImageView imgView = new ImageView(CloudinaryConfig.getFastImage(p.imageUrl, 170, 120));
            imgBox.getChildren().add(imgView);
        } else {
            Label fallback = new Label("📦");
            fallback.setStyle("-fx-font-size: 38px;");
            imgBox.getChildren().add(fallback);
        }

        Label etaBadge = new Label("⏱ 15 MINS  •  " + p.category.toUpperCase());
        etaBadge.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #334155; -fx-font-size: 9.5px; -fx-font-weight: bold; -fx-padding: 2px 6px; -fx-background-radius: 4px;");

        Label nameLbl = new Label(p.name);
        nameLbl.setWrapText(true);
        nameLbl.setPrefHeight(34);
        nameLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13.5px; -fx-font-weight: bold;");

        Label brandSizeLbl = new Label(p.storeName + " • " + p.sizeBadge + " " + p.variant);
        brandSizeLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");

        Label priceLbl = new Label("₹" + p.price);
        priceLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");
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
            boolean found = false;
            for (int i = 0; i < UserData.cartList.size(); i++) {
                UserData.CartItem c = UserData.cartList.get(i);
                if (c.name.equals(p.name) && c.sizeBadge.equals(p.sizeBadge)) {
                    c.qty++;
                    found = true;
                    break;
                }
            }
            if (!found) {
                UserData.cartList.add(new UserData.CartItem(p.name, p.brand, p.sizeBadge, p.price, 1));
            }
            goCartBtn.setText("🛒 Go to Cart (" + UserData.getCartItemCount() + ")");
            if (UserSidebarNavbar.refreshHeader != null) {
                UserSidebarNavbar.refreshHeader.run();
            }
            addBtn.setText("✓ ADDED");
            addBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-background-radius: 8px; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 6px 12px;");
        });

        BorderPane bottomRow = new BorderPane();
        bottomRow.setLeft(priceBox);
        bottomRow.setRight(addBtn);

        VBox card = new VBox(7, imgBox, etaBadge, nameLbl, brandSizeLbl, bottomRow);
        card.setPrefWidth(220);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e2e8f0; -fx-border-radius: 12px; -fx-padding: 12px;");
        return card;
    }
}
