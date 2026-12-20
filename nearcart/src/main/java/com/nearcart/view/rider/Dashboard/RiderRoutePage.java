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

public class RiderRoutePage {

    public ScrollPane getRiderRouteView() {

        // 1. HEADER
        Label pageHeading = new Label("Live Route & Navigation");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSub = new Label("Turn-by-turn route overview and quick customer contact for your active delivery");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        RiderData.DeliveryTask active = RiderData.getFirstActiveTask();

        // 2. DARK ROUTE MAP CARD (Consistent with ShopProfile map)
        BorderPane mapPane = new BorderPane();
        mapPane.setPrefHeight(290);
        mapPane.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 12px; -fx-padding: 18px;");

        Label gpsStatus = new Label("● GPS Signal Strong  •  " + RiderData.zoneName);
        gpsStatus.setStyle("-fx-text-fill: #10b981; -fx-font-size: 11.5px; -fx-font-weight: bold;");

        Label etaBadge = new Label(active != null ? "Est. Time: 8 mins  •  " + active.distanceKm : "No Active Route");
        etaBadge.setStyle("-fx-background-color: #1e293b; -fx-text-fill: #f8fafc; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 4px 12px; -fx-background-radius: 14px;");

        BorderPane mapTop = new BorderPane();
        mapTop.setLeft(gpsStatus);
        mapTop.setRight(etaBadge);
        mapPane.setTop(mapTop);

        if (active != null) {
            Label pin1 = new Label("🏪 Pickup\n" + active.shopName);
            pin1.setStyle("-fx-background-color: #1e293b; -fx-text-fill: #ffffff; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 10px 14px; -fx-background-radius: 8px; -fx-border-color: #6366f1; -fx-border-radius: 8px;");

            Label arrow1 = new Label("  ━━━━━━ 🛵 ━━━━━━▶  ");
            arrow1.setStyle("-fx-text-fill: #34d399; -fx-font-size: 14px; -fx-font-weight: bold;");

            Label pin2 = new Label("🏠 Drop\n" + active.customerName);
            pin2.setStyle("-fx-background-color: #1e293b; -fx-text-fill: #ffffff; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 10px 14px; -fx-background-radius: 8px; -fx-border-color: #10b981; -fx-border-radius: 8px;");

            HBox routeVisual = new HBox(10, pin1, arrow1, pin2);
            routeVisual.setAlignment(Pos.CENTER);
            mapPane.setCenter(routeVisual);

            Label coordsLbl = new Label("📍 18.5590° N, 73.7868° E  →  18.5712° N, 73.7795° E");
            coordsLbl.setStyle("-fx-background-color: #1e293b; -fx-text-fill: #cbd5e1; -fx-font-size: 11px; -fx-padding: 4px 10px; -fx-background-radius: 6px;");
            mapPane.setBottom(coordsLbl);
        } else {
            Label noRouteLbl = new Label("Accept a delivery job from the Deliveries page to view live navigation.");
            noRouteLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px;");
            mapPane.setCenter(noRouteLbl);
        }

        // 3. BOTTOM DETAILS ROW
        VBox leftStepsCard = new VBox(12);
        leftStepsCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(leftStepsCard, Priority.ALWAYS);

        Label stepsTitle = new Label("Navigation Steps");
        stepsTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");
        leftStepsCard.getChildren().add(stepsTitle);

        if (active != null) {
            leftStepsCard.getChildren().addAll(
                    createStepRow("1", "Head North on Baner Road towards Jupiter Hospital", "600 m"),
                    createStepRow("2", "Turn right onto Baner-Pashan Link Road", "900 m"),
                    createStepRow("3", "Arrive at " + active.customerAddress, "300 m")
            );
        } else {
            Label emptySteps = new Label("No active navigation steps.");
            emptySteps.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 12px;");
            leftStepsCard.getChildren().add(emptySteps);
        }

        // Right Contact & Actions Card
        VBox rightCard = new VBox(12);
        rightCard.setPrefWidth(340);
        rightCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");

        Label contactTitle = new Label("Trip Contact & Actions");
        contactTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");
        rightCard.getChildren().add(contactTitle);

        if (active != null) {
            Label orderLbl = new Label(active.orderId + " • Payout ₹" + active.payoutAmount);
            orderLbl.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 13px; -fx-font-weight: bold;");

            Label custLbl = new Label("Customer: " + active.customerName + "\nPhone: " + active.customerPhone);
            custLbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

            Button callCustomerBtn = new Button("📞 Call Customer");
            callCustomerBtn.setMaxWidth(Double.MAX_VALUE);
            callCustomerBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #0f172a; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 0; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand;");
            callCustomerBtn.setOnAction(e -> {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Calling Customer");
                alert.setHeaderText(active.customerName);
                alert.setContentText("Dialing " + active.customerPhone + "...");
                alert.showAndWait();
            });

            Button completeBtn = new Button(active.status.equals("Picked Up") ? "Start Trip (On the Way)" : "Mark Delivered (+₹" + active.payoutAmount + ")");
            completeBtn.setMaxWidth(Double.MAX_VALUE);
            completeBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 9px 0; -fx-background-radius: 8px; -fx-cursor: hand;");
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
                if (RiderSidebarNavber.goRoute != null) {
                    RiderSidebarNavber.goRoute.run();
                }
            });

            rightCard.getChildren().addAll(orderLbl, custLbl, callCustomerBtn, completeBtn);
        } else {
            Button goJobsBtn = new Button("Browse Available Jobs →");
            goJobsBtn.setMaxWidth(Double.MAX_VALUE);
            goJobsBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 9px 0; -fx-background-radius: 8px; -fx-cursor: hand;");
            goJobsBtn.setOnAction(e -> {
                if (RiderSidebarNavber.goDeliveries != null) {
                    RiderSidebarNavber.goDeliveries.run();
                }
            });
            rightCard.getChildren().add(goJobsBtn);
        }

        HBox bottomRow = new HBox(16, leftStepsCard, rightCard);

        VBox mainContent = new VBox(18, headerBox, mapPane, bottomRow);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private BorderPane createStepRow(String stepNum, String instruction, String dist) {
        Label numBadge = new Label(stepNum);
        numBadge.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 8px; -fx-background-radius: 12px;");

        Label stepText = new Label(instruction);
        stepText.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 12.5px;");

        HBox left = new HBox(10, numBadge, stepText);
        left.setAlignment(Pos.CENTER_LEFT);

        Label distLbl = new Label(dist);
        distLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px; -fx-font-weight: bold;");

        BorderPane row = new BorderPane();
        row.setLeft(left);
        row.setRight(distLbl);
        row.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-padding: 10px 12px;");
        return row;
    }
}
