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
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class RiderRoutePage {

    public ScrollPane getRiderRouteView() {

        // 1. HEADER
        Label pageHeading = new Label("Live Route & Navigation");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSub = new Label("Real-time road route, turn-by-turn directions, and live rider tracking inside the app");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox titleBox = new VBox(3, pageHeading, pageSub);

        RiderData.DeliveryTask active = RiderData.getFirstActiveTask();

        Button simMoveBtn = new Button("▶ Simulate Live Ride");
        simMoveBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");

        Button recenterBtn = new Button("⌖ Re-Center Map");
        recenterBtn.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand;");

        HBox headerBtns = new HBox(10, simMoveBtn, recenterBtn);
        headerBtns.setAlignment(Pos.CENTER_RIGHT);

        BorderPane headerBox = new BorderPane();
        headerBox.setLeft(titleBox);
        if (active != null) {
            headerBox.setRight(headerBtns);
        }

        // 2. REAL INTERACTIVE MAP CARD (JavaFX WebView + OpenStreetMap + OSRM)
        WebView mapWebView = new WebView();
        mapWebView.setPrefHeight(410);
        WebEngine webEngine = mapWebView.getEngine();

        if (active != null) {
            String html = createMapHtml(
                    active.shopLat, active.shopLng, active.shopName,
                    active.dropLat, active.dropLng, active.customerName
            );
            webEngine.loadContent(html);

            simMoveBtn.setOnAction(e -> {
                webEngine.executeScript("startRiderMove()");
            });

            recenterBtn.setOnAction(e -> {
                webEngine.executeScript("recenterMap()");
            });
        } else {
            String idleHtml = createIdleMapHtml();
            webEngine.loadContent(idleHtml);
        }

        VBox mapCard = new VBox(mapWebView);
        mapCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e2e8f0; -fx-border-radius: 12px; -fx-padding: 8px;");

        // 3. BOTTOM DETAILS ROW (Directions + Trip Contact & Actions)
        VBox leftStepsCard = new VBox(10);
        leftStepsCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(leftStepsCard, Priority.ALWAYS);

        Label stepsTitle = new Label("Delivery Route Summary & Steps");
        stepsTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");
        leftStepsCard.getChildren().add(stepsTitle);

        if (active != null) {
            leftStepsCard.getChildren().addAll(
                    createStepRow("1", "Pick up order from " + active.shopName + " (" + active.shopAddress + ")", "Start"),
                    createStepRow("2", "Follow the blue road route on the live map towards " + active.customerAddress, active.distanceKm),
                    createStepRow("3", "Deliver items (" + active.itemsSummary + ") to " + active.customerName, "Drop")
            );
        } else {
            Label emptySteps = new Label("No active delivery right now. Accept a job from Deliveries to see the route.");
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

        VBox mainContent = new VBox(18, headerBox, mapCard, bottomRow);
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
        stepText.setWrapText(true);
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

    // Simple HTML + Leaflet + OpenStreetMap + OSRM real road route
    private String createMapHtml(double sLat, double sLng, String shopName, double dLat, double dLng, String custName) {
        return "<!DOCTYPE html>\n"
            + "<html>\n"
            + "<head>\n"
            + "  <meta charset='utf-8' />\n"
            + "  <link rel='stylesheet' href='https://unpkg.com/leaflet@1.9.4/dist/leaflet.css' />\n"
            + "  <script src='https://unpkg.com/leaflet@1.9.4/dist/leaflet.js'></script>\n"
            + "  <style>\n"
            + "    html, body, #map { height: 100%; width: 100%; margin: 0; padding: 0; font-family: Arial, sans-serif; }\n"
            + "    .info-bar { position: absolute; top: 10px; right: 10px; z-index: 1000; background: white; padding: 8px 14px; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.2); font-size: 13px; font-weight: bold; color: #0f172a; }\n"
            + "    .pin-shop { background: #4f46e5; color: white; border: 2px solid white; border-radius: 16px; padding: 3px 9px; font-size: 11px; font-weight: bold; box-shadow: 0 2px 6px rgba(0,0,0,0.35); white-space: nowrap; }\n"
            + "    .pin-drop { background: #10b981; color: white; border: 2px solid white; border-radius: 16px; padding: 3px 9px; font-size: 11px; font-weight: bold; box-shadow: 0 2px 6px rgba(0,0,0,0.35); white-space: nowrap; }\n"
            + "    .pin-rider { background: #f59e0b; color: #0f172a; border: 2px solid white; border-radius: 50%; width: 28px; height: 28px; line-height: 24px; text-align: center; font-size: 12px; font-weight: bold; box-shadow: 0 2px 8px rgba(0,0,0,0.45); }\n"
            + "  </style>\n"
            + "</head>\n"
            + "<body>\n"
            + "  <div id='info' class='info-bar'>Loading real road route...</div>\n"
            + "  <div id='map'></div>\n"
            + "  <script>\n"
            + "    var shopPos = [" + sLat + ", " + sLng + "];\n"
            + "    var dropPos = [" + dLat + ", " + dLng + "];\n"
            + "    var map = L.map('map').setView(shopPos, 14);\n"
            + "    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', { maxZoom: 19 }).addTo(map);\n"
            + "\n"
            + "    var shopIcon = L.divIcon({ className: '', html: \"<div class='pin-shop'>START: SHOP</div>\", iconSize: [96, 26], iconAnchor: [48, 13] });\n"
            + "    var dropIcon = L.divIcon({ className: '', html: \"<div class='pin-drop'>END: DROP</div>\", iconSize: [86, 26], iconAnchor: [43, 13] });\n"
            + "    var riderIcon = L.divIcon({ className: '', html: \"<div class='pin-rider'>R</div>\", iconSize: [28, 28], iconAnchor: [14, 14] });\n"
            + "\n"
            + "    L.marker(shopPos, { icon: shopIcon }).addTo(map).bindPopup('<b>Pickup:</b> " + shopName.replace("'", "") + "');\n"
            + "    L.marker(dropPos, { icon: dropIcon }).addTo(map).bindPopup('<b>Drop:</b> " + custName.replace("'", "") + "');\n"
            + "    var riderMarker = L.marker(shopPos, { icon: riderIcon, zIndexOffset: 1000 }).addTo(map).bindPopup('<b>You (Rider)</b>');\n"
            + "\n"
            + "    var routePoints = [shopPos, dropPos];\n"
            + "    var moveTimer = null;\n"
            + "\n"
            + "    // Fetch real road directions from OSRM\n"
            + "    var url = 'https://router.project-osrm.org/route/v1/driving/' + " + sLng + " + ',' + " + sLat + " + ';' + " + dLng + " + ',' + " + dLat + " + '?overview=full&geometries=geojson';\n"
            + "    fetch(url)\n"
            + "      .then(function(res) { return res.json(); })\n"
            + "      .then(function(data) {\n"
            + "        if (data.routes && data.routes.length > 0) {\n"
            + "          var route = data.routes[0];\n"
            + "          var coords = route.geometry.coordinates;\n"
            + "          routePoints = [];\n"
            + "          for (var i = 0; i < coords.length; i++) {\n"
            + "            routePoints.push([coords[i][1], coords[i][0]]);\n"
            + "          }\n"
            + "          var line = L.polyline(routePoints, { color: '#4f46e5', weight: 5 }).addTo(map);\n"
            + "          map.fitBounds(line.getBounds(), { padding: [40, 40] });\n"
            + "          var km = (route.distance / 1000).toFixed(1);\n"
            + "          var mins = Math.max(1, Math.round(route.duration / 60));\n"
            + "          document.getElementById('info').innerHTML = km + ' km  •  ETA ' + mins + ' mins';\n"
            + "        }\n"
            + "      })\n"
            + "      .catch(function() {\n"
            + "        L.polyline([shopPos, dropPos], { color: '#4f46e5', weight: 4, dashArray: '6, 6' }).addTo(map);\n"
            + "        map.fitBounds([shopPos, dropPos], { padding: [40, 40] });\n"
            + "        document.getElementById('info').innerHTML = 'Offline route preview';\n"
            + "      });\n"
            + "\n"
            + "    function recenterMap() {\n"
            + "      map.fitBounds([shopPos, dropPos], { padding: [40, 40] });\n"
            + "    }\n"
            + "\n"
            + "    function startRiderMove() {\n"
            + "      if (moveTimer) clearInterval(moveTimer);\n"
            + "      var index = 0;\n"
            + "      moveTimer = setInterval(function() {\n"
            + "        if (index >= routePoints.length) {\n"
            + "          clearInterval(moveTimer);\n"
            + "          document.getElementById('info').innerHTML = '✓ Arrived at Customer!';\n"
            + "          return;\n"
            + "        }\n"
            + "        riderMarker.setLatLng(routePoints[index]);\n"
            + "        index++;\n"
            + "      }, 250);\n"
            + "    }\n"
            + "  </script>\n"
            + "</body>\n"
            + "</html>";
    }

    private String createIdleMapHtml() {
        return "<!DOCTYPE html>\n"
            + "<html><head><meta charset='utf-8'/>\n"
            + "<link rel='stylesheet' href='https://unpkg.com/leaflet@1.9.4/dist/leaflet.css'/>\n"
            + "<script src='https://unpkg.com/leaflet@1.9.4/dist/leaflet.js'></script>\n"
            + "<style>html, body, #map { height: 100%; width: 100%; margin: 0; padding: 0; font-family: Arial, sans-serif; } .hub-pin { background: #4f46e5; color: white; border: 2px solid white; border-radius: 16px; padding: 4px 10px; font-size: 11px; font-weight: bold; box-shadow: 0 2px 6px rgba(0,0,0,0.35); white-space: nowrap; }</style></head>\n"
            + "<body><div id='map'></div><script>\n"
            + "var map = L.map('map').setView([18.5590, 73.7868], 13);\n"
            + "L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', { maxZoom: 19 }).addTo(map);\n"
            + "var hubIcon = L.divIcon({ className: '', html: \"<div class='hub-pin'>Local Zone HUB</div>\", iconSize: [90, 26], iconAnchor: [45, 13] });\n"
            + "L.marker([18.5590, 73.7868], { icon: hubIcon }).addTo(map).bindPopup('Local Delivery Zone').openPopup();\n"
            + "</script></body></html>";
    }
}
