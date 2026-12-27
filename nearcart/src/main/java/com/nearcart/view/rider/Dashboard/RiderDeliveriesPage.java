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

public class RiderDeliveriesPage {

    public ScrollPane getRiderDeliveriesView() {

        // 1. HEADER
        Label pageHeading = new Label("Delivery Jobs & Queue");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSub = new Label("Accept nearby pickup requests, update trip progress, and track completed deliveries");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox titleBox = new VBox(2, pageHeading, pageSub);

        Button simBtn = new Button("+ Simulate New Request");
        simBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");

        BorderPane headerRow = new BorderPane();
        headerRow.setLeft(titleBox);
        headerRow.setRight(simBtn);

        // 2. TABS
        Label tabAvailText = new Label("Available Requests");
        Label tabAvailCount = new Label("0");
        HBox tabAvailContent = new HBox(6, tabAvailText, tabAvailCount);
        tabAvailContent.setAlignment(Pos.CENTER_LEFT);
        VBox tabAvail = new VBox(6, tabAvailContent);

        Label tabActiveText = new Label("In Progress");
        Label tabActiveCount = new Label("0");
        HBox tabActiveContent = new HBox(6, tabActiveText, tabActiveCount);
        tabActiveContent.setAlignment(Pos.CENTER_LEFT);
        VBox tabActive = new VBox(6, tabActiveContent);

        Label tabDoneText = new Label("Completed History");
        Label tabDoneCount = new Label("0");
        HBox tabDoneContent = new HBox(6, tabDoneText, tabDoneCount);
        tabDoneContent.setAlignment(Pos.CENTER_LEFT);
        VBox tabDone = new VBox(6, tabDoneContent);

        HBox tabsRow = new HBox(20, tabAvail, tabActive, tabDone);
        tabsRow.setAlignment(Pos.CENTER_LEFT);
        tabsRow.setStyle("-fx-border-color: #e2e8f0; -fx-border-width: 0 0 1px 0;");

        VBox jobsContainer = new VBox(12);

        String[] currentTab = {"Available"}; // simple 1-element array so lambdas can change it

        Runnable[] refreshList = new Runnable[1];
        refreshList[0] = () -> {
            tabAvailCount.setText(String.valueOf(RiderData.getAvailableCount()));
            tabActiveCount.setText(String.valueOf(RiderData.getInProgressCount()));
            tabDoneCount.setText(String.valueOf(RiderData.getDeliveredCount()));

            // Reset all tab styles
            String onText = "-fx-text-fill: #4f46e5; -fx-font-size: 13px; -fx-font-weight: bold;";
            String offText = "-fx-text-fill: #64748b; -fx-font-size: 13px; -fx-font-weight: 500;";
            String onCount = "-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 7px; -fx-background-radius: 10px;";
            String offCount = "-fx-background-color: #f1f5f9; -fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 7px; -fx-background-radius: 10px;";
            String onBox = "-fx-border-color: #4f46e5; -fx-border-width: 0 0 2px 0; -fx-padding: 0 8px 8px 8px; -fx-cursor: hand;";
            String offBox = "-fx-padding: 0 8px 8px 8px; -fx-cursor: hand;";

            tabAvailText.setStyle(currentTab[0].equals("Available") ? onText : offText);
            tabAvailCount.setStyle(currentTab[0].equals("Available") ? onCount : offCount);
            tabAvail.setStyle(currentTab[0].equals("Available") ? onBox : offBox);

            tabActiveText.setStyle(currentTab[0].equals("Active") ? onText : offText);
            tabActiveCount.setStyle(currentTab[0].equals("Active") ? onCount : offCount);
            tabActive.setStyle(currentTab[0].equals("Active") ? onBox : offBox);

            tabDoneText.setStyle(currentTab[0].equals("Done") ? onText : offText);
            tabDoneCount.setStyle(currentTab[0].equals("Done") ? onCount : offCount);
            tabDone.setStyle(currentTab[0].equals("Done") ? onBox : offBox);

            jobsContainer.getChildren().clear();
            int shown = 0;

            for (int i = 0; i < RiderData.taskList.size(); i++) {
                RiderData.DeliveryTask task = RiderData.taskList.get(i);
                boolean match = false;
                if (currentTab[0].equals("Available") && task.status.equals("Available")) match = true;
                if (currentTab[0].equals("Active") && (task.status.equals("Picked Up") || task.status.equals("On the Way"))) match = true;
                if (currentTab[0].equals("Done") && task.status.equals("Delivered")) match = true;

                if (match) {
                    jobsContainer.getChildren().add(createJobCard(task, refreshList[0]));
                    shown++;
                }
            }

            if (shown == 0) {
                Label emptyLbl = new Label("No delivery jobs in this section.");
                emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 40px;");
                VBox emptyBox = new VBox(emptyLbl);
                emptyBox.setAlignment(Pos.CENTER);
                emptyBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");
                jobsContainer.getChildren().add(emptyBox);
            }
        };

        tabAvail.setOnMouseClicked(e -> {
            currentTab[0] = "Available";
            refreshList[0].run();
        });
        tabActive.setOnMouseClicked(e -> {
            currentTab[0] = "Active";
            refreshList[0].run();
        });
        tabDone.setOnMouseClicked(e -> {
            currentTab[0] = "Done";
            refreshList[0].run();
        });

        simBtn.setOnAction(e -> {
            int nextNum = RiderData.taskList.size() + 101;
            RiderData.taskList.add(0, new RiderData.DeliveryTask(
                    "TSK-" + nextNum, "#ORD-2406-0" + nextNum,
                    "Fresh Local Mart", "Shop 14, Local Zone Road, India",
                    "Neha Patil", "Near Balewadi Stadium, Flat 201", "+91 98500 12345",
                    "2.1 km", 70, "1x Fortune Oil 1L, 2x Maggi Noodles", "Available", "Just now"
            ));
            currentTab[0] = "Available";
            refreshList[0].run();
            if (RiderSidebarNavber.refreshSidebar != null) {
                RiderSidebarNavber.refreshSidebar.run();
            }
        });

        refreshList[0].run();

        VBox mainContent = new VBox(18, headerRow, tabsRow, jobsContainer);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private BorderPane createJobCard(RiderData.DeliveryTask task, Runnable onUpdate) {
        Label ordBadge = new Label(task.orderId);
        ordBadge.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 6px;");

        Label statusBadge = new Label(task.status);
        statusBadge.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px;");

        Label distBadge = new Label("📍 " + task.distanceKm + "  •  " + task.timeAgo);
        distBadge.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");

        HBox topTags = new HBox(8, ordBadge, statusBadge, distBadge);
        topTags.setAlignment(Pos.CENTER_LEFT);

        Label pickupLbl = new Label("Pickup: " + task.shopName + " (" + task.shopAddress + ")");
        pickupLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold;");

        Label dropLbl = new Label("Drop: " + task.customerName + " • " + task.customerAddress);
        dropLbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

        Label itemsLbl = new Label("Items: " + task.itemsSummary);
        itemsLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px;");

        VBox leftBox = new VBox(6, topTags, pickupLbl, dropLbl, itemsLbl);

        Label payoutLbl = new Label("₹" + task.payoutAmount);
        payoutLbl.setStyle("-fx-text-fill: #059669; -fx-font-size: 20px; -fx-font-weight: bold;");

        Button viewBtn = new Button("👁 Details");
        viewBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #475569; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand;");
        viewBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Delivery Details - " + task.orderId);
            alert.setHeaderText(task.shopName + " → " + task.customerName);
            alert.setContentText(
                    "Status: " + task.status + "\n" +
                    "Pickup: " + task.shopAddress + "\n" +
                    "Drop: " + task.customerAddress + "\n" +
                    "Customer Phone: " + task.customerPhone + "\n" +
                    "Distance: " + task.distanceKm + "\n" +
                    "Items: " + task.itemsSummary + "\n" +
                    "Your Payout: ₹" + task.payoutAmount
            );
            alert.showAndWait();
        });

