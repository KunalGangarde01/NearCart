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

public class ShopOrdersPage {

    private VBox colNew = new VBox(12);
    private VBox colAccepted = new VBox(12);
    private VBox colPreparing = new VBox(12);
    private VBox colOut = new VBox(12);
    private HBox completedRow = new HBox(14);
    private Label compCountLabel = new Label("0");

    public ScrollPane getShopOrdersView() {

        Label boardHeading = new Label("Incoming Orders Board");
        boardHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label boardSubHeading = new Label("Manage real-time incoming orders, preparation stages, and dispatch to courier partners");
        boardSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox boardTitleBox = new VBox(3, boardHeading, boardSubHeading);

        Button demoOrderBtn = new Button("+ New Demo Order");
        demoOrderBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        demoOrderBtn.setOnAction(e -> {
            int nextNum = ShopData.orderList.size() + 10;
            ShopData.orderList.add(0, new ShopData.OrderItem(
                    "#ORD-2406-0" + nextNum,
                    "15 Dec 2026",
                    "Neha Patil",
                    "+91 98500 12345",
                    "Local Zone Road, Near Jupiter Hospital",
                    "• 1x Tata Salt 1kg\n• 2x Maggi Noodles",
                    140,
                    "Pending assignment",
                    "New"
            ));
            refreshBoard();
            if (ShopSidebarNavbar.refreshSidebar != null) {
                ShopSidebarNavbar.refreshSidebar.run();
            }
        });

        BorderPane boardHeaderBox = new BorderPane();
        boardHeaderBox.setLeft(boardTitleBox);
        boardHeaderBox.setRight(demoOrderBtn);

        colNew.setPrefHeight(360);
        colNew.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 12px; -fx-padding: 14px;");
        HBox.setHgrow(colNew, Priority.ALWAYS);

        colAccepted.setPrefHeight(360);
        colAccepted.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 12px; -fx-padding: 14px;");
        HBox.setHgrow(colAccepted, Priority.ALWAYS);

        colPreparing.setPrefHeight(360);
        colPreparing.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 12px; -fx-padding: 14px;");
        HBox.setHgrow(colPreparing, Priority.ALWAYS);

        colOut.setPrefHeight(360);
        colOut.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 12px; -fx-padding: 14px;");
        HBox.setHgrow(colOut, Priority.ALWAYS);

        HBox topColumnsRow = new HBox(14, colNew, colAccepted, colPreparing, colOut);

        // Completed section
        Label colCompTitle = new Label("Completed Orders");
        colCompTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");
        compCountLabel.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 7px; -fx-background-radius: 10px;");
        HBox colCompHead = new HBox(8, colCompTitle, compCountLabel);
        colCompHead.setAlignment(Pos.CENTER_LEFT);

        VBox bottomSection = new VBox(12, colCompHead, completedRow);
        bottomSection.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 12px; -fx-padding: 14px;");

        refreshBoard();

        VBox boardContent = new VBox(20, boardHeaderBox, topColumnsRow, bottomSection);
        boardContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane centerScroll = new ScrollPane(boardContent);
        centerScroll.setFitToWidth(true);
        centerScroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");

        return centerScroll;
    }

    private void refreshBoard() {
        colNew.getChildren().clear();
        colAccepted.getChildren().clear();
        colPreparing.getChildren().clear();
        colOut.getChildren().clear();
        completedRow.getChildren().clear();

        int newCount = ShopData.getOrderCountByStatus("New");
        int accCount = ShopData.getOrderCountByStatus("Accepted");
        int prepCount = ShopData.getOrderCountByStatus("Preparing");
        int outCount = ShopData.getOrderCountByStatus("Out for Delivery");
        int compCount = ShopData.getOrderCountByStatus("Completed");

        colNew.getChildren().add(createColumnHeader("New Orders", newCount));
        colAccepted.getChildren().add(createColumnHeader("Accepted", accCount));
        colPreparing.getChildren().add(createColumnHeader("Preparing", prepCount));
        colOut.getChildren().add(createColumnHeader("Out for Delivery", outCount));
        compCountLabel.setText(String.valueOf(compCount));

        for (int i = 0; i < ShopData.orderList.size(); i++) {
            ShopData.OrderItem ord = ShopData.orderList.get(i);
            VBox card = createOrderCard(ord);

            if (ord.status.equals("New")) {
                colNew.getChildren().add(card);
            } else if (ord.status.equals("Accepted")) {
                colAccepted.getChildren().add(card);
            } else if (ord.status.equals("Preparing")) {
                colPreparing.getChildren().add(card);
            } else if (ord.status.equals("Out for Delivery")) {
                colOut.getChildren().add(card);
            } else if (ord.status.equals("Completed")) {
                card.setPrefWidth(270);
                completedRow.getChildren().add(card);
            }
        }

        if (newCount == 0) colNew.getChildren().add(createEmptyLabel("No new orders"));
        if (accCount == 0) colAccepted.getChildren().add(createEmptyLabel("No accepted orders"));
        if (prepCount == 0) colPreparing.getChildren().add(createEmptyLabel("Nothing packing"));
        if (outCount == 0) colOut.getChildren().add(createEmptyLabel("No active deliveries"));
    }

