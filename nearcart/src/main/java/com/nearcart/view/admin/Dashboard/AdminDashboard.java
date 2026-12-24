package com.nearcart.view.admin.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class AdminDashboard {

    public ScrollPane getAdminDashboardView() {

        int pendingCount = AdminData.getPendingApprovalsCount();
        int catalogCount = AdminData.masterCatalogList.size();
        int usersCount = AdminData.userList.size();
        int ordersCount = AdminData.orderList.size();
        int disputesCount = AdminData.getOpenDisputesCount();

        // 1. PAGE HEADER
        Label title = new Label("Platform Overview & Metrics");
        title.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label subTitle = new Label("NearCart Marketplace Operations • " + AdminData.cityHub);
        subTitle.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox headingText = new VBox(2, title, subTitle);

        Button catalogBtn = new Button("📦 Manage Item Catalog (" + catalogCount + ")");
        catalogBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        catalogBtn.setOnAction(e -> {
            if (AdminSideNavBar.goCatalog != null) {
                AdminSideNavBar.goCatalog.run();
            }
        });

        Button pendingButton = new Button("☑ Pending Approvals (" + pendingCount + ")");
        pendingButton.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        pendingButton.setOnAction(e -> {
            if (AdminSideNavBar.goApprovals != null) {
                AdminSideNavBar.goApprovals.run();
            }
        });

        HBox actionBtns = new HBox(10, catalogBtn, pendingButton);
        actionBtns.setAlignment(Pos.CENTER_RIGHT);

        BorderPane heading = new BorderPane();
        heading.setLeft(headingText);
        heading.setRight(actionBtns);

        // 2. PLATFORM STATUS BAR
        Label statusTitle = new Label("PLATFORM STATUS:");
        statusTitle.setStyle("-fx-font-size: 10.5px; -fx-font-weight: bold; -fx-text-fill: #64748b;");

        Label apiStatus = new Label("● API: Healthy");
        apiStatus.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-background-radius: 20px; -fx-padding: 5px 12px; -fx-font-size: 11px; -fx-font-weight: bold;");

        Label catalogStatus = new Label("● " + catalogCount + " Master Catalog Items");
        catalogStatus.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 20px; -fx-padding: 5px 12px; -fx-font-size: 11px; -fx-font-weight: bold;");

        Label kycStatus = new Label("● " + pendingCount + " KYC Pending");
        kycStatus.setStyle("-fx-background-color: #fffbeb; -fx-text-fill: #d97706; -fx-background-radius: 20px; -fx-padding: 5px 12px; -fx-font-size: 11px; -fx-font-weight: bold;");

        Label disputeStatus = new Label("● " + disputesCount + " Open Disputes");
        disputeStatus.setStyle("-fx-background-color: #fef2f2; -fx-text-fill: #dc2626; -fx-background-radius: 20px; -fx-padding: 5px 12px; -fx-font-size: 11px; -fx-font-weight: bold;");

        HBox statusBar = new HBox(12, statusTitle, apiStatus, catalogStatus, kycStatus, disputeStatus);
        statusBar.setAlignment(Pos.CENTER_LEFT);
        statusBar.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 12px 16px;");

        // 3. METRIC CARDS ROW (4 Cards — real counts, no dummy data)
        VBox m1Card = createMetricCard("MASTER CATALOG ITEMS", "📦", "#4f46e5", "#eef2ff", String.valueOf(catalogCount), "Shared with shop owners", "#4f46e5");
        VBox m2Card = createMetricCard("TOTAL ORDERS", "📄", "#059669", "#ecfdf5", String.valueOf(ordersCount), "Live platform orders", "#10b981");
        VBox m3Card = createMetricCard("REGISTERED USERS", "👥", "#2563eb", "#eff6ff", String.valueOf(usersCount), "Customers, shops & riders", "#3b82f6");
        VBox m4Card = createMetricCard("PENDING APPROVALS", "☑", "#d97706", "#fffbeb", String.valueOf(pendingCount), "Awaiting admin review", "#f59e0b");

        HBox metricCardsRow = new HBox(16, m1Card, m2Card, m3Card, m4Card);

        // 4. BOTTOM ROW: MASTER CATALOG PREVIEW + QUICK ACTIONS
        Label catTitle = new Label("Master Item Catalog (For Shop Owners)");
        catTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label catSub = new Label("Products added here can be quickly selected by shop owners");
        catSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");
        VBox catHead = new VBox(2, catTitle, catSub);

        Button openCatalogBtn = new Button("Open Catalog →");
        openCatalogBtn.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 10px; -fx-background-radius: 6px; -fx-cursor: hand;");
        openCatalogBtn.setOnAction(e -> {
            if (AdminSideNavBar.goCatalog != null) {
                AdminSideNavBar.goCatalog.run();
            }
        });

        BorderPane catTop = new BorderPane();
        catTop.setLeft(catHead);
        catTop.setRight(openCatalogBtn);

        VBox catListBox = new VBox(8);
        if (AdminData.masterCatalogList.isEmpty()) {
            Label emptyCat = new Label("No master items added yet. Click 'Open Catalog →' to add products for shops.");
            emptyCat.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-padding: 20px 0;");
            catListBox.getChildren().add(emptyCat);
        } else {
            int limit = Math.min(5, AdminData.masterCatalogList.size());
            for (int i = 0; i < limit; i++) {
                AdminData.MasterItem item = AdminData.masterCatalogList.get(i);
                Label itemLbl = new Label(item.name + " (" + item.brand + " • " + item.sizeBadge + ")");
                itemLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");
                Label priceLbl = new Label(item.category + "  •  ₹" + item.price);
                priceLbl.setStyle("-fx-text-fill: #059669; -fx-font-size: 11.5px; -fx-font-weight: bold;");
                BorderPane row = new BorderPane();
                row.setLeft(itemLbl);
                row.setRight(priceLbl);
                row.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-padding: 8px 12px;");
                catListBox.getChildren().add(row);
            }
        }

        VBox catalogCard = new VBox(12, catTop, catListBox);
        catalogCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(catalogCard, Priority.ALWAYS);

        // Right Column: Quick Admin Actions
        Label actTitle = new Label("Admin Action Center");
        actTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label actSub = new Label("Jump to key platform tasks");
        actSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");
        VBox actHead = new VBox(2, actTitle, actSub);

        Button act1 = createQuickActionBtn("+ Add Items to Master Catalog", () -> {
            if (AdminSideNavBar.goCatalog != null) AdminSideNavBar.goCatalog.run();
        });
        Button act2 = createQuickActionBtn("Review KYC Approvals (" + pendingCount + ")", () -> {
            if (AdminSideNavBar.goApprovals != null) AdminSideNavBar.goApprovals.run();
        });
        Button act3 = createQuickActionBtn("View Open Disputes (" + disputesCount + ")", () -> {
            if (AdminSideNavBar.goDisputes != null) AdminSideNavBar.goDisputes.run();
        });

        VBox actionCard = new VBox(10, actHead, act1, act2, act3);
        actionCard.setPrefWidth(340);
        actionCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");

        HBox bottomRow = new HBox(16, catalogCard, actionCard);

        VBox mainContent = new VBox(20, heading, statusBar, metricCardsRow, bottomRow);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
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

    private Button createQuickActionBtn(String text, Runnable action) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 10px 12px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand;");
        btn.setOnAction(e -> action.run());
        return btn;
    }
}
