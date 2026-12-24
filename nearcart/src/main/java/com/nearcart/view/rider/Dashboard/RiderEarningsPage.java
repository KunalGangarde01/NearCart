package com.nearcart.view.rider.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class RiderEarningsPage {

    public ScrollPane getRiderEarningsView() {

        // 1. HEADER
        Label pageHeading = new Label("Earnings, Tips & Wallet");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSub = new Label("Track your daily delivery payouts, customer tips, weekly bonuses, and bank withdrawals");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox titleBox = new VBox(3, pageHeading, pageSub);

        Button withdrawBtn = new Button("💸 Withdraw Wallet (₹" + RiderData.walletBalance + ")");
        withdrawBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 16px; -fx-background-radius: 8px; -fx-cursor: hand;");

        BorderPane headerRow = new BorderPane();
        headerRow.setLeft(titleBox);
        headerRow.setRight(withdrawBtn);

        // 2. STATS CARDS ROW (3 Cards)
        Label c1Title = new Label("WALLET BALANCE");
        c1Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold;");
        Label c1Val = new Label("₹" + RiderData.walletBalance);
        c1Val.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 26px; -fx-font-weight: bold;");
        Label c1Sub = new Label("Instant UPI / Bank transfer ready");
        c1Sub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");
        VBox card1 = new VBox(6, c1Title, c1Val, c1Sub);
        card1.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card1, Priority.ALWAYS);

        Label c2Title = new Label("TODAY'S EARNINGS");
        c2Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold;");
        Label c2Val = new Label("₹" + RiderData.todayEarnings);
        c2Val.setStyle("-fx-text-fill: #059669; -fx-font-size: 26px; -fx-font-weight: bold;");
        Label c2Sub = new Label("From " + RiderData.completedToday + " completed trips today");
        c2Sub.setStyle("-fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold;");
        VBox card2 = new VBox(6, c2Title, c2Val, c2Sub);
        card2.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card2, Priority.ALWAYS);

        Label c3Title = new Label("DAILY BONUS TARGET");
        c3Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold;");
        Label c3Val = new Label(RiderData.completedToday + " / " + RiderData.dailyTarget);
        c3Val.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 26px; -fx-font-weight: bold;");
        int remaining = Math.max(0, RiderData.dailyTarget - RiderData.completedToday);
        Label c3Sub = new Label(remaining == 0 ? "✓ ₹250 Bonus Unlocked!" : remaining + " more trips for ₹250 bonus");
        c3Sub.setStyle("-fx-text-fill: #d97706; -fx-font-size: 11px; -fx-font-weight: bold;");
        VBox card3 = new VBox(6, c3Title, c3Val, c3Sub);
        card3.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card3, Priority.ALWAYS);

        HBox statsRow = new HBox(16, card1, card2, card3);

        withdrawBtn.setOnAction(e -> {
            if (RiderData.walletBalance <= 0) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Wallet Empty");
                alert.setHeaderText(null);
                alert.setContentText("Your wallet balance is currently ₹0.");
                alert.showAndWait();
                return;
            }
            int withdrawn = RiderData.walletBalance;
            RiderData.payoutList.add(0, new RiderData.PayoutRecord(
                    "#RPY-" + (4410 + RiderData.payoutList.size()),
                    "Instant Withdrawal",
                    RiderData.completedToday + " trips",
                    "₹" + withdrawn,
                    "+₹0",
                    "₹" + withdrawn,
                    "PAID"
            ));
            RiderData.walletBalance = 0;
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Withdrawal Successful");
            alert.setHeaderText(null);
            alert.setContentText("₹" + withdrawn + " has been transferred to your linked bank account!");
            alert.showAndWait();
            if (RiderSidebarNavber.goEarnings != null) {
                RiderSidebarNavber.goEarnings.run();
            }
        });

        // 3. PAYOUT HISTORY TABLE
        Label historyTitle = new Label("Weekly Payout & Withdrawal History");
        historyTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label historySub = new Label("Direct bank/UPI deposits processed for " + RiderData.riderName);
        historySub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");
        VBox historyTitleBox = new VBox(2, historyTitle, historySub);

        Button exportBtn = new Button("⬇ Export Statement");
        exportBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand;");
        exportBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Statement Exported");
            alert.setHeaderText(null);
            alert.setContentText("Rider earnings statement for " + RiderData.riderName + " has been exported.");
            alert.showAndWait();
        });

        BorderPane historyHeaderBox = new BorderPane();
        historyHeaderBox.setLeft(historyTitleBox);
        historyHeaderBox.setRight(exportBtn);

        HBox tableHeader = new HBox(10,
                createHeaderLabel("Payout ID", 140),
                createHeaderLabel("Period", 200),
                createHeaderLabel("Total Trips", 140),
                createHeaderLabel("Base Pay", 140),
                createHeaderLabel("Bonus & Tips", 140),
                createHeaderLabel("Net Paid", 140),
                createHeaderLabel("Status", 120)
        );
        tableHeader.setAlignment(Pos.CENTER_LEFT);
        tableHeader.setStyle("-fx-padding: 12px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0;");

        VBox tableRows = new VBox();
        if (RiderData.payoutList.isEmpty()) {
            Label emptyLbl = new Label("No payouts or withdrawals yet.");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 28px;");
            tableRows.getChildren().add(emptyLbl);
        } else {
            for (int i = 0; i < RiderData.payoutList.size(); i++) {
                tableRows.getChildren().add(createPayoutRow(RiderData.payoutList.get(i)));
            }
        }

        VBox historyCard = new VBox(14, historyHeaderBox, tableHeader, tableRows);
        historyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");

        VBox mainContent = new VBox(18, headerRow, statsRow, historyCard);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private Label createHeaderLabel(String text, double width) {
        Label lbl = new Label(text);
        lbl.setPrefWidth(width);
        lbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold;");
        return lbl;
    }

    private HBox createPayoutRow(RiderData.PayoutRecord item) {
        Label lblId = new Label(item.payoutId);
        lblId.setPrefWidth(140);
        lblId.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");

        Label lblPeriod = new Label(item.period);
        lblPeriod.setPrefWidth(200);
        lblPeriod.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

        Label lblTrips = new Label(item.trips);
        lblTrips.setPrefWidth(140);
        lblTrips.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

        Label lblBase = new Label(item.basePay);
        lblBase.setPrefWidth(140);
        lblBase.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

        Label lblBonus = new Label(item.bonusAndTips);
        lblBonus.setPrefWidth(140);
        lblBonus.setStyle("-fx-text-fill: #059669; -fx-font-size: 12px; -fx-font-weight: bold;");

        Label lblNet = new Label(item.netAmount);
        lblNet.setPrefWidth(140);
        lblNet.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");

        Label statusBadge = new Label(item.status);
        statusBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px; -fx-border-color: #a7f3d0; -fx-border-radius: 12px;");
        HBox statusCol = new HBox(statusBadge);
        statusCol.setAlignment(Pos.CENTER_LEFT);
        statusCol.setPrefWidth(120);

        HBox row = new HBox(10, lblId, lblPeriod, lblTrips, lblBase, lblBonus, lblNet, statusCol);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-padding: 12px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-background-color: #ffffff;");
        return row;
    }
}
