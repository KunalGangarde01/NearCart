package com.nearcart.view.rider.Dashboard;

import com.nearcart.view.SplashPage;
import javafx.animation.FadeTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class RiderSidebarNavber {

    BorderPane root = new BorderPane();

    // Simple static actions for switching tabs and refreshing header
    public static Runnable goDashboard;
    public static Runnable goDeliveries;
    public static Runnable goRoute;
    public static Runnable goEarnings;
    public static Runnable goProfile;
    public static Runnable refreshSidebar;

    private final String activeStyle = "-fx-background-color: #eef2ff; -fx-background-radius: 8px; -fx-text-fill: #4f46e5; -fx-font-size: 12.5px; -fx-font-weight: bold; -fx-padding: 8px 12px; -fx-cursor: hand; -fx-font-family: System;";
    private final String inactiveStyle = "-fx-background-color: transparent; -fx-text-fill: #475569; -fx-font-size: 12.5px; -fx-padding: 8px 12px; -fx-cursor: hand; -fx-font-family: System;";

    public Scene getRiderShellScene(Runnable backToSplash) {

        // 1. TOP NAVBAR
        Label title = new Label("NearCart Rider Fleet");
        title.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        Label locationBadge = new Label("Pune City Operations");
        locationBadge.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 20px; -fx-font-family: System;");

        HBox leftNav = new HBox(12, title, locationBadge);
        leftNav.setAlignment(Pos.CENTER_LEFT);

        Label dutyBadge = new Label(RiderData.isOnline ? "● On Duty" : "● Offline");
        dutyBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 20px; -fx-border-color: #a7f3d0; -fx-border-radius: 20px; -fx-cursor: hand; -fx-font-family: System;");

        Label bellIcon = new Label("🔔 " + RiderData.getAvailableCount());
        bellIcon.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #ef4444; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 10px; -fx-background-radius: 20px; -fx-border-color: #e2e8f0; -fx-border-radius: 20px; -fx-cursor: hand;");
        bellIcon.setOnMouseClicked(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Rider Alerts");
            alert.setHeaderText("Live Dispatch Updates");
            alert.setContentText(
                "• Available pickup requests nearby: " + RiderData.getAvailableCount() + "\n" +
                "• Active deliveries in progress: " + RiderData.getInProgressCount() + "\n" +
                "• Today's earnings: ₹" + RiderData.todayEarnings
            );
            alert.showAndWait();
        });

        Button themeBtn = new Button("🌙");
        themeBtn.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 15px; -fx-border-color: #e2e8f0; -fx-border-radius: 15px; -fx-padding: 4px 8px; -fx-cursor: hand;");

        HBox rightNav = new HBox(10, dutyBadge, bellIcon, themeBtn);
        rightNav.setAlignment(Pos.CENTER_RIGHT);

        BorderPane navBar = new BorderPane();
        navBar.setLeft(leftNav);
        navBar.setRight(rightNav);
        navBar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-padding: 12px 24px;");

        // 2. LEFT SIDEBAR
        Label brandTitle = new Label("NearCart");
        brandTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label brandSub = new Label("RIDER PORTAL");
        brandSub.setStyle("-fx-text-fill: #6366f1; -fx-font-size: 9px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox brandMeta = new VBox(1, brandTitle, brandSub);

        Label gpsBadge = new Label("● GPS Live");
        gpsBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #10b981; -fx-font-size: 10px; -fx-font-weight: bold; -fx-padding: 3px 8px; -fx-background-radius: 12px; -fx-font-family: System;");

        BorderPane logoRow = new BorderPane();
        logoRow.setLeft(brandMeta);
        logoRow.setRight(gpsBadge);

        Label zoneTitleLbl = new Label("ACTIVE ZONE");
        zoneTitleLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px; -fx-font-weight: bold; -fx-font-family: System;");
        Label zoneValueLbl = new Label(RiderData.zoneName);
        zoneValueLbl.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-font-family: System;");
        Label vehicleLbl = new Label(RiderData.vehicleModel + " • " + RiderData.vehicleNumber);
        vehicleLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px; -fx-font-family: System;");
        VBox zoneCard = new VBox(2, zoneTitleLbl, zoneValueLbl, vehicleLbl);
        zoneCard.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 12px;");

        Button btnDashboard = new Button("⊞  Dashboard");
        btnDashboard.setMaxWidth(Double.MAX_VALUE);
        btnDashboard.setAlignment(Pos.CENTER_LEFT);
        btnDashboard.setStyle(activeStyle);

        Button btnDeliveries = new Button("🛵  Deliveries");
        btnDeliveries.setMaxWidth(Double.MAX_VALUE);
        btnDeliveries.setAlignment(Pos.CENTER_LEFT);
        btnDeliveries.setStyle(inactiveStyle);

        Button btnRoute = new Button("🗺  Route & Map");
        btnRoute.setMaxWidth(Double.MAX_VALUE);
        btnRoute.setAlignment(Pos.CENTER_LEFT);
        btnRoute.setStyle(inactiveStyle);

        Button btnEarnings = new Button("₹  Earnings");
        btnEarnings.setMaxWidth(Double.MAX_VALUE);
        btnEarnings.setAlignment(Pos.CENTER_LEFT);
        btnEarnings.setStyle(inactiveStyle);

        Button btnProfile = new Button("👤  Rider Profile");
        btnProfile.setMaxWidth(Double.MAX_VALUE);
        btnProfile.setAlignment(Pos.CENTER_LEFT);
        btnProfile.setStyle(inactiveStyle);

        btnDashboard.setOnAction(e -> {
            btnDashboard.setStyle(activeStyle);
            btnDeliveries.setStyle(inactiveStyle);
            btnRoute.setStyle(inactiveStyle);
            btnEarnings.setStyle(inactiveStyle);
            btnProfile.setStyle(inactiveStyle);

            RiderDashboard dashView = new RiderDashboard();
            root.setCenter(dashView.getRiderDashboardView());
        });

        btnDeliveries.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnDeliveries.setStyle(activeStyle);
            btnRoute.setStyle(inactiveStyle);
            btnEarnings.setStyle(inactiveStyle);
            btnProfile.setStyle(inactiveStyle);

            RiderDeliveriesPage deliveriesView = new RiderDeliveriesPage();
            root.setCenter(deliveriesView.getRiderDeliveriesView());
        });

        btnRoute.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnDeliveries.setStyle(inactiveStyle);
            btnRoute.setStyle(activeStyle);
            btnEarnings.setStyle(inactiveStyle);
            btnProfile.setStyle(inactiveStyle);

            RiderRoutePage routeView = new RiderRoutePage();
            root.setCenter(routeView.getRiderRouteView());
        });

        btnEarnings.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnDeliveries.setStyle(inactiveStyle);
            btnRoute.setStyle(inactiveStyle);
            btnEarnings.setStyle(activeStyle);
            btnProfile.setStyle(inactiveStyle);

            RiderEarningsPage earningsView = new RiderEarningsPage();
            root.setCenter(earningsView.getRiderEarningsView());
        });

        btnProfile.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnDeliveries.setStyle(inactiveStyle);
            btnRoute.setStyle(inactiveStyle);
            btnEarnings.setStyle(inactiveStyle);
            btnProfile.setStyle(activeStyle);

            RiderProfilePage profileView = new RiderProfilePage();
            root.setCenter(profileView.getRiderProfileView());
        });

        VBox navMenu = new VBox(6, btnDashboard, btnDeliveries, btnRoute, btnEarnings, btnProfile);

        StackPane menuSpacer = new StackPane();
        VBox.setVgrow(menuSpacer, Priority.ALWAYS);

        String firstLetter = RiderData.riderName.length() > 0 ? RiderData.riderName.substring(0, 1).toUpperCase() : "R";
        Label avatar = new Label(firstLetter);
        avatar.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold;");
        StackPane avatarBox = new StackPane(avatar);
        avatarBox.setPrefSize(32, 32);
        avatarBox.setStyle("-fx-background-color: #6366f1; -fx-background-radius: 16px;");

        Label uName = new Label(RiderData.riderName);
        uName.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-font-family: System;");
        Label uRole = new Label("Delivery Partner");
        uRole.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10px; -fx-font-family: System;");
        VBox uMeta = new VBox(1, uName, uRole);

        HBox userLeft = new HBox(8, avatarBox, uMeta);
        userLeft.setAlignment(Pos.CENTER_LEFT);

        Button logoutBtn = new Button("↳");
        logoutBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #94a3b8; -fx-font-size: 14px; -fx-cursor: hand;");
        logoutBtn.setOnAction(e -> {
            if (backToSplash != null) backToSplash.run();
        });

        BorderPane profileCard = new BorderPane();
        profileCard.setLeft(userLeft);
        profileCard.setRight(logoutBtn);
        profileCard.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 10px;");

        Label darkLabel = new Label("☾ Light");
        darkLabel.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        Label versionLabel = new Label("v2.4 Fleet");
        versionLabel.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");

        BorderPane footerRow = new BorderPane();
        footerRow.setLeft(darkLabel);
        footerRow.setRight(versionLabel);

        VBox sidebar = new VBox(16, logoRow, zoneCard, navMenu, menuSpacer, profileCard, footerRow);
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f1f5f9; -fx-border-width: 0 1px 0 0; -fx-padding: 20px 14px; -fx-min-width: 240px; -fx-pref-width: 240px; -fx-max-width: 240px;");

        dutyBadge.setOnMouseClicked(e -> {
            RiderData.isOnline = !RiderData.isOnline;
            if (refreshSidebar != null) {
                refreshSidebar.run();
            }
        });

        themeBtn.setOnAction(e -> {
            RiderData.isDarkMode = !RiderData.isDarkMode;
            if (RiderData.isDarkMode) {
                navBar.setStyle("-fx-background-color: #1e293b; -fx-border-color: #334155; -fx-border-width: 0 0 1px 0; -fx-padding: 12px 24px;");
                sidebar.setStyle("-fx-background-color: #1e293b; -fx-border-color: #334155; -fx-border-width: 0 1px 0 0; -fx-padding: 20px 14px; -fx-min-width: 240px; -fx-pref-width: 240px; -fx-max-width: 240px;");
                title.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
                brandTitle.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
                themeBtn.setText("☀");
                darkLabel.setText("☀ Dark");
            } else {
                navBar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-padding: 12px 24px;");
                sidebar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f1f5f9; -fx-border-width: 0 1px 0 0; -fx-padding: 20px 14px; -fx-min-width: 240px; -fx-pref-width: 240px; -fx-max-width: 240px;");
                title.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
                brandTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
                themeBtn.setText("🌙");
                darkLabel.setText("☾ Light");
            }
        });

        goDashboard = () -> btnDashboard.fire();
        goDeliveries = () -> btnDeliveries.fire();
        goRoute = () -> btnRoute.fire();
        goEarnings = () -> btnEarnings.fire();
        goProfile = () -> btnProfile.fire();
        refreshSidebar = () -> {
            zoneValueLbl.setText(RiderData.zoneName);
            vehicleLbl.setText(RiderData.vehicleModel + " • " + RiderData.vehicleNumber);
            uName.setText(RiderData.riderName);
            bellIcon.setText("🔔 " + RiderData.getAvailableCount());
            if (RiderData.isOnline) {
                dutyBadge.setText("● On Duty");
                dutyBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 20px; -fx-border-color: #a7f3d0; -fx-border-radius: 20px; -fx-cursor: hand; -fx-font-family: System;");
            } else {
                dutyBadge.setText("● Offline");
                dutyBadge.setStyle("-fx-background-color: #fef2f2; -fx-text-fill: #ef4444; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 20px; -fx-border-color: #fecaca; -fx-border-radius: 20px; -fx-cursor: hand; -fx-font-family: System;");
            }
        };

        // Smooth fade when switching tabs
        root.centerProperty().addListener((obs, oldNode, newNode) -> {
            if (newNode != null) {
                FadeTransition fade = new FadeTransition(Duration.millis(180), newNode);
                fade.setFromValue(0.4);
                fade.setToValue(1.0);
                fade.play();
            }
        });

        RiderDashboard defaultDash = new RiderDashboard();
        root.setTop(navBar);
        root.setLeft(sidebar);
        root.setCenter(defaultDash.getRiderDashboardView());

        return new Scene(root, SplashPage.screenWidth, SplashPage.screenHeight);
    }
}
