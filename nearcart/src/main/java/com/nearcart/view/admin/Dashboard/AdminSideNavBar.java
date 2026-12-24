package com.nearcart.view.admin.Dashboard;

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

public class AdminSideNavBar {

    BorderPane root = new BorderPane();

    // Simple static hooks for cross-page navigation and header refresh
    public static Runnable goDashboard;
    public static Runnable goApprovals;
    public static Runnable goCatalog;
    public static Runnable goDisputes;
    public static Runnable refreshSidebar;

    private final String activeStyle = "-fx-background-color: #eef2ff; -fx-background-radius: 8px; -fx-text-fill: #4f46e5; -fx-font-size: 12.5px; -fx-font-weight: bold; -fx-padding: 8px 12px; -fx-cursor: hand; -fx-font-family: System;";
    private final String inactiveStyle = "-fx-background-color: transparent; -fx-text-fill: #475569; -fx-font-size: 12.5px; -fx-padding: 8px 12px; -fx-cursor: hand; -fx-font-family: System;";

    public Scene getSideBar(Runnable backToSplash) {

        // 1. TOP NAVBAR
        Label title = new Label("NearCart Admin Management");
        title.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        Label locationBadge = new Label(AdminData.cityHub);
        locationBadge.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 20px; -fx-font-family: System;");

        HBox leftNav = new HBox(12, title, locationBadge);
        leftNav.setAlignment(Pos.CENTER_LEFT);

        Label telemetryBadge = new Label(AdminData.maintenanceMode ? "⚠ Maintenance Mode" : "⚡ Telemetry Active");
        telemetryBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 20px; -fx-border-color: #a7f3d0; -fx-border-radius: 20px; -fx-font-family: System;");

        int alertCount = AdminData.getPendingApprovalsCount() + AdminData.getOpenDisputesCount();
        Label bellIcon = new Label("🔔 " + alertCount);
        bellIcon.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #ef4444; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 10px; -fx-background-radius: 20px; -fx-border-color: #e2e8f0; -fx-border-radius: 20px; -fx-cursor: hand;");
        bellIcon.setOnMouseClicked(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Admin Notifications");
            alert.setHeaderText("Platform Alerts");
            alert.setContentText(
                "• Pending KYC approvals: " + AdminData.getPendingApprovalsCount() + "\n" +
                "• Open disputes: " + AdminData.getOpenDisputesCount() + "\n" +
                "• Master catalog items: " + AdminData.masterCatalogList.size()
            );
            alert.showAndWait();
        });

        Button themeBtn = new Button("🌙");
        themeBtn.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 15px; -fx-border-color: #e2e8f0; -fx-border-radius: 15px; -fx-padding: 4px 8px; -fx-cursor: hand;");

        HBox rightNav = new HBox(10, telemetryBadge, bellIcon, themeBtn);
        rightNav.setAlignment(Pos.CENTER_RIGHT);

        BorderPane navBar = new BorderPane();
        navBar.setLeft(leftNav);
        navBar.setRight(rightNav);
        navBar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-padding: 12px 24px;");

