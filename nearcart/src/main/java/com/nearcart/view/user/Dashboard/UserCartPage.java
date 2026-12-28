package com.nearcart.view.user.Dashboard;

import com.nearcart.config.RazorpayConfig;
import com.nearcart.controller.rider.RiderController;
import com.nearcart.controller.shopOwner.ShopController;
import com.nearcart.controller.user.UserController;
import com.nearcart.view.SplashPage;
import com.nearcart.view.rider.Dashboard.RiderData;
import com.nearcart.view.shopOwner.Dashboard.ShopData;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class UserCartPage {

    public ScrollPane getCartView() {

        Label pageHeading = new Label("Your Shopping Cart");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Review items and place your hyperlocal order");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        VBox itemsBox = new VBox(10);
        Label totalLbl = new Label("Total: ₹" + UserData.getCartTotal());
        totalLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 18px; -fx-font-weight: bold;");

        Button placeOrderBtn = new Button("Pay & Place Order →");
        placeOrderBtn.setStyle(
                "-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 10px 20px; -fx-background-radius: 8px; -fx-cursor: hand;");

        ToggleGroup payGroup = new ToggleGroup();
        RadioButton razorpayOpt = new RadioButton("💳 Pay Online (Razorpay Test Mode)");
        razorpayOpt.setToggleGroup(payGroup);
        razorpayOpt.setSelected(true);
        razorpayOpt.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");

        RadioButton codOpt = new RadioButton("💵 Cash on Delivery");
        codOpt.setToggleGroup(payGroup);
        codOpt.setStyle("-fx-text-fill: #475569; -fx-font-size: 12.5px;");

        HBox paymentMethodRow = new HBox(20, razorpayOpt, codOpt);
        paymentMethodRow.setAlignment(Pos.CENTER_LEFT);
        paymentMethodRow.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e2e8f0; -fx-border-radius: 12px; -fx-padding: 12px 18px;");

        loadCartItems(itemsBox, totalLbl, placeOrderBtn);

        placeOrderBtn.setOnAction(e -> {
            if (UserData.cartList.isEmpty()) {
                return;
            }
            int total = UserData.getCartTotal();
            String orderId = "#ORD-" + (1000 + UserData.orderList.size() + 1);

            if (razorpayOpt.isSelected()) {
                RazorpayConfig.openPaymentModal(
                        SplashPage.primaryStage,
                        total,
                        orderId,
                        UserData.customerName,
                        UserData.customerEmail,
                        UserData.customerPhone,
                        new RazorpayConfig.PaymentCallback() {
                            @Override
                            public void onSuccess(String paymentId) {
                                completeOrder(orderId, total, "Paid via Razorpay (" + paymentId + ")");
                            }

                            @Override
                            public void onCancel(String reason) {
                                Alert alert = new Alert(Alert.AlertType.WARNING);
                                alert.setTitle("Payment Cancelled");
                                alert.setHeaderText("Order was not placed");
                                alert.setContentText(reason);
                                alert.showAndWait();
                            }
                        }
                );
            } else {
                completeOrder(orderId, total, "Cash on Delivery");
            }
        });

        BorderPane checkoutBar = new BorderPane();
        checkoutBar.setLeft(totalLbl);
        checkoutBar.setRight(placeOrderBtn);
        checkoutBar.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e2e8f0; -fx-border-radius: 12px; -fx-padding: 16px 20px;");

        VBox mainContent = new VBox(18, headerBox, itemsBox, paymentMethodRow, checkoutBar);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private void loadCartItems(VBox itemsBox, Label totalLbl, Button placeOrderBtn) {
        itemsBox.getChildren().clear();
        totalLbl.setText("Total: ₹" + UserData.getCartTotal());
        placeOrderBtn.setDisable(UserData.cartList.isEmpty());

        if (UserData.cartList.isEmpty()) {
            Label emptyLbl = new Label("Your cart is empty. Browse Product Catalog to add items!");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 40px;");
            VBox emptyCard = new VBox(emptyLbl);
            emptyCard.setAlignment(Pos.CENTER);
            emptyCard.setStyle(
                    "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");
            itemsBox.getChildren().add(emptyCard);
            return;
        }

        for (int i = 0; i < UserData.cartList.size(); i++) {
            UserData.CartItem c = UserData.cartList.get(i);
            Label nameLbl = new Label(c.name + " (" + c.sizeBadge + ")");
            nameLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold;");
            Label priceLbl = new Label("₹" + c.price + " × " + c.qty + " = ₹" + (c.price * c.qty));
            priceLbl.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 12px; -fx-font-weight: bold;");

            Button minusBtn = new Button("-");
            minusBtn.setStyle("-fx-background-color: #f1f5f9; -fx-font-weight: bold; -fx-cursor: hand;");
            minusBtn.setOnAction(e -> {
                if (c.qty > 1) {
                    c.qty--;
                } else {
                    UserData.cartList.remove(c);
                }
                loadCartItems(itemsBox, totalLbl, placeOrderBtn);
                if (UserSidebarNavbar.refreshHeader != null) {
                    UserSidebarNavbar.refreshHeader.run();
                }
            });

            Button plusBtn = new Button("+");
            plusBtn.setStyle("-fx-background-color: #f1f5f9; -fx-font-weight: bold; -fx-cursor: hand;");
            plusBtn.setOnAction(e -> {
                c.qty++;
                loadCartItems(itemsBox, totalLbl, placeOrderBtn);
                if (UserSidebarNavbar.refreshHeader != null) {
                    UserSidebarNavbar.refreshHeader.run();
                }
            });

            HBox right = new HBox(8, minusBtn, new Label(String.valueOf(c.qty)), plusBtn);
            right.setAlignment(Pos.CENTER_RIGHT);

            BorderPane row = new BorderPane();
            row.setLeft(new VBox(3, nameLbl, priceLbl));
            row.setRight(right);
            row.setStyle(
                    "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 14px 18px;");
            itemsBox.getChildren().add(row);
        }
    }

    private void completeOrder(String orderId, int total, String paymentInfo) {
        String itemsText = "";
        for (int i = 0; i < UserData.cartList.size(); i++) {
            UserData.CartItem c = UserData.cartList.get(i);
            if (i > 0) {
                itemsText = itemsText + "\n";
            }
            itemsText = itemsText + "• " + c.qty + "x " + c.name;
        }

        UserData.CustomerOrder custOrder = new UserData.CustomerOrder(orderId, "Today", itemsText, total, "Placed");
        ShopData.OrderItem shopOrder = new ShopData.OrderItem(
                orderId, "Today", UserData.customerName, UserData.customerPhone,
                UserData.deliveryAddress, itemsText, total, paymentInfo, "New");
        RiderData.DeliveryTask riderTask = new RiderData.DeliveryTask(
                "TSK-" + (100 + RiderData.taskList.size() + 1), orderId,
                ShopData.storeName, ShopData.storeAddress,
                UserData.customerName, UserData.deliveryAddress, UserData.customerPhone,
                "2.0 km", 50, itemsText.replace("\n", ", "), "Available", "Just now");
        riderTask.shopLat = ShopData.storeLatNum;
        riderTask.shopLng = ShopData.storeLngNum;
        riderTask.dropLat = UserData.customerLat;
        riderTask.dropLng = UserData.customerLng;

        UserData.orderList.add(0, custOrder);
        ShopData.orderList.add(0, shopOrder);
        RiderData.taskList.add(0, riderTask);

        new UserController().saveOrder(custOrder);
        new ShopController().saveOrder(shopOrder);
        new RiderController().saveTask(riderTask);

        UserData.cartList.clear();
        if (UserSidebarNavbar.refreshHeader != null) {
            UserSidebarNavbar.refreshHeader.run();
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Order Placed");
        alert.setHeaderText(orderId + " Confirmed!");
        alert.setContentText("Your order of ₹" + total + " (" + paymentInfo + ") has been sent to " + ShopData.storeName + ".");
        alert.showAndWait();

        if (UserSidebarNavbar.goOrders != null) {
            UserSidebarNavbar.goOrders.run();
        }
    }
}
