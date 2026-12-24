package com.nearcart.view.user.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class UserSidebarNavbar {

    private final BorderPane root = new BorderPane();
    private final ScrollPane contentScroll = new ScrollPane();
    private Button activeButton;
    private Button exploreButton;
    private Button catalogButton;
    private Button dealsButton;
    private Button prescriptionButton;
    private Button dailyButton;
    private Button cartButton;
    private Button ordersButton;
    private Button zonesButton;
    private Button profileButton;
    private Button notificationsButton;
    private String customerName;

    public Scene getUserShellScene(String email, Runnable backToLogin) {
        customerName = getCustomerName(email);
        createSidebar(email, backToLogin);
        root.setTop(createTopBar());

        contentScroll.setFitToWidth(true);
        contentScroll.setStyle("-fx-background: #f5f7fa; -fx-border-color: transparent;");
        root.setCenter(contentScroll);
        root.setStyle("-fx-background-color: #f5f7fa;");
        showPage(exploreButton, new UserDashboard().getUserDashboardView(customerName,
                category -> showPage(catalogButton,
                        new UserProductCatalogPage().getProductCatalogView(category)),
                () -> dealsButton.fire(),
                () -> dailyButton.fire()));

        return new Scene(root, 1365, 850);
    }

    private VBox createSidebar(String email, Runnable backToLogin) {
        Label cartIcon = new Label("🛒");
        StackPane logoBox = new StackPane(cartIcon);
        logoBox.setPrefSize(36, 36);
        logoBox.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 18px; -fx-border-color: #e2e8f0; -fx-border-radius: 18px;");

        Label brandName = new Label("NearCart");
        brandName.setStyle("-fx-text-fill: #111827; -fx-font-size: 15px; -fx-font-weight: bold;");
        Label brandSub = new Label("HYPERLOCAL · PUNE");
        brandSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 8px; -fx-font-weight: bold;");
        VBox brandText = new VBox(1, brandName, brandSub);
        Label deliveryTime = new Label("● 15m");
        deliveryTime.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-background-radius: 14px; -fx-padding: 5px 8px; -fx-font-size: 9px; -fx-font-weight: bold;");
        HBox brandRow = new HBox(8, logoBox, brandText, deliveryTime);
        brandRow.setAlignment(Pos.CENTER_LEFT);
        brandRow.setStyle("-fx-cursor: hand;");
        brandRow.setOnMouseClicked(e -> exploreButton.fire());

        Label deliverTitle = new Label("DELIVER TO");
        deliverTitle.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px; -fx-font-weight: bold;");
        Label deliverAddress = new Label("📍  Baner Road, Pune 411045  ›");
        deliverAddress.setStyle("-fx-text-fill: #334155; -fx-font-size: 11px; -fx-font-weight: bold;");
        VBox addressCard = new VBox(5, deliverTitle, deliverAddress);
        addressCard.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 10px; -fx-border-color: #e2e8f0; -fx-border-radius: 10px; -fx-padding: 12px;");
        addressCard.setOnMouseClicked(e -> zonesButton.fire());

        Label discoverTitle = createSideTitle("DISCOVER");
        exploreButton = createMenuButton("🏪  Explore Stores");
        catalogButton = createMenuButton("⌕  Product Catalog");
        dealsButton = createMenuButton("◇  Deals & Offers     Hot");
        prescriptionButton = createMenuButton("▤  Upload Prescription");
        exploreButton.setOnAction(e -> showPage(exploreButton,
                new UserExploreStoresPage().getExploreStoresView()));
        catalogButton.setOnAction(e -> showPage(catalogButton,
                new UserProductCatalogPage().getProductCatalogView()));
        dealsButton.setOnAction(e -> showPage(dealsButton,
                new UserDealsPage().getDealsView()));
        prescriptionButton.setOnAction(e -> showPage(prescriptionButton,
                new UserPrescriptionPage().getPrescriptionView()));

        Label activityTitle = createSideTitle("MY ACTIVITY");
        dailyButton = createMenuButton("↻  Daily Auto-Booking");
        cartButton = createMenuButton("🛒  My Cart");
        ordersButton = createMenuButton("▣  Order History");
        zonesButton = createMenuButton("⌖  Delivery Zones");
        dailyButton.setOnAction(e -> showPage(dailyButton,
                new UserDailyBookingPage().getDailyBookingView()));
        cartButton.setOnAction(e -> showPage(cartButton,
                new UserCartPage().getCartView(() -> exploreButton.fire())));
        ordersButton.setOnAction(e -> showPage(ordersButton,
                new UserOrdersPage().getOrdersView()));
        zonesButton.setOnAction(e -> showPage(zonesButton,
                new UserDeliveryZonesPage().getDeliveryZonesView()));

        Label accountTitle = createSideTitle("ACCOUNT");
        profileButton = createMenuButton("♙  Profile & Settings");
        notificationsButton = createMenuButton("♧  Notifications");
        profileButton.setOnAction(e -> showPage(profileButton,
                new UserProfilePage().getProfileView(customerName, email)));
        notificationsButton.setOnAction(e -> showPage(notificationsButton,
                new UserNotificationsPage().getNotificationsView()));

        Label userName = new Label(customerName);
        userName.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 11px; -fx-font-weight: bold;");
        Label userEmail = new Label(email);
        userEmail.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px;");
        Button signOutButton = new Button("Sign Out");
        signOutButton.setOnAction(e -> {
            if (backToLogin != null) {
                backToLogin.run();
            }
        });
        signOutButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-font-size: 10px; -fx-cursor: hand;");
        Label avatar = new Label(customerName.substring(0, 1));
        StackPane avatarCircle = new StackPane(avatar);
        avatarCircle.setPrefSize(28, 28);
        avatarCircle.setStyle("-fx-background-color: #6845e8; -fx-background-radius: 14px;");
        avatar.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold;");
        HBox userRow = new HBox(8, avatarCircle, new VBox(2, userName, userEmail), signOutButton);
        userRow.setAlignment(Pos.CENTER_LEFT);
        userRow.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 10px; -fx-padding: 9px;");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        VBox sidebar = new VBox(10, brandRow, addressCard, discoverTitle,
                exploreButton, catalogButton, dealsButton, prescriptionButton,
                activityTitle, dailyButton, cartButton, ordersButton, zonesButton,
                accountTitle, profileButton, notificationsButton, spacer, userRow);
        sidebar.setPrefWidth(248);
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-padding: 16px 14px; -fx-border-color: #e5e7eb; -fx-border-width: 0 1px 0 0;");
        root.setLeft(sidebar);
        return sidebar;
    }

    private HBox createTopBar() {
        TextField searchField = new TextField();
        searchField.setPromptText("⌕  Search local stores, groceries, medicines, snacks...");
        searchField.setPrefHeight(44);
        searchField.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 22px; -fx-border-color: #e2e8f0; -fx-border-radius: 22px; -fx-padding: 10px 16px; -fx-font-size: 12px; -fx-font-family: 'Segoe UI';");
        searchField.setOnAction(e -> showPage(catalogButton,
                new UserProductCatalogPage().getProductCatalogView(
                        "All Categories", false, searchField.getText().trim())));
        HBox.setHgrow(searchField, Priority.ALWAYS);

        Label deliveryBadge = new Label("⚡ 15-Min Delivery Guarantee");
        deliveryBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #047857; -fx-background-radius: 18px; -fx-padding: 9px 13px; -fx-font-size: 10px; -fx-font-weight: bold;");
        Button topNotificationsButton = new Button("🔔");
        topNotificationsButton.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #475569; -fx-font-size: 11px; -fx-background-radius: 18px; -fx-border-color: #e5e7eb; -fx-border-radius: 18px; -fx-padding: 8px 10px; -fx-cursor: hand;");
        topNotificationsButton.setOnAction(e -> notificationsButton.fire());
        Button topCartButton = new Button("🛒  Cart");
        topCartButton.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold; -fx-background-radius: 20px; -fx-padding: 9px 16px; -fx-cursor: hand;");
        topCartButton.setOnAction(e -> cartButton.fire());

        HBox rightButtons = new HBox(12, deliveryBadge, topNotificationsButton, topCartButton);
        rightButtons.setAlignment(Pos.CENTER_RIGHT);
        HBox topBar = new HBox(18, searchField, rightButtons);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #ffffff; -fx-padding: 14px 24px; -fx-border-color: #e2e8f0; -fx-border-width: 0 0 1px 0;");
        topBar.setPrefHeight(76);
        return topBar;
    }

    private String getCustomerName(String email) {
        if (email == null || email.trim().isEmpty()) {
            return "Customer";
        }
        int atPosition = email.indexOf("@");
        String name = atPosition > 0 ? email.substring(0, atPosition) : email;
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    private Label createSideTitle(String text) {
        Label title = new Label(text);
        title.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px; -fx-font-weight: bold; -fx-padding: 4px 5px 0 5px;");
        return title;
    }

    private Button createMenuButton(String text) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        setMenuButtonStyle(button, false);
        button.setOnMouseEntered(e -> {
            if (button != activeButton) {
                button.setStyle("-fx-background-color: #eaf6ee; -fx-text-fill: #087443; -fx-background-radius: 9px; -fx-font-size: 13px; -fx-font-family: 'Segoe UI'; -fx-padding: 9px; -fx-cursor: hand;");
            }
        });
        button.setOnMouseExited(e -> {
            if (button != activeButton) {
                setMenuButtonStyle(button, false);
            }
        });
        return button;
    }

    private void setMenuButtonStyle(Button button, boolean selected) {
        if (selected) {
            button.setStyle("-fx-background-color: #eaf6ee; -fx-text-fill: #087443; -fx-background-radius: 9px; -fx-border-color: #138a45; -fx-border-width: 0 0 0 3px; -fx-border-radius: 9px; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI'; -fx-padding: 9px; -fx-cursor: hand;");
        } else {
            button.setStyle("-fx-background-color: transparent; -fx-text-fill: #475569; -fx-background-radius: 9px; -fx-font-size: 13px; -fx-font-family: 'Segoe UI'; -fx-padding: 9px; -fx-cursor: hand;");
        }
    }

    private void showPage(Button selectedButton, VBox page) {
        if (activeButton != null) {
            setMenuButtonStyle(activeButton, false);
        }
        activeButton = selectedButton;
        setMenuButtonStyle(activeButton, true);
        contentScroll.setContent(page);
        contentScroll.setVvalue(0);
    }
}