        HBox rightBtns = new HBox(10, payoutLbl, viewBtn);
        rightBtns.setAlignment(Pos.CENTER_RIGHT);

        if (!task.status.equals("Delivered")) {
            Button actionBtn = new Button();
            if (task.status.equals("Available")) {
                actionBtn.setText("Accept Job");
                actionBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
            } else if (task.status.equals("Picked Up")) {
                actionBtn.setText("Start Delivery");
                actionBtn.setStyle("-fx-background-color: #f59e0b; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
            } else {
                actionBtn.setText("Mark Delivered");
                actionBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
            }

            actionBtn.setOnAction(e -> {
                if (task.status.equals("Available")) {
                    task.status = "Picked Up";
                } else if (task.status.equals("Picked Up")) {
                    task.status = "On the Way";
                } else if (task.status.equals("On the Way")) {
                    task.status = "Delivered";
                    RiderData.todayEarnings += task.payoutAmount;
                    RiderData.walletBalance += task.payoutAmount;
                    RiderData.completedToday += 1;
                }
                onUpdate.run();
                if (RiderSidebarNavber.refreshSidebar != null) {
                    RiderSidebarNavber.refreshSidebar.run();
                }
            });

            rightBtns.getChildren().add(actionBtn);
        }

        BorderPane card = new BorderPane();
        card.setLeft(leftBox);
        card.setRight(rightBtns);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");
        return card;
    }
}
