package com.nearcart.view.admin.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AdminDispute {

    public ScrollPane getDisputeView() {

        Label pageHeading = new Label("Disputes & Support Tickets");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Resolve customer, store, and rider order issues");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        VBox listBox = new VBox(12);

        Runnable[] refreshList = new Runnable[1];
        refreshList[0] = () -> {
            listBox.getChildren().clear();
            if (AdminData.disputeList.isEmpty()) {
                Label emptyLbl = new Label("No open disputes or support tickets.");
                emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 40px;");
                VBox emptyCard = new VBox(emptyLbl);
                emptyCard.setAlignment(Pos.CENTER);
                emptyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");
                listBox.getChildren().add(emptyCard);
                return;
            }

            for (int i = 0; i < AdminData.disputeList.size(); i++) {
                AdminData.DisputeItem d = AdminData.disputeList.get(i);
                Label idBadge = new Label(d.ticketId + " • " + d.orderId);
                idBadge.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3px 8px; -fx-background-radius: 6px;");

                Label statusBadge = new Label(d.status);
                statusBadge.setStyle(d.status.equals("Open")
                        ? "-fx-background-color: #fef2f2; -fx-text-fill: #dc2626; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px;"
                        : "-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px;");

                HBox tags = new HBox(8, idBadge, statusBadge);
                Label issueLbl = new Label(d.issue);
                issueLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold;");
                Label byLbl = new Label("Raised by: " + d.raisedBy);
                byLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px;");
                VBox left = new VBox(5, tags, issueLbl, byLbl);

                BorderPane card = new BorderPane();
                card.setLeft(left);
                if (d.status.equals("Open")) {
                    Button resolveBtn = new Button("Mark Resolved");
                    resolveBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
                    resolveBtn.setOnAction(e -> {
                        d.status = "Resolved";
                        refreshList[0].run();
                        if (AdminSideNavBar.refreshSidebar != null) AdminSideNavBar.refreshSidebar.run();
                    });
                    card.setRight(resolveBtn);
                }
                card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");
                listBox.getChildren().add(card);
            }
        };

        refreshList[0].run();

        VBox mainContent = new VBox(18, headerBox, listBox);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }
}
