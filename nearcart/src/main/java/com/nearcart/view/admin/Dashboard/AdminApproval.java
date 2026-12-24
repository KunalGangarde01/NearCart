package com.nearcart.view.admin.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AdminApproval {

    public ScrollPane getApprovalView() {

        Label pageHeading = new Label("KYC & Partner Approvals");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Review and approve new shop owner and delivery rider registrations");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        VBox listBox = new VBox(12);

        Runnable[] refreshList = new Runnable[1];
        refreshList[0] = () -> {
            listBox.getChildren().clear();
            if (AdminData.approvalList.isEmpty()) {
                Label emptyLbl = new Label("No pending KYC approval requests.");
                emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 40px;");
                VBox emptyCard = new VBox(emptyLbl);
                emptyCard.setAlignment(Pos.CENTER);
                emptyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");
                listBox.getChildren().add(emptyCard);
                return;
            }

            for (int i = 0; i < AdminData.approvalList.size(); i++) {
                AdminData.ApprovalItem item = AdminData.approvalList.get(i);
                listBox.getChildren().add(createApprovalCard(item, refreshList[0]));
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

    private BorderPane createApprovalCard(AdminData.ApprovalItem item, Runnable onUpdate) {
        Label typeBadge = new Label(item.type);
        typeBadge.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px;");

        Label statusBadge = new Label(item.status);
        statusBadge.setStyle("-fx-background-color: #fffbeb; -fx-text-fill: #d97706; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 3px 10px; -fx-background-radius: 12px;");

        HBox tags = new HBox(8, typeBadge, statusBadge);
        tags.setAlignment(Pos.CENTER_LEFT);

        Label nameLbl = new Label(item.name);
        nameLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold;");
        Label infoLbl = new Label(item.ownerOrVehicle + "  •  " + item.area);
        infoLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");

        VBox left = new VBox(6, tags, nameLbl, infoLbl);

        HBox right = new HBox(8);
        right.setAlignment(Pos.CENTER_RIGHT);

        if (item.status.equals("Pending")) {
            Button approveBtn = new Button("✓ Approve");
            approveBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
            approveBtn.setOnAction(e -> {
                item.status = "Approved";
                onUpdate.run();
                if (AdminSideNavBar.refreshSidebar != null) AdminSideNavBar.refreshSidebar.run();
            });

            Button rejectBtn = new Button("✕ Reject");
            rejectBtn.setStyle("-fx-background-color: #fef2f2; -fx-text-fill: #dc2626; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-border-color: #fecaca; -fx-border-radius: 8px; -fx-cursor: hand;");
            rejectBtn.setOnAction(e -> {
                item.status = "Rejected";
                onUpdate.run();
                if (AdminSideNavBar.refreshSidebar != null) AdminSideNavBar.refreshSidebar.run();
            });

            right.getChildren().addAll(approveBtn, rejectBtn);
        }

        BorderPane card = new BorderPane();
        card.setLeft(left);
        card.setRight(right);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");
        return card;
    }
}
