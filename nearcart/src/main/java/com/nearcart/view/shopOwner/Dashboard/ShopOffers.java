package com.nearcart.view.shopOwner.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ShopOffers {

    private boolean showActiveTab = true;

    private VBox tabActivePromotions;
    private VBox tabExpired;
    private Label tab1Text = new Label("Active Promotions");
    private Label tab1Count = new Label("0");
    private Label tab2Text = new Label("Expired / Archived");
    private Label tab2Count = new Label("0");

    private VBox offersListContainer = new VBox(12);
    private VBox createFormBox = new VBox(12);

    private TextField codeField = new TextField();
    private TextField titleField = new TextField();
    private TextField discountField = new TextField();
    private TextField minOrderField = new TextField();
    private TextField validTillField = new TextField();
    private Label formErrorLabel = new Label();

    public ScrollPane getShopOffersView() {

        // 1. HEADER SECTION
        Label pageHeading = new Label("Promotional Offers & Discounts");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");

        Label pageSubHeading = new Label("Drive local store sales by publishing percentage discounts, coupons, and BOGO deals");
        pageSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");

        VBox titleBox = new VBox(2, pageHeading, pageSubHeading);

        Button createPromoBtn = new Button("+ Create Promo Offer");
        createPromoBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 16px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");
        createPromoBtn.setOnAction(e -> {
            boolean nextVisible = !createFormBox.isVisible();
            createFormBox.setVisible(nextVisible);
            createFormBox.setManaged(nextVisible);
        });

        BorderPane headerRow = new BorderPane();
        headerRow.setLeft(titleBox);
        headerRow.setRight(createPromoBtn);

        // Create Offer Form (Hidden initially)
        buildCreateOfferForm();
        createFormBox.setVisible(false);
        createFormBox.setManaged(false);

        // 2. TABS SECTION
        HBox tab1Content = new HBox(6, tab1Text, tab1Count);
        tab1Content.setAlignment(Pos.CENTER_LEFT);
        tabActivePromotions = new VBox(6, tab1Content);
        tabActivePromotions.setOnMouseClicked(e -> {
            showActiveTab = true;
            refreshOffers();
        });

        HBox tab2Content = new HBox(6, tab2Text, tab2Count);
        tab2Content.setAlignment(Pos.CENTER_LEFT);
        tabExpired = new VBox(6, tab2Content);
        tabExpired.setOnMouseClicked(e -> {
            showActiveTab = false;
            refreshOffers();
        });

        HBox tabsRow = new HBox(20, tabActivePromotions, tabExpired);
        tabsRow.setAlignment(Pos.CENTER_LEFT);
        tabsRow.setStyle("-fx-border-color: #e2e8f0; -fx-border-width: 0 0 1px 0;");

        // 3. OFFERS LIST AREA
        refreshOffers();

        VBox mainContent = new VBox(16, headerRow, createFormBox, tabsRow, offersListContainer);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");

        return scroll;
    }

    private void buildCreateOfferForm() {
        Label formHeading = new Label("Create New Promo Offer");
        formHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        String inputStyle = "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 7px 10px; -fx-font-size: 12px;";
        codeField.setPromptText("Coupon Code (e.g. SAVE20)");
        codeField.setStyle(inputStyle);
        titleField.setPromptText("Offer Title (e.g. Weekend Grocery Deal)");
        titleField.setStyle(inputStyle);
        discountField.setPromptText("Discount (e.g. 20% OFF)");
        discountField.setStyle(inputStyle);
        minOrderField.setPromptText("Min Order (e.g. Min order ₹399)");
        minOrderField.setStyle(inputStyle);
        validTillField.setPromptText("Valid Till (e.g. 31 Jan 2027)");
        validTillField.setStyle(inputStyle);

        HBox row1 = new HBox(10, codeField, titleField);
        HBox.setHgrow(codeField, Priority.ALWAYS);
        HBox.setHgrow(titleField, Priority.ALWAYS);

        HBox row2 = new HBox(10, discountField, minOrderField, validTillField);
        HBox.setHgrow(discountField, Priority.ALWAYS);
        HBox.setHgrow(minOrderField, Priority.ALWAYS);
        HBox.setHgrow(validTillField, Priority.ALWAYS);

        formErrorLabel.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 11.5px; -fx-font-weight: bold;");
        formErrorLabel.setVisible(false);
        formErrorLabel.setManaged(false);

        Button publishBtn = new Button("Publish Offer");
        publishBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 16px; -fx-background-radius: 8px; -fx-cursor: hand;");
        publishBtn.setOnAction(e -> {
            String code = codeField.getText().trim().toUpperCase();
            String title = titleField.getText().trim();
            String discount = discountField.getText().trim();
            String minOrder = minOrderField.getText().trim();
            String validTill = validTillField.getText().trim();

            if (code.isEmpty() || title.isEmpty() || discount.isEmpty()) {
                formErrorLabel.setText("Please fill in Coupon Code, Title, and Discount.");
                formErrorLabel.setVisible(true);
                formErrorLabel.setManaged(true);
                return;
            }
            if (minOrder.isEmpty()) minOrder = "No min order";
            if (validTill.isEmpty()) validTill = "31 Dec 2026";

            ShopData.offerList.add(0, new ShopData.OfferItem(code, title, discount, minOrder, validTill, 0, true));

            codeField.clear();
            titleField.clear();
            discountField.clear();
            minOrderField.clear();
            validTillField.clear();
            formErrorLabel.setVisible(false);
            formErrorLabel.setManaged(false);
            createFormBox.setVisible(false);
            createFormBox.setManaged(false);

            showActiveTab = true;
            refreshOffers();
        });

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
        cancelBtn.setOnAction(e -> {
            createFormBox.setVisible(false);
            createFormBox.setManaged(false);
        });

        HBox btnRow = new HBox(10, publishBtn, cancelBtn);
        btnRow.setAlignment(Pos.CENTER_RIGHT);

        createFormBox.getChildren().setAll(formHeading, row1, row2, formErrorLabel, btnRow);
        createFormBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #c7d2fe; -fx-border-radius: 12px; -fx-padding: 16px;");
    }

    private void refreshOffers() {
        tab1Count.setText(String.valueOf(ShopData.getActiveOfferCount()));
        tab2Count.setText(String.valueOf(ShopData.getExpiredOfferCount()));

        if (showActiveTab) {
            tab1Text.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");
            tab1Count.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 7px; -fx-background-radius: 10px; -fx-font-family: System;");
            tabActivePromotions.setStyle("-fx-border-color: #4f46e5; -fx-border-width: 0 0 2px 0; -fx-padding: 0 8px 8px 8px; -fx-cursor: hand;");

            tab2Text.setStyle("-fx-text-fill: #64748b; -fx-font-size: 13px; -fx-font-weight: 500; -fx-font-family: System;");
            tab2Count.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 7px; -fx-background-radius: 10px; -fx-font-family: System;");
            tabExpired.setStyle("-fx-padding: 0 8px 8px 8px; -fx-cursor: hand;");
        } else {
            tab1Text.setStyle("-fx-text-fill: #64748b; -fx-font-size: 13px; -fx-font-weight: 500; -fx-font-family: System;");
            tab1Count.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 7px; -fx-background-radius: 10px; -fx-font-family: System;");
            tabActivePromotions.setStyle("-fx-padding: 0 8px 8px 8px; -fx-cursor: hand;");

            tab2Text.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");
            tab2Count.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 7px; -fx-background-radius: 10px; -fx-font-family: System;");
            tabExpired.setStyle("-fx-border-color: #4f46e5; -fx-border-width: 0 0 2px 0; -fx-padding: 0 8px 8px 8px; -fx-cursor: hand;");
        }

        offersListContainer.getChildren().clear();
        int count = 0;
        for (int i = 0; i < ShopData.offerList.size(); i++) {
            ShopData.OfferItem offer = ShopData.offerList.get(i);
            if (offer.isActive == showActiveTab) {
                offersListContainer.getChildren().add(createOfferCard(offer));
                count++;
            }
        }

        if (count == 0) {
            Label emptyLbl = new Label(showActiveTab ? "No active promotions. Click '+ Create Promo Offer' to add one!" : "No expired or archived promotions.");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 40px;");
            VBox emptyBox = new VBox(emptyLbl);
            emptyBox.setAlignment(Pos.CENTER);
            emptyBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");
            offersListContainer.getChildren().add(emptyBox);
        }
    }

    private BorderPane createOfferCard(ShopData.OfferItem offer) {
        Label codeBadge = new Label(offer.code);
        codeBadge.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 6px; -fx-border-color: #c7d2fe; -fx-border-radius: 6px;");

        Label discountBadge = new Label(offer.discountText);
        discountBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 12px;");

        HBox topTags = new HBox(8, codeBadge, discountBadge);
        topTags.setAlignment(Pos.CENTER_LEFT);

        Label titleLbl = new Label(offer.title);
        titleLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        Label detailsLbl = new Label(offer.minOrderText + "  •  Valid till " + offer.validTill + "  •  " + offer.usedCount + " redemptions");
        detailsLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px; -fx-font-family: System;");

        VBox leftBox = new VBox(6, topTags, titleLbl, detailsLbl);

        Button toggleBtn = new Button(offer.isActive ? "Archive" : "Reactivate");
        toggleBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #475569; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-cursor: hand;");
        toggleBtn.setOnAction(e -> {
            offer.isActive = !offer.isActive;
            refreshOffers();
        });

        Button deleteBtn = new Button("Delete");
        deleteBtn.setStyle("-fx-background-color: #fef2f2; -fx-text-fill: #dc2626; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-border-color: #fecaca; -fx-border-radius: 8px; -fx-cursor: hand;");
        deleteBtn.setOnAction(e -> {
            ShopData.offerList.remove(offer);
            refreshOffers();
        });

        HBox rightBtns = new HBox(8, toggleBtn, deleteBtn);
        rightBtns.setAlignment(Pos.CENTER_RIGHT);

        BorderPane card = new BorderPane();
        card.setLeft(leftBox);
        card.setRight(rightBtns);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");
        return card;
    }
}
