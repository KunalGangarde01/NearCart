package com.nearcart.view.user.Dashboard;

import com.nearcart.controller.shopOwner.ShopController;
import com.nearcart.controller.user.UserController;
import com.nearcart.view.SplashPage;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class UserSidebarNavbar {

    BorderPane root = new BorderPane();

    // Simple static hooks so child pages can switch tabs or refresh cart/address
    public static Runnable goDashboard;
    public static Runnable goExplore;
    public static Runnable goCatalog;
    public static Runnable goDeals;
    public static Runnable goPrescription;
    public static Runnable goDaily;
    public static Runnable goCart;
    public static Runnable goOrders;
    public static Runnable goZones;
    public static Runnable goProfile;
    public static Runnable goNotifications;
    public static Runnable refreshHeader;

    private final String activeStyle = "-fx-background-color: #eef2ff; -fx-background-radius: 8px; -fx-text-fill: #4f46e5; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 12px; -fx-cursor: hand; -fx-font-family: System;";
    private final String inactiveStyle = "-fx-background-color: transparent; -fx-text-fill: #475569; -fx-font-size: 12px; -fx-padding: 7px 12px; -fx-cursor: hand; -fx-font-family: System;";

    public Scene getUserShellScene(String email, Runnable backToLogin) {

        if (email != null && !email.trim().isEmpty()) {
            UserData.customerEmail = email.trim();
            int atIndex = email.indexOf("@");
            if (atIndex > 0) {
                String raw = email.substring(0, atIndex);
                UserData.customerName = raw.substring(0, 1).toUpperCase() + raw.substring(1);
            }
        }

        // 1. TOP NAVBAR
        Label title = new Label("NearCart Customer Storefront");
        title.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        Label locationBadge = new Label("India Operations");
        locationBadge.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 20px; -fx-font-family: System;");

        HBox leftNav = new HBox(12, title, locationBadge);
        leftNav.setAlignment(Pos.CENTER_LEFT);

        Button cartTopBtn = new Button("🛒 Cart (" + UserData.getCartItemCount() + ")");
        cartTopBtn.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 20px; -fx-border-color: #c7d2fe; -fx-border-radius: 20px; -fx-cursor: hand;");

        Label bellIcon = new Label("🔔 " + UserData.orderList.size());
        bellIcon.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #ef4444; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 10px; -fx-background-radius: 20px; -fx-border-color: #e2e8f0; -fx-border-radius: 20px; -fx-cursor: hand;");

        Button themeBtn = new Button("🌙");
        themeBtn.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 15px; -fx-border-color: #e2e8f0; -fx-border-radius: 15px; -fx-padding: 4px 8px; -fx-cursor: hand;");

        HBox rightNav = new HBox(10, cartTopBtn, bellIcon, themeBtn);
        rightNav.setAlignment(Pos.CENTER_RIGHT);

        BorderPane navBar = new BorderPane();
        navBar.setLeft(leftNav);
        navBar.setRight(rightNav);
        navBar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-padding: 12px 24px;");

        // 2. LEFT SIDEBAR
        Label brandTitle = new Label("NearCart");
        brandTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label brandSub = new Label("HYPERLOCAL • INDIA");
        brandSub.setStyle("-fx-text-fill: #6366f1; -fx-font-size: 9px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox brandMeta = new VBox(1, brandTitle, brandSub);

        Label deliveryPill = new Label("● 15m");
        deliveryPill.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #10b981; -fx-font-size: 10px; -fx-font-weight: bold; -fx-padding: 3px 8px; -fx-background-radius: 12px;");

        BorderPane logoRow = new BorderPane();
        logoRow.setLeft(brandMeta);
        logoRow.setRight(deliveryPill);

        Label deliverTitle = new Label("DELIVER TO");
        deliverTitle.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px; -fx-font-weight: bold;");
        Label deliverAddress = new Label("📍 " + UserData.deliveryAddress);
        deliverAddress.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 11.5px; -fx-font-weight: bold;");
        VBox addressCard = new VBox(2, deliverTitle, deliverAddress);
        addressCard.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 12px; -fx-cursor: hand;");

        Button btnHome = createNavBtn("⊞  Home", true);
        Button btnExplore = createNavBtn("🏪  Explore Stores", false);
        Button btnCatalog = createNavBtn("📦  Product Catalog", false);
        Button btnDeals = createNavBtn("🏷  Deals & Offers", false);
        Button btnPrescription = createNavBtn("📄  Upload Prescription", false);
        Button btnDaily = createNavBtn("☀  Daily Auto-Booking", false);
        Button btnCart = createNavBtn("🛒  My Cart", false);
        Button btnOrders = createNavBtn("🛍  My Orders", false);
        Button btnZones = createNavBtn("📍  Delivery Zones", false);
        Button btnProfile = createNavBtn("👤  Profile & Settings", false);
        Button btnNotifications = createNavBtn("🔔  Notifications", false);

        Button[] allNavBtns = {
            btnHome, btnExplore, btnCatalog, btnDeals, btnPrescription,
            btnDaily, btnCart, btnOrders, btnZones, btnProfile, btnNotifications
        };

        btnHome.setOnAction(e -> {
            setActiveButton(btnHome, allNavBtns);
            root.setCenter(new UserDashboard().getUserDashboardView(UserData.customerName));
        });

        btnExplore.setOnAction(e -> {
            setActiveButton(btnExplore, allNavBtns);
            root.setCenter(wrapVBoxInScroll(new UserExploreStoresPage().getExploreStoresView()));
        });

        btnCatalog.setOnAction(e -> {
            setActiveButton(btnCatalog, allNavBtns);
            root.setCenter(new UserProductCatalogPage().getProductCatalogView());
        });

        btnDeals.setOnAction(e -> {
            setActiveButton(btnDeals, allNavBtns);
            root.setCenter(new UserDealsPage().getDealsView());
        });

        btnPrescription.setOnAction(e -> {
            setActiveButton(btnPrescription, allNavBtns);
            root.setCenter(wrapVBoxInScroll(new UserPrescriptionPage().getPrescriptionView()));
        });

        btnDaily.setOnAction(e -> {
            setActiveButton(btnDaily, allNavBtns);
            root.setCenter(wrapVBoxInScroll(new UserDailyBookingPage().getDailyBookingView()));
        });

        btnCart.setOnAction(e -> {
            setActiveButton(btnCart, allNavBtns);
            root.setCenter(new UserCartPage().getCartView());
        });

        btnOrders.setOnAction(e -> {
            setActiveButton(btnOrders, allNavBtns);
            root.setCenter(new UserOrdersPage().getOrdersView());
        });

        btnZones.setOnAction(e -> {
            setActiveButton(btnZones, allNavBtns);
            root.setCenter(wrapVBoxInScroll(new UserDeliveryZonesPage().getDeliveryZonesView()));
        });

        btnProfile.setOnAction(e -> {
            setActiveButton(btnProfile, allNavBtns);
            root.setCenter(new UserProfilePage().getProfileView());
        });

        btnNotifications.setOnAction(e -> {
            setActiveButton(btnNotifications, allNavBtns);
            root.setCenter(wrapVBoxInScroll(new UserNotificationsPage().getNotificationsView()));
        });

        addressCard.setOnMouseClicked(e -> btnZones.fire());
        cartTopBtn.setOnAction(e -> btnCart.fire());
        bellIcon.setOnMouseClicked(e -> btnNotifications.fire());

        VBox navMenu = new VBox(3,
                btnHome, btnExplore, btnCatalog, btnDeals, btnPrescription,
                btnDaily, btnCart, btnOrders, btnZones, btnProfile, btnNotifications
        );

        StackPane menuSpacer = new StackPane();
        VBox.setVgrow(menuSpacer, Priority.ALWAYS);

        String firstLetter = UserData.customerName.length() > 0 ? UserData.customerName.substring(0, 1).toUpperCase() : "C";
        Label avatar = new Label(firstLetter);
        avatar.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold;");
        StackPane avatarBox = new StackPane(avatar);
        avatarBox.setPrefSize(32, 32);
        avatarBox.setStyle("-fx-background-color: #6366f1; -fx-background-radius: 16px;");

        Label uName = new Label(UserData.customerName);
        uName.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold;");
        Label uRole = new Label("Customer");
        uRole.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10px;");
        VBox uMeta = new VBox(1, uName, uRole);

        HBox userLeft = new HBox(8, avatarBox, uMeta);
        userLeft.setAlignment(Pos.CENTER_LEFT);

        Button logoutBtn = new Button("↳");
        logoutBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #94a3b8; -fx-font-size: 14px; -fx-cursor: hand;");
        logoutBtn.setOnAction(e -> {
            if (backToLogin != null) backToLogin.run();
        });

        BorderPane profileCard = new BorderPane();
        profileCard.setLeft(userLeft);
        profileCard.setRight(logoutBtn);
        profileCard.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 10px;");

        Label darkLabel = new Label("☾ Light");
        darkLabel.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");
        Label versionLabel = new Label("v2.4 India");
        versionLabel.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");

        BorderPane footerRow = new BorderPane();
        footerRow.setLeft(darkLabel);
        footerRow.setRight(versionLabel);

        VBox sidebar = new VBox(12, logoRow, addressCard, navMenu, menuSpacer, profileCard, footerRow);
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f1f5f9; -fx-border-width: 0 1px 0 0; -fx-padding: 16px 14px; -fx-min-width: 240px; -fx-pref-width: 240px; -fx-max-width: 240px;");

        themeBtn.setOnAction(e -> {
            UserData.isDarkMode = !UserData.isDarkMode;
            com.nearcart.config.ThemeHelper.applyTheme(root, UserData.isDarkMode);
            if (UserData.isDarkMode) {
                themeBtn.setText("☀");
                darkLabel.setText("☀ Dark");
            } else {
                themeBtn.setText("🌙");
                darkLabel.setText("☾ Light");
            }
        });

        goDashboard = () -> btnHome.fire();
        goExplore = () -> btnExplore.fire();
        goCatalog = () -> btnCatalog.fire();
        goDeals = () -> btnDeals.fire();
        goPrescription = () -> btnPrescription.fire();
        goDaily = () -> btnDaily.fire();
        goCart = () -> btnCart.fire();
        goOrders = () -> btnOrders.fire();
        goZones = () -> btnZones.fire();
        goProfile = () -> btnProfile.fire();
        goNotifications = () -> btnNotifications.fire();
        refreshHeader = () -> {
            cartTopBtn.setText("🛒 Cart (" + UserData.getCartItemCount() + ")");
            bellIcon.setText("🔔 " + UserData.orderList.size());
            deliverAddress.setText("📍 " + UserData.deliveryAddress);
            uName.setText(UserData.customerName);
        };

        // Smooth fade when switching tabs + keep dark mode applied
        root.centerProperty().addListener((obs, oldNode, newNode) -> {
            if (newNode != null) {
                if (UserData.isDarkMode) {
                    com.nearcart.config.ThemeHelper.applyTheme(newNode, true);
                }
                FadeTransition fade = new FadeTransition(Duration.millis(120), newNode);
                fade.setFromValue(0.65);
                fade.setToValue(1.0);
                fade.play();
            }
        });

        root.setTop(navBar);
        root.setLeft(sidebar);
        root.setCenter(new UserDashboard().getUserDashboardView(UserData.customerName));
        if (UserData.isDarkMode) {
            themeBtn.setText("☀");
            darkLabel.setText("☀ Dark");
            com.nearcart.config.ThemeHelper.applyTheme(root, true);
        }

        new Thread(() -> {
            new ShopController().loadProducts();
            new UserController().loadOrders(UserData.customerEmail);
            Platform.runLater(() -> {
                if (refreshHeader != null) refreshHeader.run();
                if (goDashboard != null) goDashboard.run();
            });
        }).start();

        return new Scene(root, SplashPage.screenWidth, SplashPage.screenHeight);
    }

    private Button createNavBtn(String text, boolean isActive) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle(isActive ? activeStyle : inactiveStyle);
        return btn;
    }

    private void setActiveButton(Button activeBtn, Button[] allBtns) {
        for (int i = 0; i < allBtns.length; i++) {
            allBtns[i].setStyle(allBtns[i] == activeBtn ? activeStyle : inactiveStyle);
        }
    }

    private ScrollPane wrapVBoxInScroll(VBox pageBox) {
        pageBox.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");
        ScrollPane scroll = new ScrollPane(pageBox);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }
}
