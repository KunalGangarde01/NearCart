package com.nearcart.view.shopOwner.Dashboard;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ShopReviews {

    private int selectedStarFilter = 0; // 0 = All
    private VBox reviewsCardsBox = new VBox(12);

    private Button filterAllBtn;
    private Button filter5Btn;
    private Button filter4Btn;

    private final String activeFilterStyle = "-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 16px; -fx-cursor: hand;";
    private final String normalFilterStyle = "-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 16px; -fx-cursor: hand;";

    public ScrollPane getShopReviewsView() {

        // 1. PAGE HEADER
        Label pageHeading = new Label("Customer Reviews & Ratings");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");

        Label pageSubHeading = new Label("Track customer satisfaction, feedback ratings, and verified buyer delivery comments");
        pageSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");

        VBox headerBox = new VBox(3, pageHeading, pageSubHeading);

        int totalReviews = ShopData.reviewList.size();
        int sumStars = 0;
        int fiveStarCount = 0;
        for (int i = 0; i < totalReviews; i++) {
            int r = ShopData.reviewList.get(i).rating;
            sumStars += r;
            if (r == 5) fiveStarCount++;
        }
        String avgText = totalReviews == 0 ? "0.0 ★" : String.format("%.1f ★", (double) sumStars / totalReviews);
        String fivePct = totalReviews == 0 ? "0%" : ((fiveStarCount * 100) / totalReviews) + "%";

        // 2. RATING SUMMARY CARDS (3 Cards)
        Label c1Title = new Label("AVERAGE RATING");
        c1Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c1Val = new Label(avgText);
        c1Val.setStyle("-fx-text-fill: #d97706; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c1Sub = new Label("Based on " + totalReviews + " customer ratings");
        c1Sub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-family: System;");
        VBox card1 = new VBox(6, c1Title, c1Val, c1Sub);
        card1.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card1, Priority.ALWAYS);

        Label c2Title = new Label("5-STAR SATISFACTION");
        c2Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c2Val = new Label(fivePct);
        c2Val.setStyle("-fx-text-fill: #059669; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c2Sub = new Label(fiveStarCount + " five-star reviews");
        c2Sub.setStyle("-fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox card2 = new VBox(6, c2Title, c2Val, c2Sub);
        card2.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card2, Priority.ALWAYS);

        Label c3Title = new Label("STORE REPUTATION");
        c3Title.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c3Val = new Label(totalReviews == 0 ? "No Reviews" : "Verified");
        c3Val.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 26px; -fx-font-weight: bold; -fx-font-family: System;");
        Label c3Sub = new Label(ShopData.branchName);
        c3Sub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-family: System;");
        VBox card3 = new VBox(6, c3Title, c3Val, c3Sub);
        card3.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 18px;");
        HBox.setHgrow(card3, Priority.ALWAYS);

        HBox statsRow = new HBox(16, card1, card2, card3);

        // 3. REVIEWS LIST CARD
        Label reviewsTitle = new Label("Latest Customer Feedback");
        reviewsTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");
        Label reviewsSub = new Label("Verified reviews linked to recent deliveries");
        reviewsSub.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");
        VBox reviewsHeaderLeft = new VBox(2, reviewsTitle, reviewsSub);

        filterAllBtn = new Button("All Reviews");
        filter5Btn = new Button("5 ★ Only");
        filter4Btn = new Button("4 ★ Only");

        filterAllBtn.setOnAction(e -> {
            selectedStarFilter = 0;
            refreshReviews();
        });
        filter5Btn.setOnAction(e -> {
            selectedStarFilter = 5;
            refreshReviews();
        });
        filter4Btn.setOnAction(e -> {
            selectedStarFilter = 4;
            refreshReviews();
        });

        HBox filterBtns = new HBox(8, filterAllBtn, filter5Btn, filter4Btn);
        filterBtns.setAlignment(Pos.CENTER_RIGHT);

        BorderPane reviewsTopBar = new BorderPane();
        reviewsTopBar.setLeft(reviewsHeaderLeft);
        reviewsTopBar.setRight(filterBtns);

        refreshReviews();

        VBox reviewsListBox = new VBox(14, reviewsTopBar, reviewsCardsBox);
        reviewsListBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 20px;");

        VBox mainContent = new VBox(18, headerBox, statsRow, reviewsListBox);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");

        return scroll;
    }

    private void refreshReviews() {
        filterAllBtn.setStyle(selectedStarFilter == 0 ? activeFilterStyle : normalFilterStyle);
        filter5Btn.setStyle(selectedStarFilter == 5 ? activeFilterStyle : normalFilterStyle);
        filter4Btn.setStyle(selectedStarFilter == 4 ? activeFilterStyle : normalFilterStyle);

        reviewsCardsBox.getChildren().clear();
        for (int i = 0; i < ShopData.reviewList.size(); i++) {
            ShopData.ReviewItem rev = ShopData.reviewList.get(i);
            if (selectedStarFilter == 0 || rev.rating == selectedStarFilter) {
                reviewsCardsBox.getChildren().add(createReviewCard(rev));
            }
        }
    }

    private VBox createReviewCard(ShopData.ReviewItem rev) {
        Label avatar = new Label(rev.avatarLetter);
        avatar.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold;");
        StackPane avatarBox = new StackPane(avatar);
        avatarBox.setPrefSize(32, 32);
        avatarBox.setStyle("-fx-background-color: " + rev.avatarColor + "; -fx-background-radius: 16px;");

        Label nameLbl = new Label(rev.customerName);
        nameLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");

        String starText = rev.rating == 5 ? "5 ★★★★★" : "4 ★★★★☆";
        Label starBadge = new Label(starText);
        starBadge.setStyle("-fx-background-color: #fef3c7; -fx-text-fill: #d97706; -fx-font-size: 10px; -fx-font-weight: bold; -fx-padding: 2px 6px; -fx-background-radius: 4px; -fx-font-family: System;");

        HBox userMeta = new HBox(8, nameLbl, starBadge);
        userMeta.setAlignment(Pos.CENTER_LEFT);

        Label orderDetails = new Label(rev.orderTag);
        orderDetails.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10.5px; -fx-font-family: System;");

        VBox userBox = new VBox(2, userMeta, orderDetails);

        HBox leftHeader = new HBox(10, avatarBox, userBox);
        leftHeader.setAlignment(Pos.CENTER_LEFT);

        Label dateLbl = new Label(rev.date);
        dateLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-font-family: System;");

        BorderPane cardHeader = new BorderPane();
        cardHeader.setLeft(leftHeader);
        cardHeader.setRight(dateLbl);

        Label commentLbl = new Label(rev.comment);
        commentLbl.setWrapText(true);
        commentLbl.setStyle("-fx-text-fill: #334155; -fx-font-size: 12px; -fx-font-family: System;");

        VBox reviewCard = new VBox(8, cardHeader, commentLbl);

        if (rev.ownerReply != null && !rev.ownerReply.isEmpty()) {
            Label replyHeader = new Label("Store Owner Reply:");
            replyHeader.setStyle("-fx-text-fill: #4f46e5; -fx-font-size: 10.5px; -fx-font-weight: bold;");
            Label replyText = new Label(rev.ownerReply);
            replyText.setWrapText(true);
            replyText.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 11.5px;");
            VBox replyBox = new VBox(2, replyHeader, replyText);
            replyBox.setStyle("-fx-background-color: #eef2ff; -fx-background-radius: 6px; -fx-padding: 8px 10px;");
            reviewCard.getChildren().add(replyBox);
        } else {
            TextField replyField = new TextField();
            replyField.setPromptText("Write a reply to " + rev.customerName + "...");
            replyField.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-padding: 5px 10px; -fx-font-size: 11.5px;");
            HBox.setHgrow(replyField, Priority.ALWAYS);

            Button sendReplyBtn = new Button("Reply");
            sendReplyBtn.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 6px 14px; -fx-background-radius: 6px; -fx-cursor: hand;");
            sendReplyBtn.setOnAction(e -> {
                String text = replyField.getText().trim();
                if (!text.isEmpty()) {
                    rev.ownerReply = text;
                    refreshReviews();
                }
            });

            HBox replyRow = new HBox(8, replyField, sendReplyBtn);
            replyRow.setAlignment(Pos.CENTER_LEFT);
            reviewCard.getChildren().add(replyRow);
        }

        reviewCard.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-border-color: #f1f5f9; -fx-border-radius: 8px; -fx-padding: 14px;");
        return reviewCard;
    }
}
