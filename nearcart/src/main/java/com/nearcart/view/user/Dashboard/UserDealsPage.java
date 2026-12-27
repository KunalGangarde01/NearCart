package com.nearcart.view.user.Dashboard;

import com.nearcart.view.shopOwner.Dashboard.ShopData;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class UserDealsPage {

    public ScrollPane getDealsView() {

        Label pageHeading = new Label("Deals & Store Offers");
        pageHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label pageSub = new Label("Active promo codes published by " + ShopData.storeName);
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        VBox headerBox = new VBox(3, pageHeading, pageSub);

        VBox listBox = new VBox(12);
        int shown = 0;

        for (int i = 0; i < ShopData.offerList.size(); i++) {
            ShopData.OfferItem o = ShopData.offerList.get(i);
            if (o.isActive) {
                Label codeBadge = new Label(o.code);
                codeBadge.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 6px;");
                Label discBadge = new Label(o.discountText);
                discBadge.setStyle("-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 10px; -fx-background-radius: 12px;");
                HBox tags = new HBox(8, codeBadge, discBadge);

                Label titleLbl = new Label(o.title);
                titleLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 14px; -fx-font-weight: bold;");
                Label subLbl = new Label(o.minOrderText + " • Valid till " + o.validTill);
                subLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px;");

                VBox left = new VBox(6, tags, titleLbl, subLbl);
                BorderPane card = new BorderPane();
                card.setLeft(left);
                card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px; -fx-padding: 16px 20px;");
                listBox.getChildren().add(card);
                shown++;
            }
        }

        if (shown == 0) {
            Label emptyLbl = new Label("No active deals or promo offers right now.");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 40px;");
            VBox emptyCard = new VBox(emptyLbl);
            emptyCard.setAlignment(Pos.CENTER);
            emptyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");
            listBox.getChildren().add(emptyCard);
        }

        VBox mainContent = new VBox(18, headerBox, listBox);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }
}