    private BorderPane createColumnHeader(String titleText, int count) {
        Label colTitle = new Label(titleText);
        colTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");
        Label colCount = new Label(String.valueOf(count));
        colCount.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 7px; -fx-background-radius: 10px;");
        BorderPane head = new BorderPane();
        head.setLeft(colTitle);
        head.setRight(colCount);
        return head;
    }

    private Label createEmptyLabel(String text) {
        Label empty = new Label(text);
        empty.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11.5px; -fx-padding: 20px 0;");
        return empty;
    }

    private VBox createOrderCard(ShopData.OrderItem ord) {
        Label ordId = new Label(ord.orderId);
        ordId.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");
        Label ordPrice = new Label("₹" + ord.totalAmount);
        ordPrice.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: System;");
        BorderPane ordTop = new BorderPane();
        ordTop.setLeft(ordId);
        ordTop.setRight(ordPrice);

        Label ordDate = new Label(ord.date);
        ordDate.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");

        Label ordCust = new Label("Customer: " + ord.customerName);
        ordCust.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: bold; -fx-font-family: System;");

        Label ordItems = new Label(ord.itemsText);
        ordItems.setWrapText(true);
        ordItems.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 11.5px; -fx-font-family: System;");
        VBox ordItemsBox = new VBox(ordItems);
        ordItemsBox.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 6px; -fx-padding: 8px 10px;");

        Label ordCourier = new Label("🚲 " + ord.courierName);
        ordCourier.setStyle("-fx-text-fill: #6366f1; -fx-font-size: 11px; -fx-font-family: System;");

        Button viewBtn = new Button("👁");
        viewBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #64748b; -fx-font-size: 12px; -fx-background-radius: 6px; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-cursor: hand;");
        viewBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Order Details - " + ord.orderId);
            alert.setHeaderText(ord.customerName + " (" + ord.customerPhone + ")");
            alert.setContentText(
                    "Status: " + ord.status + "\n" +
                    "Date: " + ord.date + "\n" +
                    "Address: " + ord.address + "\n" +
                    "Courier: " + ord.courierName + "\n\n" +
                    "Items:\n" + ord.itemsText + "\n\n" +
                    "Total Amount: ₹" + ord.totalAmount
            );
            alert.showAndWait();
        });

        HBox actionsRow = new HBox(6);
        actionsRow.setAlignment(Pos.CENTER_LEFT);

        if (!ord.status.equals("Completed")) {
            Button nextBtn = new Button();
            String nextBtnColor = "#6366f1";
            if (ord.status.equals("New")) {
                nextBtn.setText("Accept Order");
                nextBtnColor = "#10b981";
            } else if (ord.status.equals("Accepted")) {
                nextBtn.setText("Start Packing");
                nextBtnColor = "#6366f1";
            } else if (ord.status.equals("Preparing")) {
                nextBtn.setText("Dispatch Rider");
                nextBtnColor = "#f59e0b";
            } else if (ord.status.equals("Out for Delivery")) {
                nextBtn.setText("Mark Delivered");
                nextBtnColor = "#059669";
            }

            nextBtn.setMaxWidth(Double.MAX_VALUE);
            nextBtn.setStyle("-fx-background-color: " + nextBtnColor + "; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 0; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
            HBox.setHgrow(nextBtn, Priority.ALWAYS);

            nextBtn.setOnAction(e -> {
                if (ord.status.equals("New")) {
                    ord.status = "Accepted";
                } else if (ord.status.equals("Accepted")) {
                    ord.status = "Preparing";
                    ord.courierName = "Courier: Vikram S.";
                } else if (ord.status.equals("Preparing")) {
                    ord.status = "Out for Delivery";
                } else if (ord.status.equals("Out for Delivery")) {
                    ord.status = "Completed";
                }
                refreshBoard();
                if (ShopSidebarNavbar.refreshSidebar != null) {
                    ShopSidebarNavbar.refreshSidebar.run();
                }
            });

            actionsRow.getChildren().addAll(nextBtn, viewBtn);
        } else {
            Label doneBadge = new Label("✓ Delivered");
            doneBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 6px;");
            HBox.setHgrow(doneBadge, Priority.ALWAYS);
            actionsRow.getChildren().addAll(doneBadge, viewBtn);
        }

        VBox card = new VBox(8, ordTop, ordDate, ordCust, ordItemsBox, ordCourier, actionsRow);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-color: #e2e8f0; -fx-border-radius: 10px; -fx-padding: 12px;");
        return card;
    }
}
