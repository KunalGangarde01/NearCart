package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class UserCartPage {

    public VBox getCartView() {
        return getCartView(() -> { });
    }

    public VBox getCartView(Runnable browseStores) {
        VBox emptyCart = new VBox(12);
        emptyCart.setAlignment(Pos.CENTER);
        emptyCart.setMinHeight(360);

        Label cartIcon = new Label("🛒");
        cartIcon.setStyle("-fx-font-size: 42px;");
        Label title = new Label("Your shopping cart is empty");
        title.setStyle("-fx-text-fill: #111827; -fx-font-size: 19px; -fx-font-weight: bold;");
        Label description = new Label(
                "Explore top local stores in your area and add fresh groceries or daily essentials.");
        description.setWrapText(true);
        description.setMaxWidth(420);
        description.setAlignment(Pos.CENTER);
        description.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        Button browseButton = new Button("Browse Nearby Stores");
        browseButton.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold; -fx-background-radius: 9px; -fx-padding: 10px 16px; -fx-cursor: hand;");
        browseButton.setOnAction(e -> browseStores.run());
        emptyCart.getChildren().addAll(cartIcon, title, description, browseButton);
        emptyCart.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 14px; -fx-border-color: #e5e7eb; -fx-border-radius: 14px; -fx-padding: 30px;");
        return new VBox(16, UserDashboardComponents.createPageHeading(
                "My Cart", "Your selected items from neighborhood stores."), emptyCart);
    }
}
