package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import java.util.function.Consumer;

public class UserDashboard {

    public Scene getDashboardScene(String email, Runnable backToLogin) {
        UserSidebarNavbar sidebarNavbar = new UserSidebarNavbar();
        return sidebarNavbar.getUserShellScene(email, backToLogin);
    }

    public VBox getUserDashboardView(String customerName) {
        return getUserDashboardView(customerName, category -> {
        });
    }

    public VBox getUserDashboardView(String customerName, Consumer<String> openCatalog) {
        return getUserDashboardView(customerName, openCatalog, () -> { }, () -> { });
    }

    public VBox getUserDashboardView(String customerName, Consumer<String> openCatalog,
            Runnable openDeals, Runnable openDailyBooking) {
        Label avatarLabel = new Label(customerName.substring(0, 1).toUpperCase());
        avatarLabel.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 14px; -fx-font-weight: bold;");
        StackPane avatar = new StackPane(avatarLabel);
        avatar.setPrefSize(40, 40);
        avatar.setStyle("-fx-background-color: #6845e8; -fx-background-radius: 20px;");

        Label greeting = new Label("Good evening, " + customerName + "! 🌇");
        greeting.setStyle("-fx-text-fill: #111827; -fx-font-size: 16px; -fx-font-weight: bold;");
        Label greetingText = new Label("Dinner plans? Order in minutes!");
        greetingText.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px;");
        VBox greetingTextBox = new VBox(3, greeting, greetingText);

        Label points = new Label("🌟  +15 loyalty points earned");
        points.setStyle("-fx-background-color: #fef3c7; -fx-text-fill: #b45309; -fx-background-radius: 16px; -fx-padding: 7px 10px; -fx-font-size: 9px; -fx-font-weight: bold;");
        Region greetingSpacer = new Region();
        HBox.setHgrow(greetingSpacer, Priority.ALWAYS);
        HBox greetingCard = new HBox(12, avatar, greetingTextBox, greetingSpacer, points);
        greetingCard.setAlignment(Pos.CENTER_LEFT);
        greetingCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 16px; -fx-border-color: #e5e7eb; -fx-border-radius: 16px; -fx-padding: 14px 20px;");

        Label offerTag = new Label("🚚 FREE DELIVERY OFFER");
        offerTag.setStyle("-fx-text-fill: #bbf7d0; -fx-font-size: 9px; -fx-font-weight: bold;");
        Label offerTitle = new Label("Free Delivery on Orders Above ₹299");
        offerTitle.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 20px; -fx-font-weight: bold;");
        Label offerText = new Label("Shop from nearby stores in Baner, Aundh & Hinjewadi. Use code FREEDEL.");
        offerText.setStyle("-fx-text-fill: #ecfdf5; -fx-font-size: 10px;");
        VBox offerTextBox = new VBox(6, offerTag, offerTitle, offerText);
        Button shopNowButton = new Button("Shop Now  →");
        shopNowButton.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #312e81; -fx-font-size: 10px; -fx-font-weight: bold; -fx-background-radius: 18px; -fx-padding: 10px 16px; -fx-cursor: hand;");
        shopNowButton.setOnAction(e -> openDeals.run());
        Region offerSpacer = new Region();
        HBox.setHgrow(offerTextBox, Priority.ALWAYS);
        HBox.setHgrow(offerSpacer, Priority.ALWAYS);
        HBox offerCard = new HBox(14, offerTextBox, offerSpacer, shopNowButton);
        offerCard.setAlignment(Pos.CENTER_LEFT);
        offerCard.setStyle("-fx-background-color: linear-gradient(to right, #059669, #047857); -fx-background-radius: 18px; -fx-padding: 22px;");

        Label trendingTitle = new Label("🔥  Trending Near You");
        trendingTitle.setStyle("-fx-text-fill: #111827; -fx-font-size: 15px; -fx-font-weight: bold;");
        Button seeAllTrending = new Button("See All →");
        seeAllTrending.setStyle("-fx-background-color: transparent; -fx-text-fill: #4f46e5; -fx-font-size: 9px; -fx-cursor: hand;");
        seeAllTrending.setOnAction(e -> openCatalog.accept("All Categories"));
        BorderPane trendingHeader = new BorderPane();
        trendingHeader.setLeft(trendingTitle);
        trendingHeader.setRight(seeAllTrending);
        HBox products = new HBox(8,
                UserDashboardComponents.createProductChip("🥛", "Amul Milk", "₹28"),
                UserDashboardComponents.createProductChip("🧅", "Onions", "₹32/kg"),
                UserDashboardComponents.createProductChip("💊", "Dolo 650", "₹18"),
                UserDashboardComponents.createProductChip("🍞", "Fresh Bread", "₹35"),
                UserDashboardComponents.createProductChip("🥚", "Eggs (12)", "₹84"));
        VBox trendingCard = new VBox(10, trendingHeader, products);
        trendingCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 16px; -fx-border-color: #e5e7eb; -fx-border-radius: 16px; -fx-padding: 16px;");

        Label dailyTag = new Label("DAILY AUTO-BOOKING  ·  7:00 AM MORNING DROP");
        dailyTag.setStyle("-fx-text-fill: #ddd6fe; -fx-font-size: 9px; -fx-font-weight: bold;");
        Label dailyTitle = new Label("Never run out of Milk, Bread or Daily Eggs!");
        dailyTitle.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label dailyText = new Label("Set daily or alternate day deliveries from local Pune dairies and kiranas.");
        dailyText.setStyle("-fx-text-fill: #e0e7ff; -fx-font-size: 10px;");
        VBox dailyInfo = new VBox(5, dailyTag, dailyTitle, dailyText);
        Button dailyButton = new Button("↻  Set Up Auto-Booking");
        dailyButton.setStyle("-fx-background-color: #7045e8; -fx-text-fill: #ffffff; -fx-font-size: 10px; -fx-font-weight: bold; -fx-background-radius: 9px; -fx-padding: 10px 14px; -fx-cursor: hand;");
        dailyButton.setOnAction(e -> openDailyBooking.run());
        HBox.setHgrow(dailyInfo, Priority.ALWAYS);
        HBox dailyCard = new HBox(14, new Label("🥛"), dailyInfo, dailyButton);
        dailyCard.setAlignment(Pos.CENTER_LEFT);
        dailyCard.setStyle("-fx-background-color: linear-gradient(to right, #29245f, #4934b0); -fx-background-radius: 18px; -fx-padding: 20px;");

        Label categoriesTitle = new Label("✨  Explore by Category");
        categoriesTitle.setStyle("-fx-text-fill: #111827; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label categoriesSubtitle = new Label("Direct delivery from genuine neighborhood shops in Pune");
        categoriesSubtitle.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        VBox categoriesHeading = new VBox(4, categoriesTitle, categoriesSubtitle);
        Button seeAllCategories = new Button("See All (10)  ⌄");
        seeAllCategories.setStyle("-fx-background-color: #f5f3ff; -fx-text-fill: #4f46e5; -fx-background-radius: 16px; -fx-padding: 8px 12px; -fx-font-size: 9px; -fx-font-weight: bold;");
        seeAllCategories.setOnAction(e -> openCatalog.accept("All Categories"));
        BorderPane categoriesHeader = new BorderPane();
        categoriesHeader.setLeft(categoriesHeading);
        categoriesHeader.setRight(seeAllCategories);
        VBox allStores = createCategory("🏪", "All Stores", "14 Stores", true,
                "All Categories", openCatalog);
        VBox grocery = createCategory("🛒", "Grocery", "4 Stores", false,
                "Grocery", openCatalog);
        VBox pharmacy = createCategory("💊", "Pharmacy", "2 Stores", false,
                "Pharmacy", openCatalog);
        VBox bakery = createCategory("🍞", "Bakery", "2 Stores", false,
                "Bakery", openCatalog);
        VBox electronics = createCategory("📱", "Electronics", "1 Store", false,
                "Electronics", openCatalog);
        HBox categories = new HBox(10, allStores, grocery, pharmacy, bakery, electronics);
        VBox categoryCard = new VBox(14, categoriesHeader, categories);
        categoryCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 16px; -fx-border-color: #e5e7eb; -fx-border-radius: 16px; -fx-padding: 18px;");

        VBox storesCard = UserDashboardComponents.createStoresSection();
        VBox content = new VBox(16, greetingCard, offerCard, trendingCard, dailyCard, categoryCard, storesCard);
        content.setStyle("-fx-background-color: #f7f8fc; -fx-padding: 20px 24px;");
        return content;
    }

    private VBox createCategory(String icon, String name, String count, boolean selected,
            String category, Consumer<String> openCatalog) {
        VBox card = UserDashboardComponents.createCategoryCard(icon, name, count, selected);
        card.setCursor(Cursor.HAND);
        card.setOnMouseClicked(e -> openCatalog.accept(category));
        return card;
    }
}