        // 2. LEFT SIDEBAR
        Label brandTitle = new Label("NearCart");
        brandTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label brandSub = new Label("ADMIN PORTAL");
        brandSub.setStyle("-fx-text-fill: #6366f1; -fx-font-size: 9px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox brandMeta = new VBox(1, brandTitle, brandSub);

        Label activeBadge = new Label("● Active");
        activeBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #10b981; -fx-font-size: 10px; -fx-font-weight: bold; -fx-padding: 3px 8px; -fx-background-radius: 12px; -fx-font-family: System;");

        BorderPane logoRow = new BorderPane();
        logoRow.setLeft(brandMeta);
        logoRow.setRight(activeBadge);

        Label healthTitle = new Label("SYSTEM HEALTH");
        healthTitle.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px; -fx-font-weight: bold; -fx-font-family: System;");
        Label uptimeLbl = new Label("Pune Hub • 99.9% Uptime");
        uptimeLbl.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox healthCard = new VBox(2, healthTitle, uptimeLbl);
        healthCard.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 12px;");

        Button btnDashboard = new Button("⊞  Dashboard");
        btnDashboard.setMaxWidth(Double.MAX_VALUE);
        btnDashboard.setAlignment(Pos.CENTER_LEFT);
        btnDashboard.setStyle(activeStyle);

        Button btnCatalog = new Button("📦  Item Catalog");
        btnCatalog.setMaxWidth(Double.MAX_VALUE);
        btnCatalog.setAlignment(Pos.CENTER_LEFT);
        btnCatalog.setStyle(inactiveStyle);

        Button btnApprovals = new Button("☑  Approvals");
        btnApprovals.setMaxWidth(Double.MAX_VALUE);
        btnApprovals.setAlignment(Pos.CENTER_LEFT);
        btnApprovals.setStyle(inactiveStyle);

        Button btnUsers = new Button("👥  Users");
        btnUsers.setMaxWidth(Double.MAX_VALUE);
        btnUsers.setAlignment(Pos.CENTER_LEFT);
        btnUsers.setStyle(inactiveStyle);

        Button btnOrders = new Button("📄  Orders");
        btnOrders.setMaxWidth(Double.MAX_VALUE);
        btnOrders.setAlignment(Pos.CENTER_LEFT);
        btnOrders.setStyle(inactiveStyle);

        Button btnDisputes = new Button("⚠  Disputes");
        btnDisputes.setMaxWidth(Double.MAX_VALUE);
        btnDisputes.setAlignment(Pos.CENTER_LEFT);
        btnDisputes.setStyle(inactiveStyle);

        Button btnSettings = new Button("⚙  Settings");
        btnSettings.setMaxWidth(Double.MAX_VALUE);
        btnSettings.setAlignment(Pos.CENTER_LEFT);
        btnSettings.setStyle(inactiveStyle);

        btnDashboard.setOnAction(e -> {
            btnDashboard.setStyle(activeStyle);
            btnCatalog.setStyle(inactiveStyle);
            btnApprovals.setStyle(inactiveStyle);
            btnUsers.setStyle(inactiveStyle);
            btnOrders.setStyle(inactiveStyle);
            btnDisputes.setStyle(inactiveStyle);
            btnSettings.setStyle(inactiveStyle);

            AdminDashboard dashboard = new AdminDashboard();
            root.setCenter(dashboard.getAdminDashboardView());
        });

        btnCatalog.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnCatalog.setStyle(activeStyle);
            btnApprovals.setStyle(inactiveStyle);
            btnUsers.setStyle(inactiveStyle);
            btnOrders.setStyle(inactiveStyle);
            btnDisputes.setStyle(inactiveStyle);
            btnSettings.setStyle(inactiveStyle);

            AdminCategories catalog = new AdminCategories();
            root.setCenter(catalog.getCategoriesView());
        });

        btnApprovals.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnCatalog.setStyle(inactiveStyle);
            btnApprovals.setStyle(activeStyle);
            btnUsers.setStyle(inactiveStyle);
            btnOrders.setStyle(inactiveStyle);
            btnDisputes.setStyle(inactiveStyle);
            btnSettings.setStyle(inactiveStyle);

            AdminApproval approval = new AdminApproval();
            root.setCenter(approval.getApprovalView());
        });

        btnUsers.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnCatalog.setStyle(inactiveStyle);
            btnApprovals.setStyle(inactiveStyle);
            btnUsers.setStyle(activeStyle);
            btnOrders.setStyle(inactiveStyle);
            btnDisputes.setStyle(inactiveStyle);
            btnSettings.setStyle(inactiveStyle);

            UsersPage users = new UsersPage();
            root.setCenter(users.getUserPageView());
        });

        btnOrders.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnCatalog.setStyle(inactiveStyle);
            btnApprovals.setStyle(inactiveStyle);
            btnUsers.setStyle(inactiveStyle);
            btnOrders.setStyle(activeStyle);
            btnDisputes.setStyle(inactiveStyle);
            btnSettings.setStyle(inactiveStyle);

            AdminOrder orders = new AdminOrder();
            root.setCenter(orders.getAdminOrderView());
        });

        btnDisputes.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnCatalog.setStyle(inactiveStyle);
            btnApprovals.setStyle(inactiveStyle);
            btnUsers.setStyle(inactiveStyle);
            btnOrders.setStyle(inactiveStyle);
            btnDisputes.setStyle(activeStyle);
            btnSettings.setStyle(inactiveStyle);

            AdminDispute disputes = new AdminDispute();
            root.setCenter(disputes.getDisputeView());
        });

        btnSettings.setOnAction(e -> {
            btnDashboard.setStyle(inactiveStyle);
            btnCatalog.setStyle(inactiveStyle);
            btnApprovals.setStyle(inactiveStyle);
            btnUsers.setStyle(inactiveStyle);
            btnOrders.setStyle(inactiveStyle);
            btnDisputes.setStyle(inactiveStyle);
            btnSettings.setStyle(activeStyle);

            AdminSetting settings = new AdminSetting();
            root.setCenter(settings.getSettingView());
        });

        VBox navMenu = new VBox(6, btnDashboard, btnCatalog, btnApprovals, btnUsers, btnOrders, btnDisputes, btnSettings);

        StackPane menuSpacer = new StackPane();
        VBox.setVgrow(menuSpacer, Priority.ALWAYS);

        Label avatar = new Label("A");
        avatar.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold;");
        StackPane avatarBox = new StackPane(avatar);
        avatarBox.setPrefSize(32, 32);
        avatarBox.setStyle("-fx-background-color: #6366f1; -fx-background-radius: 16px;");

        Label uName = new Label(AdminData.adminName);
        uName.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-font-family: System;");
        Label uRole = new Label("Super Admin");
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
        Label versionLabel = new Label("v2.4 Admin");
        versionLabel.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");

        BorderPane footerRow = new BorderPane();
        footerRow.setLeft(darkLabel);
        footerRow.setRight(versionLabel);

        VBox sidebar = new VBox(16, logoRow, healthCard, navMenu, menuSpacer, profileCard, footerRow);
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f1f5f9; -fx-border-width: 0 1px 0 0; -fx-padding: 20px 14px; -fx-min-width: 240px; -fx-pref-width: 240px; -fx-max-width: 240px;");

        themeBtn.setOnAction(e -> {
            AdminData.isDarkMode = !AdminData.isDarkMode;
            if (AdminData.isDarkMode) {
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
        goCatalog = () -> btnCatalog.fire();
        goApprovals = () -> btnApprovals.fire();
        goDisputes = () -> btnDisputes.fire();
        refreshSidebar = () -> {
            locationBadge.setText(AdminData.cityHub);
            int totalAlerts = AdminData.getPendingApprovalsCount() + AdminData.getOpenDisputesCount();
            bellIcon.setText("🔔 " + totalAlerts);
            if (AdminData.maintenanceMode) {
                telemetryBadge.setText("⚠ Maintenance Mode");
                telemetryBadge.setStyle("-fx-background-color: #fffbeb; -fx-text-fill: #d97706; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 20px; -fx-border-color: #fde68a; -fx-border-radius: 20px; -fx-font-family: System;");
            } else {
                telemetryBadge.setText("⚡ Telemetry Active");
                telemetryBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 20px; -fx-border-color: #a7f3d0; -fx-border-radius: 20px; -fx-font-family: System;");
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

        AdminDashboard dashboard = new AdminDashboard();
        root.setTop(navBar);
        root.setLeft(sidebar);
        root.setCenter(dashboard.getAdminDashboardView());

        return new Scene(root, SplashPage.screenWidth, SplashPage.screenHeight);
    }
}
