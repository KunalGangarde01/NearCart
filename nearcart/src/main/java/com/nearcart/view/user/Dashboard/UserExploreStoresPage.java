package com.nearcart.view.user.Dashboard;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class UserExploreStoresPage {

    public VBox getExploreStoresView() {
        VBox heading = UserDashboardComponents.createPageHeading(
                "Explore Stores Near You", "Browse trusted neighborhood shops around Local Zone.");
        HBox filters = new HBox(8,
                UserDashboardComponents.createFilterButton("All Stores"),
                UserDashboardComponents.createFilterButton("Grocery"),
                UserDashboardComponents.createFilterButton("Pharmacy"),
                UserDashboardComponents.createFilterButton("Bakery"));
                
        Button viewAll = UserDashboardComponents.createFilterButton("See All Stores");
        return new VBox(16, heading, filters, UserDashboardComponents.createStoresSection(), viewAll);
    }
}
