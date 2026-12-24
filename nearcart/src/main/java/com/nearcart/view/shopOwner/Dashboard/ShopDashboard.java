package com.nearcart.view.shopOwner.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ShopDashboard {

    public ScrollPane getShopDashboardView() {

        int newOrderCount = ShopData.getOrderCountByStatus("New");
        int acceptedCount = ShopData.getOrderCountByStatus("Accepted");
        int preparingCount = ShopData.getOrderCountByStatus("Preparing");
        int readyCount = ShopData.getOrderCountByStatus("Out for Delivery");
        int lowStockCount = ShopData.getLowStockCount();
        int totalOrdersCount = ShopData.orderList.size();
        int totalGrossSales = 0;
        for (int i = 0; i < ShopData.orderList.size(); i++) {
            totalGrossSales += ShopData.orderList.get(i).totalAmount;
        }

        Label pageHeading = new Label("Store Manager Dashboard");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSubHeading = new Label(ShopData.storeName + " • " + ShopData.branchName);
        pageSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox dashTitleBox = new VBox(2, pageHeading, pageSubHeading);

        Button incomingBtn = new Button("📥 Incoming Orders (" + newOrderCount + ")");
        incomingBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        incomingBtn.setOnAction(e -> {
            if (ShopSidebarNavbar.goOrders != null) {
                ShopSidebarNavbar.goOrders.run();
            }
        });

        Button manageBtn = new Button("📦 Manage Catalog");
        manageBtn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        manageBtn.setOnAction(e -> {
            if (ShopSidebarNavbar.goProducts != null) {
                ShopSidebarNavbar.goProducts.run();
            }
        });

        HBox dashActionBtns = new HBox(10, incomingBtn, manageBtn);
        dashActionBtns.setAlignment(Pos.CENTER_RIGHT);

        BorderPane dashHeader = new BorderPane();
        dashHeader.setLeft(dashTitleBox);
        dashHeader.setRight(dashActionBtns);

        // Metric 1: Gross Sales
        Label m1Title = new Label("TODAY'S GROSS SALES");
        m1Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label m1Icon = new Label("₹");
        m1Icon.setStyle("-fx-text-fill: #059669; -fx-font-size: 13px; -fx-font-weight: bold;");
        StackPane m1IconBox = new StackPane(m1Icon);
        m1IconBox.setPrefSize(28, 28);
        m1IconBox.setStyle("-fx-background-color: #ecfdf5; -fx-background-radius: 14px;");
        BorderPane m1Top = new BorderPane();
        m1Top.setLeft(m1Title);
        m1Top.setRight(m1IconBox);

        Label m1Val = new Label("₹" + totalGrossSales);
        m1Val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label m1Sub = new Label(totalOrdersCount > 0 ? "From " + totalOrdersCount + " orders" : "No sales recorded yet");
        m1Sub.setStyle("-fx-text-fill: #10b981; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox m1Bars = createMiniBars(new double[]{8, 12, 10, 14, 22, 18}, "#34d399");
        VBox m1Card = new VBox(6, m1Top, m1Val, m1Sub, m1Bars);
        m1Card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(m1Card, Priority.ALWAYS);

        // Metric 2: Orders Today
        Label m2Title = new Label("ORDERS TODAY");
        m2Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label m2Icon = new Label("🛍");
        m2Icon.setStyle("-fx-text-fill: #2563eb; -fx-font-size: 12px;");
        StackPane m2IconBox = new StackPane(m2Icon);
        m2IconBox.setPrefSize(28, 28);
        m2IconBox.setStyle("-fx-background-color: #eff6ff; -fx-background-radius: 14px;");
        BorderPane m2Top = new BorderPane();
        m2Top.setLeft(m2Title);
        m2Top.setRight(m2IconBox);

        Label m2Val = new Label(totalOrdersCount + " Orders");
        m2Val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label m2Sub = new Label(ShopData.getOrderCountByStatus("Completed") + " Completed");
        m2Sub.setStyle("-fx-text-fill: #3b82f6; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox m2Bars = createMiniBars(new double[]{6, 10, 8, 14, 20, 16}, "#60a5fa");
        VBox m2Card = new VBox(6, m2Top, m2Val, m2Sub, m2Bars);
        m2Card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(m2Card, Priority.ALWAYS);

        // Metric 3: Pending Action
        Label m3Title = new Label("PENDING ACTION");
        m3Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label m3Icon = new Label("🕒");
        m3Icon.setStyle("-fx-text-fill: #d97706; -fx-font-size: 12px;");
        StackPane m3IconBox = new StackPane(m3Icon);
        m3IconBox.setPrefSize(28, 28);
        m3IconBox.setStyle("-fx-background-color: #fffbeb; -fx-background-radius: 14px;");
        BorderPane m3Top = new BorderPane();
        m3Top.setLeft(m3Title);
        m3Top.setRight(m3IconBox);

        Label m3Val = new Label(newOrderCount + " New");
        m3Val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label m3Sub = new Label(newOrderCount > 0 ? "Awaiting acceptance" : "All orders accepted");
        m3Sub.setStyle("-fx-text-fill: #f59e0b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox m3Bars = createMiniBars(new double[]{4, 6, 8, 12, 10, 16}, "#fbbf24");
        VBox m3Card = new VBox(6, m3Top, m3Val, m3Sub, m3Bars);
        m3Card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(m3Card, Priority.ALWAYS);

        // Metric 4: Low Stock Warnings
        Label m4Title = new Label("LOW STOCK WARNINGS");
        m4Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label m4Icon = new Label("⚠");
        m4Icon.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 12px;");
        StackPane m4IconBox = new StackPane(m4Icon);
        m4IconBox.setPrefSize(28, 28);
        m4IconBox.setStyle("-fx-background-color: #fef2f2; -fx-background-radius: 14px;");
        BorderPane m4Top = new BorderPane();
        m4Top.setLeft(m4Title);
        m4Top.setRight(m4IconBox);

        Label m4Val = new Label(lowStockCount + " Items");
        m4Val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label m4Sub = new Label(lowStockCount > 0 ? "Requires restocking" : "Stock levels healthy");
        m4Sub.setStyle("-fx-text-fill: #ef4444; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox m4Bars = createMiniBars(new double[]{14, 16, 12, 10, 6, 4}, "#f87171");
        VBox m4Card = new VBox(6, m4Top, m4Val, m4Sub, m4Bars);
        m4Card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(m4Card, Priority.ALWAYS);

        HBox metricCardsRow = new HBox(16, m1Card, m2Card, m3Card, m4Card);

        // 3. MIDDLE ROW (Weekly Revenue Chart + Kanban)
        Label revTitle = new Label("Weekly Sales Revenue (₹)");
        revTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label revBadge = new Label("Total: ₹" + totalGrossSales);
        revBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 10px; -fx-font-weight: bold; -fx-padding: 2px 8px; -fx-background-radius: 10px; -fx-font-family: System;");
        HBox revTopLeft = new HBox(8, revTitle, revBadge);
        revTopLeft.setAlignment(Pos.CENTER_LEFT);

        Label revSub = new Label("Daily localized customer demand — " + ShopData.branchName);
        revSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox revHeader = new VBox(2, revTopLeft, revSub);

        HBox chartBarsBox = createWeeklyRevenueChart();
        VBox.setVgrow(chartBarsBox, Priority.ALWAYS);

        VBox weeklySalesCard = new VBox(12, revHeader, chartBarsBox);
        weeklySalesCard.setPrefHeight(270);
        weeklySalesCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(weeklySalesCard, Priority.ALWAYS);

        // Kanban Card
        Label kTitle = new Label("Orders Kanban");
        kTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: System;");
        Label kSub = new Label("Live board snapshot");
        kSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox kHeader = new VBox(2, kTitle, kSub);

        Button fullBoardBtn = new Button("Full Board >");
        fullBoardBtn.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #3b82f6; -fx-font-size: 11px; -fx-font-weight: bold; -fx-background-radius: 6px; -fx-padding: 4px 8px; -fx-cursor: hand; -fx-font-family: System;");
        fullBoardBtn.setOnAction(e -> {
            if (ShopSidebarNavbar.goOrders != null) {
                ShopSidebarNavbar.goOrders.run();
            }
        });

        BorderPane kTop = new BorderPane();
        kTop.setLeft(kHeader);
        kTop.setRight(fullBoardBtn);

        VBox kb1 = createKanbanMiniBox(newOrderCount + "  PLACED", getFirstOrderSummary("New"), "#3b82f6", newOrderCount > 0 ? "#eff6ff" : "#f8fafc", newOrderCount > 0 ? "#bfdbfe" : "#f1f5f9");
        VBox kb2 = createKanbanMiniBox(acceptedCount + "  ACCEPTED", getFirstOrderSummary("Accepted"), "#d97706", acceptedCount > 0 ? "#fffbeb" : "#f8fafc", acceptedCount > 0 ? "#fef3c7" : "#f1f5f9");
        VBox kb3 = createKanbanMiniBox(preparingCount + "  PACKING", getFirstOrderSummary("Preparing"), "#6366f1", preparingCount > 0 ? "#eef2ff" : "#f8fafc", preparingCount > 0 ? "#c7d2fe" : "#f1f5f9");
        VBox kb4 = createKanbanMiniBox(readyCount + "  OUT", getFirstOrderSummary("Out for Delivery"), "#059669", readyCount > 0 ? "#ecfdf5" : "#f8fafc", readyCount > 0 ? "#a7f3d0" : "#f1f5f9");

        GridPane kanbanGrid = new GridPane();
        kanbanGrid.setHgap(8);
        kanbanGrid.setVgap(8);
        kanbanGrid.add(kb1, 0, 0);
        kanbanGrid.add(kb2, 1, 0);
        kanbanGrid.add(kb3, 0, 1);
        kanbanGrid.add(kb4, 1, 1);

        VBox kanbanCard = new VBox(14, kTop, kanbanGrid);
        kanbanCard.setPrefWidth(320);
        kanbanCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");

        HBox middleRow = new HBox(16, weeklySalesCard, kanbanCard);

        // 4. BOTTOM SECTION: LEFT COLUMN
        Label prodTitle = new Label("Catalog Products");
        prodTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label prodSub = new Label("Stock overview (" + ShopData.productList.size() + " items)");
        prodSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox prodHeader = new VBox(2, prodTitle, prodSub);

        VBox productBarsBox = new VBox(10);
        if (ShopData.productList.isEmpty()) {
            Label noProd = new Label("No products in catalog yet. Add products from Manage Catalog.");
            noProd.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 12px; -fx-padding: 12px 0;");
            productBarsBox.getChildren().add(noProd);
        } else {
            int maxShow = Math.min(4, ShopData.productList.size());
            for (int i = 0; i < maxShow; i++) {
                ShopData.ProductItem p = ShopData.productList.get(i);
                double barW = Math.min(340, Math.max(20, p.stock * 3.0));
                productBarsBox.getChildren().add(createProductBarRow(p.name + "\n" + p.sizeBadge, barW, p.stock + " in stock"));
            }
        }
        VBox productsCard = new VBox(14, prodHeader, productBarsBox);
        productsCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");

        // Inventory Restock Alerts
        Label restockTitle = new Label("Inventory Restock Alerts");
        restockTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: System;");
        Label restockSub = new Label("Products with 5 or fewer items remaining");
        restockSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox restockHead = new VBox(2, restockTitle, restockSub);

        Label viewAllBtn = new Label("View All →");
        viewAllBtn.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-cursor: hand; -fx-font-family: System;");
        viewAllBtn.setOnMouseClicked(e -> {
            if (ShopSidebarNavbar.goProducts != null) {
                ShopSidebarNavbar.goProducts.run();
            }
        });

        BorderPane restockTop = new BorderPane();
        restockTop.setLeft(restockHead);
        restockTop.setRight(viewAllBtn);

        VBox restockListBox = new VBox(6);
        for (int i = 0; i < ShopData.productList.size(); i++) {
            ShopData.ProductItem item = ShopData.productList.get(i);
            if (item.stock <= 5) {
                restockListBox.getChildren().add(createRestockRow(item));
            }
        }
        if (restockListBox.getChildren().isEmpty()) {
            Label allGoodLbl = new Label("All products are well stocked!");
            allGoodLbl.setStyle("-fx-text-fill: #059669; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 0;");
            restockListBox.getChildren().add(allGoodLbl);
        }

        VBox restockCard = new VBox(12, restockTop, restockListBox);
        restockCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");

        VBox leftBottomCol = new VBox(16, productsCard, restockCard);
        HBox.setHgrow(leftBottomCol, Priority.ALWAYS);

        // 5. BOTTOM SECTION: RIGHT COLUMN
        Label actionTitle = new Label("Action Center");
        actionTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: System;");
        Label actionSub = new Label("Items needing your attention");
        actionSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox actionHead = new VBox(2, actionTitle, actionSub);

        // Action 1: Unacknowledged orders
        Label a1Icon = new Label("⚠");
        a1Icon.setStyle("-fx-text-fill: #ef4444; -fx-font-size: 13px;");
        Label a1Title = new Label(newOrderCount + " orders waiting acceptance");
        a1Title.setStyle("-fx-text-fill: #991b1b; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label a1Sub = new Label(newOrderCount > 0 ? "Review and accept incoming order" : "No pending orders right now");
        a1Sub.setStyle("-fx-text-fill: #b91c1c; -fx-font-size: 10px; -fx-font-family: System;");
        VBox a1TextBox = new VBox(1, a1Title, a1Sub);
        HBox a1Left = new HBox(8, a1Icon, a1TextBox);
        a1Left.setAlignment(Pos.CENTER_LEFT);

        Button a1Btn = new Button(newOrderCount > 0 ? "Accept" : "Orders");
        a1Btn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #3b82f6; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 6px; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-cursor: hand; -fx-font-family: System;");
        a1Btn.setOnAction(e -> {
            for (int i = 0; i < ShopData.orderList.size(); i++) {
                if (ShopData.orderList.get(i).status.equals("New")) {
                    ShopData.orderList.get(i).status = "Accepted";
                    break;
                }
            }
            if (ShopSidebarNavbar.refreshSidebar != null) {
                ShopSidebarNavbar.refreshSidebar.run();
            }
            if (ShopSidebarNavbar.goDashboard != null) {
                ShopSidebarNavbar.goDashboard.run();
            }
        });

        BorderPane action1 = new BorderPane();
        action1.setLeft(a1Left);
        action1.setRight(a1Btn);
        action1.setStyle("-fx-background-color: #fef2f2; -fx-border-color: #fecaca; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 10px;");

        // Action 2: Low stock alert
        Label a2Icon = new Label("📦");
        a2Icon.setStyle("-fx-text-fill: #d97706; -fx-font-size: 13px;");
        Label a2Title = new Label(lowStockCount + " low stock products");
        a2Title.setStyle("-fx-text-fill: #92400e; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label a2Sub = new Label("Update inventory levels soon");
        a2Sub.setStyle("-fx-text-fill: #b45309; -fx-font-size: 10px; -fx-font-family: System;");
        VBox a2TextBox = new VBox(1, a2Title, a2Sub);
        HBox a2Left = new HBox(8, a2Icon, a2TextBox);
        a2Left.setAlignment(Pos.CENTER_LEFT);

        Button a2Btn = new Button("Restock");
        a2Btn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #3b82f6; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 6px; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-cursor: hand; -fx-font-family: System;");
        a2Btn.setOnAction(e -> {
            if (ShopSidebarNavbar.goProducts != null) {
                ShopSidebarNavbar.goProducts.run();
            }
        });

        BorderPane action2 = new BorderPane();
        action2.setLeft(a2Left);
        action2.setRight(a2Btn);
        action2.setStyle("-fx-background-color: #fffbeb; -fx-border-color: #fef3c7; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 10px;");

        // Action 3: Reviews
        Label a3Icon = new Label("☆");
        a3Icon.setStyle("-fx-text-fill: #16a34a; -fx-font-size: 13px;");
        Label a3Title = new Label(ShopData.reviewList.size() + " customer reviews");
        a3Title.setStyle("-fx-text-fill: #166534; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label a3Sub = new Label(ShopData.reviewList.isEmpty() ? "No customer reviews yet" : ShopData.reviewList.get(0).customerName + ": " + ShopData.reviewList.get(0).comment);
        a3Sub.setStyle("-fx-text-fill: #15803d; -fx-font-size: 10px; -fx-font-family: System;");
        VBox a3TextBox = new VBox(1, a3Title, a3Sub);
        HBox a3Left = new HBox(8, a3Icon, a3TextBox);
        a3Left.setAlignment(Pos.CENTER_LEFT);

        Button a3Btn = new Button("View");
        a3Btn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #3b82f6; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 6px; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-cursor: hand; -fx-font-family: System;");
        a3Btn.setOnAction(e -> {
            if (ShopSidebarNavbar.goReviews != null) {
                ShopSidebarNavbar.goReviews.run();
            }
        });

        BorderPane action3 = new BorderPane();
        action3.setLeft(a3Left);
        action3.setRight(a3Btn);
        action3.setStyle("-fx-background-color: #f0fdf4; -fx-border-color: #bbf7d0; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-padding: 8px 10px;");

        VBox actionCard = new VBox(10, actionHead, action1, action2, action3);
        actionCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");

        // Store Health Score
        Label healthTitle = new Label("Store Health Score");
        healthTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: System;");
        Label healthSub = new Label("Based on rating, speed & stock");
        healthSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox healthHead = new VBox(2, healthTitle, healthSub);

        Label scoreVal = new Label(ShopData.productList.isEmpty() ? "0" : "100");
        scoreVal.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label scoreSub = new Label("/100");
        scoreSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10px; -fx-font-family: System;");
        VBox scoreCenter = new VBox(scoreVal, scoreSub);
        scoreCenter.setAlignment(Pos.CENTER);

        StackPane circleGauge = new StackPane(scoreCenter);
        circleGauge.setPrefSize(84, 84);
        circleGauge.setMaxSize(84, 84);
        circleGauge.setStyle("-fx-border-color: #059669; -fx-border-width: 5px; -fx-border-radius: 42px; -fx-background-color: #ffffff;");

        Label healthScoreLbl = new Label(ShopData.productList.isEmpty() ? "Add products to start" : "Healthy Store");
        healthScoreLbl.setStyle("-fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox circleBox = new VBox(4, circleGauge, healthScoreLbl);
        circleBox.setAlignment(Pos.CENTER);

        VBox healthCard = new VBox(10, healthHead, circleBox,
                createHealthRow("Catalog Items", String.valueOf(ShopData.productList.size()), Math.min(90, ShopData.productList.size() * 15 + 10)),
                createHealthRow("Orders Count", String.valueOf(totalOrdersCount), Math.min(90, totalOrdersCount * 15 + 10)),
                createHealthRow("Reviews", String.valueOf(ShopData.reviewList.size()), Math.min(90, ShopData.reviewList.size() * 15 + 10))
        );
        healthCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");

        VBox rightBottomCol = new VBox(16, actionCard, healthCard);
        rightBottomCol.setPrefWidth(320);

        HBox bottomRow = new HBox(16, leftBottomCol, rightBottomCol);

        VBox dashContent = new VBox(20, dashHeader, metricCardsRow, middleRow, bottomRow);
        dashContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane centerScroll = new ScrollPane(dashContent);
        centerScroll.setFitToWidth(true);
        centerScroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");

        return centerScroll;
    }

    private HBox createMiniBars(double[] heights, String color) {
        HBox barsBox = new HBox(4);
        barsBox.setAlignment(Pos.BOTTOM_LEFT);
        for (int i = 0; i < heights.length; i++) {
            StackPane bar = new StackPane();
            bar.setPrefSize(34, heights[i]);
            bar.setStyle("-fx-background-color: " + color + "; -fx-background-radius: 3px;");
            barsBox.getChildren().add(bar);
        }
        return barsBox;
    }

    private HBox createWeeklyRevenueChart() {
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int todaySales = 0;
        for (int i = 0; i < ShopData.orderList.size(); i++) {
            todaySales += ShopData.orderList.get(i).totalAmount;
        }

        HBox chartRow = new HBox(18);
        chartRow.setAlignment(Pos.BOTTOM_CENTER);
        chartRow.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #f1f5f9; -fx-border-radius: 8px; -fx-padding: 14px 20px;");

        for (int i = 0; i < days.length; i++) {
            int dayAmt = (i == 6) ? todaySales : 0;
            Label valLbl = new Label("₹" + dayAmt);
            valLbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 10px; -fx-font-weight: bold;");

            StackPane bar = new StackPane();
            bar.setPrefWidth(36);
            double h = dayAmt > 0 ? Math.min(130, Math.max(16, dayAmt / 10.0)) : 8;
            bar.setPrefHeight(h);
            String barColor = dayAmt > 0 ? "#4f46e5" : "#cbd5e1";
            bar.setStyle("-fx-background-color: " + barColor + "; -fx-background-radius: 6px 6px 2px 2px;");

            Label dayLbl = new Label(days[i]);
            dayLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold;");

            VBox dayCol = new VBox(5, valLbl, bar, dayLbl);
            dayCol.setAlignment(Pos.BOTTOM_CENTER);
            HBox.setHgrow(dayCol, Priority.ALWAYS);
            chartRow.getChildren().add(dayCol);
        }
        return chartRow;
    }

    private String getFirstOrderSummary(String status) {
        for (int i = 0; i < ShopData.orderList.size(); i++) {
            ShopData.OrderItem ord = ShopData.orderList.get(i);
            if (ord.status.equals(status)) {
                return ord.orderId.replace("#ORD-2406-", "#-") + " • ₹" + ord.totalAmount;
            }
        }
        return "None";
    }

    private VBox createKanbanMiniBox(String statusText, String valueText, String textColor, String bgColor, String borderColor) {
        Label statusLbl = new Label(statusText);
        statusLbl.setStyle("-fx-text-fill: " + textColor + "; -fx-font-size: 10px; -fx-font-weight: bold; -fx-font-family: System;");
        Label valLbl = new Label(valueText);
        String valColor = valueText.equals("None") ? "#94a3b8" : "#1e293b";
        valLbl.setStyle("-fx-text-fill: " + valColor + "; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox box = new VBox(4, statusLbl, valLbl);
        box.setPrefWidth(140);
        box.setStyle("-fx-background-color: " + bgColor + "; -fx-background-radius: 8px; -fx-border-color: " + borderColor + "; -fx-border-radius: 8px; -fx-padding: 10px;");
        return box;
    }

    private HBox createProductBarRow(String name, double width, String unitsText) {
        Label pName = new Label(name);
        pName.setStyle("-fx-text-fill: #475569; -fx-font-size: 11px; -fx-font-family: System;");
        pName.setPrefWidth(120);

        StackPane pBar = new StackPane();
        pBar.setPrefSize(width, 22);
        pBar.setStyle("-fx-background-color: #f43f5e; -fx-background-radius: 4px;");

        Label unitsLbl = new Label(unitsText);
        unitsLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold;");

        HBox row = new HBox(10, pName, pBar, unitsLbl);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private BorderPane createRestockRow(ShopData.ProductItem item) {
        Label itemTitle = new Label(item.name);
        itemTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");
        Label itemDesc = new Label(item.brand + " • " + item.sizeBadge);
        itemDesc.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-family: System;");
        VBox itemMeta = new VBox(2, itemTitle, itemDesc);

        Label stockPill = new Label("Stock: " + item.stock + " left");
        stockPill.setStyle("-fx-background-color: #fef2f2; -fx-text-fill: #dc2626; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px; -fx-font-family: System;");

        Label itemPrice = new Label("₹" + item.price);
        itemPrice.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox itemRight = new HBox(12, stockPill, itemPrice);
        itemRight.setAlignment(Pos.CENTER_RIGHT);

        BorderPane restockRow = new BorderPane();
        restockRow.setLeft(itemMeta);
        restockRow.setRight(itemRight);
        restockRow.setStyle("-fx-padding: 6px 0; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0;");
        return restockRow;
    }

    private BorderPane createHealthRow(String labelText, String pctText, double barWidth) {
        Label lbl = new Label(labelText);
        lbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-family: System;");
        StackPane bar = new StackPane();
        bar.setPrefSize(barWidth, 6);
        bar.setStyle("-fx-background-color: #059669; -fx-background-radius: 4px;");
        Label val = new Label(pctText);
        val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");
        HBox right = new HBox(8, bar, val);
        right.setAlignment(Pos.CENTER_RIGHT);
        BorderPane row = new BorderPane();
        row.setLeft(lbl);
        row.setRight(right);
        return row;
    }
}
