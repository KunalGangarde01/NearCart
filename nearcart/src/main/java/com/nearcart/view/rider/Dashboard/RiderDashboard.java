package com.nearcart.view.rider.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class RiderDashboard {

    public ScrollPane getRiderDashboardView() {

        int availableCount = RiderData.getAvailableCount();
        int inProgressCount = RiderData.getInProgressCount();

        Label pageHeading = new Label("Rider Command Center");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSubHeading = new Label(RiderData.zoneName + " • " + RiderData.vehicleModel + " (" + RiderData.vehicleNumber + ")");
        pageSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox dashTitleBox = new VBox(2, pageHeading, pageSubHeading);

        Button findOrdersBtn = new Button("🛵 Available Jobs (" + availableCount + ")");
        findOrdersBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        findOrdersBtn.setOnAction(e -> {
            if (RiderSidebarNavber.goDeliveries != null) {
                RiderSidebarNavber.goDeliveries.run();
            }
        });

        Button dutyToggleBtn = new Button(RiderData.isOnline ? "🟢 On Duty (Go Offline)" : "🔴 Offline (Go Online)");
        dutyToggleBtn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        dutyToggleBtn.setOnAction(e -> {
            RiderData.isOnline = !RiderData.isOnline;
            if (RiderSidebarNavber.refreshSidebar != null) {
                RiderSidebarNavber.refreshSidebar.run();
            }
            if (RiderSidebarNavber.goDashboard != null) {
                RiderSidebarNavber.goDashboard.run();
            }
        });

        HBox dashActionBtns = new HBox(10, findOrdersBtn, dutyToggleBtn);
        dashActionBtns.setAlignment(Pos.CENTER_RIGHT);

        BorderPane dashHeader = new BorderPane();
        dashHeader.setLeft(dashTitleBox);
        dashHeader.setRight(dashActionBtns);

        // 1. METRIC CARDS ROW (4 Cards)
        VBox m1Card = createMetricCard("TODAY'S EARNINGS", "₹", "#059669", "#ecfdf5", "₹" + RiderData.todayEarnings, RiderData.completedToday + " completed trips", "#10b981", new double[]{8, 12, 10, 16, 22, 18}, "#34d399");
        VBox m2Card = createMetricCard("TRIPS COMPLETED", "🛵", "#2563eb", "#eff6ff", RiderData.completedToday + " Trips", "Target: " + RiderData.dailyTarget + " trips", "#3b82f6", new double[]{6, 10, 12, 14, 18, 20}, "#60a5fa");
        VBox m3Card = createMetricCard("AVAILABLE NEARBY", "📦", "#d97706", "#fffbeb", availableCount + " Jobs", inProgressCount + " active in progress", "#f59e0b", new double[]{6, 8, 12, 10, 14, 16}, "#fbbf24");
        VBox m4Card = createMetricCard("WALLET BALANCE", "💳", "#7c3aed", "#f5f3ff", "₹" + RiderData.walletBalance, "Ready for withdrawal", "#7c3aed", new double[]{12, 14, 16, 15, 18, 20}, "#a78bfa");

        HBox metricCardsRow = new HBox(16, m1Card, m2Card, m3Card, m4Card);

        // 2. MIDDLE ROW (Weekly Earnings Chart + Active Delivery Card)
        Label revTitle = new Label("Weekly Delivery Earnings (₹)");
        revTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label revBadge = new Label("Today: ₹" + RiderData.todayEarnings);
        revBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 10px; -fx-font-weight: bold; -fx-padding: 2px 8px; -fx-background-radius: 10px; -fx-font-family: System;");
        HBox revTopLeft = new HBox(8, revTitle, revBadge);
        revTopLeft.setAlignment(Pos.CENTER_LEFT);

        Label revSub = new Label("Base payouts + customer tips — " + RiderData.zoneName);
        revSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox revHeader = new VBox(2, revTopLeft, revSub);

        HBox weeklyChart = createWeeklyEarningsChart();
        VBox.setVgrow(weeklyChart, Priority.ALWAYS);

        VBox weeklyCard = new VBox(12, revHeader, weeklyChart);
        weeklyCard.setPrefHeight(270);
        weeklyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(weeklyCard, Priority.ALWAYS);

        // Active Delivery Snapshot Card
        VBox activeJobCard = buildActiveDeliveryCard();
        activeJobCard.setPrefWidth(340);

        HBox middleRow = new HBox(16, weeklyCard, activeJobCard);

        // 3. BOTTOM ROW (Available Requests + Daily Bonus & Performance)
        Label reqTitle = new Label("Nearby Delivery Requests");
        reqTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label reqSub = new Label("Accept high-payout orders near your current GPS location");
        reqSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox reqHead = new VBox(2, reqTitle, reqSub);

        Label viewAllJobs = new Label("All Jobs →");
        viewAllJobs.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-cursor: hand; -fx-font-family: System;");
        viewAllJobs.setOnMouseClicked(e -> {
            if (RiderSidebarNavber.goDeliveries != null) {
                RiderSidebarNavber.goDeliveries.run();
            }
        });

        BorderPane reqTop = new BorderPane();
        reqTop.setLeft(reqHead);
        reqTop.setRight(viewAllJobs);

        VBox reqList = new VBox(10);
        for (int i = 0; i < RiderData.taskList.size(); i++) {
            RiderData.DeliveryTask task = RiderData.taskList.get(i);
            if (task.status.equals("Available")) {
                reqList.getChildren().add(createAvailableJobRow(task));
            }
        }
        if (reqList.getChildren().isEmpty()) {
            Label noJobsLbl = new Label("No pending pickup requests right now. Stay online!");
            noJobsLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-padding: 16px 0;");
            reqList.getChildren().add(noJobsLbl);
        }

        VBox requestsCard = new VBox(14, reqTop, reqList);
        requestsCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(requestsCard, Priority.ALWAYS);

        // Right Column: Daily Target & Performance
        VBox incentiveCard = buildIncentiveCard();
        incentiveCard.setPrefWidth(340);

        HBox bottomRow = new HBox(16, requestsCard, incentiveCard);

        VBox dashContent = new VBox(20, dashHeader, metricCardsRow, middleRow, bottomRow);
        dashContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(dashContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");

        return scroll;
    }

    private VBox createMetricCard(String title, String iconText, String iconColor, String iconBg,
                                  String value, String subText, String subColor, double[] heights, String barColor) {
        Label mTitle = new Label(title);
        mTitle.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label mIcon = new Label(iconText);
        mIcon.setStyle("-fx-text-fill: " + iconColor + "; -fx-font-size: 12.5px; -fx-font-weight: bold;");
        StackPane mIconBox = new StackPane(mIcon);
        mIconBox.setPrefSize(28, 28);
        mIconBox.setStyle("-fx-background-color: " + iconBg + "; -fx-background-radius: 14px;");
        BorderPane mTop = new BorderPane();
        mTop.setLeft(mTitle);
        mTop.setRight(mIconBox);

        Label mVal = new Label(value);
        mVal.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label mSub = new Label(subText);
        mSub.setStyle("-fx-text-fill: " + subColor + "; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox barsBox = new HBox(4);
        barsBox.setAlignment(Pos.BOTTOM_LEFT);
        for (int i = 0; i < heights.length; i++) {
            StackPane bar = new StackPane();
            bar.setPrefSize(34, heights[i]);
            bar.setStyle("-fx-background-color: " + barColor + "; -fx-background-radius: 3px;");
            barsBox.getChildren().add(bar);
        }

        VBox card = new VBox(6, mTop, mVal, mSub, barsBox);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    private HBox createWeeklyEarningsChart() {
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};

        HBox chartRow = new HBox(18);
        chartRow.setAlignment(Pos.BOTTOM_CENTER);
        chartRow.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #f1f5f9; -fx-border-radius: 8px; -fx-padding: 14px 20px;");

        for (int i = 0; i < days.length; i++) {
            int amt = (i == 6) ? RiderData.todayEarnings : 0;
            Label valLbl = new Label("₹" + amt);
            valLbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 10px; -fx-font-weight: bold;");

            StackPane bar = new StackPane();
            bar.setPrefWidth(36);
            double h = amt > 0 ? Math.min(130, Math.max(16, amt / 5.0)) : 8;
            bar.setPrefHeight(h);
            String barColor = amt > 0 ? "#10b981" : "#cbd5e1";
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

    private VBox buildActiveDeliveryCard() {
        Label kTitle = new Label("Current Active Delivery");
        kTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: System;");
        Label kSub = new Label("Live trip in progress");
        kSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox kHeader = new VBox(2, kTitle, kSub);

        Button routeBtn = new Button("Open Route >");
        routeBtn.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #3b82f6; -fx-font-size: 11px; -fx-font-weight: bold; -fx-background-radius: 6px; -fx-padding: 4px 8px; -fx-cursor: hand; -fx-font-family: System;");
        routeBtn.setOnAction(e -> {
            if (RiderSidebarNavber.goRoute != null) {
                RiderSidebarNavber.goRoute.run();
            }
        });

        BorderPane kTop = new BorderPane();
        kTop.setLeft(kHeader);
        kTop.setRight(routeBtn);

        RiderData.DeliveryTask active = RiderData.getFirstActiveTask();
        if (active == null) {
            Label emptyLbl = new Label("No active delivery right now.\nAccept a request below to start!");
            emptyLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-padding: 30px 10px;");
            VBox box = new VBox(12, kTop, emptyLbl);
            box.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
            return box;
        }

        Label ordLbl = new Label(active.orderId + "  •  " + active.status);
        ordLbl.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 12px; -fx-font-weight: bold;");

        Label pickupLbl = new Label("Pickup: " + active.shopName);
        pickupLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12px; -fx-font-weight: bold;");
        Label dropLbl = new Label("Drop: " + active.customerName + " (" + active.customerAddress + ")");
        dropLbl.setWrapText(true);
        dropLbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 11.5px;");

        Label payLbl = new Label("Payout: ₹" + active.payoutAmount + "  •  " + active.distanceKm);
        payLbl.setStyle("-fx-text-fill: #059669; -fx-font-size: 11.5px; -fx-font-weight: bold;");

        VBox infoBox = new VBox(5, ordLbl, pickupLbl, dropLbl, payLbl);
        infoBox.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 10px;");

        Button completeBtn = new Button(active.status.equals("Picked Up") ? "Start Trip (On the Way)" : "Mark Delivered (+₹" + active.payoutAmount + ")");
        completeBtn.setMaxWidth(Double.MAX_VALUE);
        completeBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 0; -fx-background-radius: 8px; -fx-cursor: hand;");
        completeBtn.setOnAction(e -> {
            if (active.status.equals("Picked Up")) {
                active.status = "On the Way";
            } else {
                active.status = "Delivered";
                RiderData.todayEarnings += active.payoutAmount;
                RiderData.walletBalance += active.payoutAmount;
                RiderData.completedToday += 1;
            }
            if (RiderSidebarNavber.refreshSidebar != null) {
                RiderSidebarNavber.refreshSidebar.run();
            }
            if (RiderSidebarNavber.goDashboard != null) {
                RiderSidebarNavber.goDashboard.run();
            }
        });

        VBox card = new VBox(12, kTop, infoBox, completeBtn);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        return card;
    }

    private BorderPane createAvailableJobRow(RiderData.DeliveryTask task) {
        Label shopLbl = new Label(task.shopName + "  (" + task.orderId + ")");
        shopLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold;");
        Label routeLbl = new Label("📍 " + task.shopAddress + "  →  " + task.customerAddress + "  (" + task.distanceKm + ")");
        routeLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");
        VBox leftBox = new VBox(2, shopLbl, routeLbl);

        Label payPill = new Label("₹" + task.payoutAmount);
        payPill.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 12px;");

        Button acceptBtn = new Button("Accept");
        acceptBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
        acceptBtn.setOnAction(e -> {
            task.status = "Picked Up";
            if (RiderSidebarNavber.refreshSidebar != null) {
                RiderSidebarNavber.refreshSidebar.run();
            }
            if (RiderSidebarNavber.goDashboard != null) {
                RiderSidebarNavber.goDashboard.run();
            }
        });

        HBox rightBox = new HBox(10, payPill, acceptBtn);
        rightBox.setAlignment(Pos.CENTER_RIGHT);

        BorderPane row = new BorderPane();
        row.setLeft(leftBox);
        row.setRight(rightBox);
        row.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #f1f5f9; -fx-border-radius: 8px; -fx-padding: 10px 14px;");
        return row;
    }

    private VBox buildIncentiveCard() {
        Label title = new Label("Daily Target & Performance");
        title.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: System;");
        Label sub = new Label("Complete " + RiderData.dailyTarget + " trips today for ₹250 bonus");
        sub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox head = new VBox(2, title, sub);

        Label tripVal = new Label(RiderData.completedToday + "/" + RiderData.dailyTarget);
        tripVal.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 22px; -fx-font-weight: bold;");
        Label tripSub = new Label("Trips");
        tripSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10px;");
        VBox centerTxt = new VBox(tripVal, tripSub);
        centerTxt.setAlignment(Pos.CENTER);

        StackPane circle = new StackPane(centerTxt);
        circle.setPrefSize(84, 84);
        circle.setMaxSize(84, 84);
        circle.setStyle("-fx-border-color: #4f46e5; -fx-border-width: 5px; -fx-border-radius: 42px; -fx-background-color: #ffffff;");

        VBox circleBox = new VBox(4, circle);
        circleBox.setAlignment(Pos.CENTER);

        VBox card = new VBox(12, head, circleBox,
                createPerfRow("Completed Trips", String.valueOf(RiderData.completedToday), Math.min(90, RiderData.completedToday * 8 + 10)),
                createPerfRow("Active Jobs", String.valueOf(RiderData.getInProgressCount()), Math.min(90, RiderData.getInProgressCount() * 20 + 10)),
                createPerfRow("Available Nearby", String.valueOf(RiderData.getAvailableCount()), Math.min(90, RiderData.getAvailableCount() * 15 + 10))
        );
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px;");
        return card;
    }

    private BorderPane createPerfRow(String labelText, String valueText, double width) {
        Label lbl = new Label(labelText);
        lbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");
        StackPane bar = new StackPane();
        bar.setPrefSize(width, 6);
        bar.setStyle("-fx-background-color: #059669; -fx-background-radius: 4px;");
        Label val = new Label(valueText);
        val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 11px; -fx-font-weight: bold;");
        HBox right = new HBox(8, bar, val);
        right.setAlignment(Pos.CENTER_RIGHT);
        BorderPane row = new BorderPane();
        row.setLeft(lbl);
        row.setRight(right);
        return row;
    }
}
