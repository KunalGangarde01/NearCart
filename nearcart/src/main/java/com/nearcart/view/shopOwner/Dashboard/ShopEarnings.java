package com.nearcart.view.shopOwner.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ShopEarnings {

    private boolean showEarningsTab = true;
    private VBox tab1;
    private VBox tab2;
    private Label tab1Label;
    private Label tab2Label;
    private VBox contentContainer = new VBox(18);
    private VBox payoutsView;
    private VBox reviewsView;

    public ScrollPane getShopEarningsView() {

        // 1. PAGE HEADER
        Label pageHeading = new Label("Earnings & Customer Feedback");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");

        Label pageSubHeading = new Label("Monitor your weekly merchant settlement deposits and customer satisfaction ratings");
        pageSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");

        VBox headerBox = new VBox(3, pageHeading, pageSubHeading);

        // 2. TABS SECTION
        tab1Label = new Label("💲 Payouts & Earnings");
        tab1 = new VBox(tab1Label);
        tab1.setOnMouseClicked(e -> {
            showEarningsTab = true;
            updateTabView();
        });

        tab2Label = new Label("☆ Customer Reviews (" + ShopData.reviewList.size() + ")");
        tab2 = new VBox(tab2Label);
        tab2.setOnMouseClicked(e -> {
            showEarningsTab = false;
            updateTabView();
        });

        HBox tabsRow = new HBox(16, tab1, tab2);
        tabsRow.setAlignment(Pos.CENTER_LEFT);
        tabsRow.setStyle("-fx-border-color: #e2e8f0; -fx-border-width: 0 0 1px 0;");

        // Build both tab views
        payoutsView = buildPayoutsView();
        reviewsView = buildEmbeddedReviewsView();

        updateTabView();

        VBox mainContent = new VBox(18, headerBox, tabsRow, contentContainer);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");

        return scroll;
    }

    private void updateTabView() {
        contentContainer.getChildren().clear();
        if (showEarningsTab) {
            tab1Label.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");
            tab1.setStyle("-fx-border-color: #4f46e5; -fx-border-width: 0 0 2px 0; -fx-padding: 0 10px 8px 10px; -fx-cursor: hand;");

            tab2Label.setStyle("-fx-text-fill: #64748b; -fx-font-size: 13px; -fx-font-weight: 500; -fx-font-family: System;");
            tab2.setStyle("-fx-padding: 0 10px 8px 10px; -fx-cursor: hand;");

            contentContainer.getChildren().add(payoutsView);
        } else {
            tab1Label.setStyle("-fx-text-fill: #64748b; -fx-font-size: 13px; -fx-font-weight: 500; -fx-font-family: System;");
            tab1.setStyle("-fx-padding: 0 10px 8px 10px; -fx-cursor: hand;");

            tab2Label.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");
            tab2.setStyle("-fx-border-color: #4f46e5; -fx-border-width: 0 0 2px 0; -fx-padding: 0 10px 8px 10px; -fx-cursor: hand;");

            contentContainer.getChildren().add(reviewsView);
        }
    }

    private VBox buildPayoutsView() {
        int completedTotal = 0;
        for (int i = 0; i < ShopData.orderList.size(); i++) {
            if (ShopData.orderList.get(i).status.equals("Completed")) {
                completedTotal += ShopData.orderList.get(i).totalAmount;
            }
        }

        // 3. STATS CARDS ROW (3 Cards)
        Label c1Title = new Label("NEXT SETTLEMENT");
        c1Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c1Val = new Label("₹" + completedTotal);
        c1Val.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c1Sub = new Label("From completed orders");
        c1Sub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-family: System;");
        VBox card1 = new VBox(6, c1Title, c1Val, c1Sub);
        card1.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card1, Priority.ALWAYS);

        Label c2Title = new Label("LIFETIME NET PAYOUTS");
        c2Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c2Val = new Label("₹" + completedTotal);
        c2Val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c2Sub = new Label("Direct bank settlement");
        c2Sub.setStyle("-fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox card2 = new VBox(6, c2Title, c2Val, c2Sub);
        card2.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card2, Priority.ALWAYS);

        Label c3Title = new Label("PLATFORM COMMISSION RATE");
        c3Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c3Val = new Label("5.0%");
        c3Val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c3Sub = new Label("Hyperlocal merchant tier");
        c3Sub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-family: System;");
        VBox card3 = new VBox(6, c3Title, c3Val, c3Sub);
        card3.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card3, Priority.ALWAYS);

        HBox statsRow = new HBox(16, card1, card2, card3);

        // 4. SETTLEMENT HISTORY TABLE
        Label historyTitle = new Label("Settlement History");
        historyTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label historySub = new Label("Direct bank deposits processed weekly");
        historySub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox historyTitleBox = new VBox(2, historyTitle, historySub);

        Button downloadBtn = new Button("⬇ Export Statement");
        downloadBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand;");
        downloadBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Statement Exported");
            alert.setHeaderText(null);
            alert.setContentText("Settlement statement for " + ShopData.storeName + " has been exported.");
            alert.showAndWait();
        });

        BorderPane historyHeaderBox = new BorderPane();
        historyHeaderBox.setLeft(historyTitleBox);
        historyHeaderBox.setRight(downloadBtn);

        Label thPayoutId = createHeaderLabel("Payout ID", 150);
        Label thPeriod = createHeaderLabel("Settlement Period", 200);
        Label thOrders = createHeaderLabel("Total Orders", 150);
        Label thVolume = createHeaderLabel("Gross Volume", 150);
        Label thFee = createHeaderLabel("Fee (5%)", 130);
        Label thNet = createHeaderLabel("Net Deposited", 150);
        Label thStatus = createHeaderLabel("Status", 120);

        HBox tableHeader = new HBox(10, thPayoutId, thPeriod, thOrders, thVolume, thFee, thNet, thStatus);
        tableHeader.setAlignment(Pos.CENTER_LEFT);
        tableHeader.setStyle("-fx-padding: 12px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0;");

        VBox tableRows = new VBox();
        Label emptyHistory = new Label("No settlement payouts processed yet.");
        emptyHistory.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 28px;");
        tableRows.getChildren().add(emptyHistory);

        VBox historyCard = new VBox(14, historyHeaderBox, tableHeader, tableRows);
        historyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");

        return new VBox(18, statsRow, historyCard);
    }

    private VBox buildEmbeddedReviewsView() {
        VBox box = new VBox(12);
        box.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 20px;");

        Label title = new Label("Recent Customer Reviews");
        title.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 16px; -fx-font-weight: bold;");

        Button openFullBtn = new Button("Manage All Reviews →");
        openFullBtn.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-cursor: hand;");
        openFullBtn.setOnAction(e -> {
            if (ShopSidebarNavbar.goReviews != null) {
                ShopSidebarNavbar.goReviews.run();
            }
        });

        BorderPane topBar = new BorderPane();
        topBar.setLeft(title);
        topBar.setRight(openFullBtn);
        box.getChildren().add(topBar);

        for (int i = 0; i < ShopData.reviewList.size(); i++) {
            ShopData.ReviewItem rev = ShopData.reviewList.get(i);
            Label name = new Label(rev.customerName + "  (" + rev.rating + " ★)");
            name.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold;");
            Label date = new Label(rev.date);
            date.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");
            BorderPane rowHead = new BorderPane();
            rowHead.setLeft(name);
            rowHead.setRight(date);

            Label comment = new Label(rev.comment);
            comment.setWrapText(true);
            comment.setStyle("-fx-text-fill: #334155; -fx-font-size: 12px;");

            VBox card = new VBox(6, rowHead, comment);
            card.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #f1f5f9; -fx-border-radius: 8px; -fx-padding: 12px;");
            box.getChildren().add(card);
        }

        return box;
    }

    private Label createHeaderLabel(String text, double width) {
        Label lbl = new Label(text);
        lbl.setPrefWidth(width);
        lbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");
        return lbl;
    }

    private HBox createHistoryRow(String payoutId, String period, String orders, String volume, String fee, String net, String status) {

        Label lblPayoutId = new Label(payoutId);
        lblPayoutId.setPrefWidth(150);
        lblPayoutId.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold; -fx-font-family: System;");

        Label lblPeriod = new Label(period);
        lblPeriod.setPrefWidth(200);
        lblPeriod.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-family: System;");

        Label lblOrders = new Label(orders);
        lblOrders.setPrefWidth(150);
        lblOrders.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-family: System;");

        Label lblVolume = new Label(volume);
        lblVolume.setPrefWidth(150);
        lblVolume.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-family: System;");

        Label lblFee = new Label(fee);
        lblFee.setPrefWidth(130);
        lblFee.setStyle("-fx-text-fill: #ef4444; -fx-font-size: 12px; -fx-font-family: System;");

        Label lblNet = new Label(net);
        lblNet.setPrefWidth(150);
        lblNet.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold; -fx-font-family: System;");

        Label statusBadge = new Label(status);
        statusBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px; -fx-border-color: #a7f3d0; -fx-border-radius: 12px; -fx-font-family: System;");

        HBox statusCol = new HBox(statusBadge);
        statusCol.setAlignment(Pos.CENTER_LEFT);
        statusCol.setPrefWidth(120);

        HBox row = new HBox(10, lblPayoutId, lblPeriod, lblOrders, lblVolume, lblFee, lblNet, statusCol);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-padding: 12px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-background-color: #ffffff;");
        return row;
    }
}
