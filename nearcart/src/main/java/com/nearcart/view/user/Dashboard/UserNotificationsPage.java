package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class UserNotificationsPage {

    public VBox getNotificationsView() {
        VBox heading = UserDashboardComponents.createPageHeading(
                "Notifications", "Updates about your orders and nearby stores.");
        Label icon = new Label("♧");
        icon.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 34px;");
        Label title = new Label("You're all caught up");
        title.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label message = new Label("New order updates and offers will appear here.");
        message.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        VBox emptyState = new VBox(10, icon, title, message);
        emptyState.setAlignment(Pos.CENTER);
        emptyState.setMinHeight(320);
        emptyState.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 14px; -fx-border-color: #e5e7eb; -fx-border-radius: 14px; -fx-padding: 24px;");
        return new VBox(16, heading, emptyState);
    }
}
