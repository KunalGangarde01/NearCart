package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class UserOrdersPage {

    public ScrollPane getOrdersView() {

        Label pageHeading = new Label("Your Orders");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Track your placed and completed orders");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        VBox listBox = new VBox(12);
        if (UserData.orderList.isEmpty()) {
            Label emptyLbl = new Label("You have not placed any orders yet.");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 40px;");
            VBox emptyCard = new VBox(emptyLbl);
            emptyCard.setAlignment(Pos.CENTER);
            emptyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");
            listBox.getChildren().add(emptyCard);
        } else {
            for (int i = 0; i < UserData.orderList.size(); i++) {
                UserData.CustomerOrder ord = UserData.orderList.get(i);
                Label idBadge = new Label(ord.orderId);
                idBadge.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 6px;");
                Label statusBadge = new Label(ord.status);
                statusBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px;");
                HBox tags = new HBox(8, idBadge, statusBadge);

                Label itemsLbl = new Label(ord.itemsSummary);
                itemsLbl.setStyle("-fx-text-fill: #334155; -fx-font-size: 12px;");
                Label amtLbl = new Label("₹" + ord.totalAmount);
                amtLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 16px; -fx-font-weight: bold;");

                BorderPane card = new BorderPane();
                card.setLeft(new VBox(6, tags, itemsLbl));
                card.setRight(amtLbl);
                card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");
                listBox.getChildren().add(card);
            }
        }

        VBox mainContent = new VBox(18, headerBox, listBox);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }
}
