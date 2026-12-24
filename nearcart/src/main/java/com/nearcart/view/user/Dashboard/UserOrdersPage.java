package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import java.util.List;

public class UserOrdersPage {

    public VBox getOrdersView() {
        VBox heading = UserDashboardComponents.createPageHeading(
                "Order History", "View updates and details for your recent orders.");
        ComboBox<String> statusFilter = new ComboBox<>();
        statusFilter.getItems().addAll("All Orders", "In Progress", "Delivered");
        statusFilter.setValue("All Orders");
        statusFilter.setStyle("-fx-background-color: #ffffff; -fx-font-size: 10px;");
        HBox filters = new HBox(8, new Label("Filter by status:"), statusFilter);
        filters.setAlignment(Pos.CENTER_LEFT);
        VBox orders = new VBox(10);
        List<OrderDetails> orderList = new ArrayList<>();
        orderList.add(new OrderDetails("NC-2048", "Fresh Organic Hub", "Today, 6:20 PM", "On the way", "₹428"));
        orderList.add(new OrderDetails("NC-1982", "Daily Needs Kirana", "Yesterday, 9:15 AM", "Delivered", "₹216"));
        orderList.add(new OrderDetails("NC-1944", "Baner Medical Store", "18 Dec, 4:30 PM", "Delivered", "₹156"));
        Runnable updateOrders = () -> {
            orders.getChildren().clear();
            for (OrderDetails order : orderList) {
                boolean inProgress = order.state.equals("On the way");
                String selected = statusFilter.getValue();
                if (selected.equals("All Orders")
                        || (selected.equals("In Progress") && inProgress)
                        || (selected.equals("Delivered") && !inProgress)) {
                    orders.getChildren().add(createOrder(
                            order.number, order.store, order.date, order.state, order.total));
                }
            }
            if (orders.getChildren().isEmpty()) {
                Label empty = new Label("No orders match this status.");
                empty.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");
                orders.getChildren().add(empty);
            }
        };
        statusFilter.setOnAction(e -> updateOrders.run());
        updateOrders.run();
        return new VBox(16, heading, filters, orders);
    }

    private static class OrderDetails {
        private final String number;
        private final String store;
        private final String date;
        private final String state;
        private final String total;

        private OrderDetails(String number, String store, String date, String state, String total) {
            this.number = number;
            this.store = store;
            this.date = date;
            this.state = state;
            this.total = total;
        }
    }

    private HBox createOrder(String orderNumber, String store, String date, String state, String total) {
        Label orderId = new Label(orderNumber);
        orderId.setStyle("-fx-text-fill: #111827; -fx-font-size: 11px; -fx-font-weight: bold;");
        Label storeName = new Label(store);
        storeName.setStyle("-fx-text-fill: #334155; -fx-font-size: 10px;");
        Label orderDate = new Label(date);
        orderDate.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px;");
        VBox details = new VBox(4, orderId, storeName, orderDate);

        Label status = new Label(state);
        status.setStyle(state.equals("Delivered")
                ? "-fx-background-color: #ecfdf5; -fx-text-fill: #047857; -fx-background-radius: 14px; -fx-padding: 6px 9px; -fx-font-size: 9px; -fx-font-weight: bold;"
                : "-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 14px; -fx-padding: 6px 9px; -fx-font-size: 9px; -fx-font-weight: bold;");
        Label price = new Label(total);
        price.setStyle("-fx-text-fill: #111827; -fx-font-size: 11px; -fx-font-weight: bold;");
        HBox row = new HBox(14, details, status, price);
        row.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(details, javafx.scene.layout.Priority.ALWAYS);
        row.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 14px;");
        return row;
    }
}
