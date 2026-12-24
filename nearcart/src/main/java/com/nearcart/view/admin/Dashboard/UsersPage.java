package com.nearcart.view.admin.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class UsersPage {

    public ScrollPane getUserPageView() {

        Label pageHeading = new Label("Platform Users Directory");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("View and manage registered customers, shop owners, and delivery riders");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        TextField searchField = new TextField();
        searchField.setPromptText("Search users by name, role, or email...");
        searchField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 8px 14px; -fx-font-size: 12.5px;");

        HBox tableHeader = new HBox(10,
                createHeaderLbl("Name", 220),
                createHeaderLbl("Role", 150),
                createHeaderLbl("Email", 230),
                createHeaderLbl("Phone", 150),
                createHeaderLbl("Status", 120),
                createHeaderLbl("Action", 120)
        );
        tableHeader.setAlignment(Pos.CENTER_LEFT);
        tableHeader.setStyle("-fx-padding: 10px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0;");

        VBox tableRows = new VBox();

        Runnable[] refreshTable = new Runnable[1];
        refreshTable[0] = () -> {
            tableRows.getChildren().clear();
            String q = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase();
            int shown = 0;

            for (int i = 0; i < AdminData.userList.size(); i++) {
                AdminData.UserItem u = AdminData.userList.get(i);
                if (q.isEmpty() || u.name.toLowerCase().contains(q) || u.role.toLowerCase().contains(q) || u.email.toLowerCase().contains(q)) {
                    tableRows.getChildren().add(createUserRow(u, refreshTable[0]));
                    shown++;
                }
            }

            if (shown == 0) {
                Label emptyLbl = new Label("No users registered yet.");
                emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 32px;");
                tableRows.getChildren().add(emptyLbl);
            }
        };

        searchField.textProperty().addListener((obs, o, n) -> refreshTable[0].run());
        refreshTable[0].run();

        VBox tableCard = new VBox(tableHeader, tableRows);
        tableCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");

        VBox mainContent = new VBox(18, headerBox, searchField, tableCard);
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

    private HBox createUserRow(AdminData.UserItem u, Runnable onUpdate) {
        Label nameLbl = new Label(u.name);
        nameLbl.setPrefWidth(220);
        nameLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");

        Label roleLbl = new Label(u.role);
        roleLbl.setPrefWidth(150);
        roleLbl.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 12px; -fx-font-weight: bold;");

        Label emailLbl = new Label(u.email);
        emailLbl.setPrefWidth(230);
        emailLbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

        Label phoneLbl = new Label(u.phone);
        phoneLbl.setPrefWidth(150);
        phoneLbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

        Label statusLbl = new Label(u.status);
        statusLbl.setPrefWidth(120);
        statusLbl.setStyle(u.status.equals("Active")
                ? "-fx-text-fill: #059669; -fx-font-size: 11.5px; -fx-font-weight: bold;"
                : "-fx-text-fill: #dc2626; -fx-font-size: 11.5px; -fx-font-weight: bold;");

        Button toggleBtn = new Button(u.status.equals("Active") ? "Block" : "Unblock");
        toggleBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #475569; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 6px; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-cursor: hand;");
        toggleBtn.setOnAction(e -> {
            u.status = u.status.equals("Active") ? "Blocked" : "Active";
            onUpdate.run();
        });

        HBox row = new HBox(10, nameLbl, roleLbl, emailLbl, phoneLbl, statusLbl, toggleBtn);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-padding: 12px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-background-color: #ffffff;");
        return row;
    }
}
