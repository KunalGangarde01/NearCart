package com.nearcart.view.admin.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AdminOrder {

    public ScrollPane getAdminOrderView() {

        Label pageHeading = new Label("Platform Orders Monitor");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Live order tracking across all hyperlocal stores and delivery partners");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        HBox tableHeader = new HBox(10,
                createHeaderLbl("Order ID", 180),
                createHeaderLbl("Store Name", 240),
                createHeaderLbl("Customer", 220),
                createHeaderLbl("Amount", 140),
                createHeaderLbl("Status", 160)
        );
        tableHeader.setAlignment(Pos.CENTER_LEFT);
        tableHeader.setStyle("-fx-padding: 10px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0;");

        VBox tableRows = new VBox();
        if (AdminData.orderList.isEmpty()) {
            Label emptyLbl = new Label("No platform orders placed yet.");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 36px;");
            tableRows.getChildren().add(emptyLbl);
        } else {
            for (int i = 0; i < AdminData.orderList.size(); i++) {
                AdminData.AdminOrderItem ord = AdminData.orderList.get(i);
                Label idLbl = createCellLbl(ord.orderId, 180, true);
                Label storeLbl = createCellLbl(ord.storeName, 240, false);
                Label custLbl = createCellLbl(ord.customerName, 220, false);
                Label amtLbl = createCellLbl(ord.amount, 140, true);
                Label stLbl = createCellLbl(ord.status, 160, true);

                HBox row = new HBox(10, idLbl, storeLbl, custLbl, amtLbl, stLbl);
                row.setAlignment(Pos.CENTER_LEFT);
                row.setStyle("-fx-padding: 12px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-background-color: #ffffff;");
                tableRows.getChildren().add(row);
            }
        }

        VBox tableCard = new VBox(tableHeader, tableRows);
        tableCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");

        VBox mainContent = new VBox(18, headerBox, tableCard);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private Label createHeaderLbl(String text, double width) {
        Label lbl = new Label(text);
        lbl.setPrefWidth(width);
        lbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold;");
        return lbl;
    }

    private Label createCellLbl(String text, double width, boolean bold) {
        Label lbl = new Label(text);
        lbl.setPrefWidth(width);
        lbl.setStyle(bold
                ? "-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;"
                : "-fx-text-fill: #475569; -fx-font-size: 12px;");
        return lbl;
    }
}
