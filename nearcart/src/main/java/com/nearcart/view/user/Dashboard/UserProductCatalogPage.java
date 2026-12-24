package com.nearcart.view.user.Dashboard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.UnaryOperator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class UserProductCatalogPage {

    public VBox getProductCatalogView() {
        return getProductCatalogView("All Categories", false, "");
    }

    public VBox getProductCatalogView(String selectedCategory) {
        return getProductCatalogView(selectedCategory, false, "");
    }

    public VBox getDealsView() {
        return getProductCatalogView("All Categories", true, "");
    }

    public VBox getProductCatalogView(String selectedCategory, boolean offersOnly, String initialSearch) {
        List<ProductItem> products = createProducts();

        TextField searchField = new TextField();
        searchField.setPromptText("⌕  Search products across all nearby stores...");
        searchField.setText(initialSearch);
        searchField.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 14px; -fx-border-color: #e2e8f0; -fx-border-radius: 14px; -fx-padding: 14px 16px; -fx-font-size: 13px; -fx-font-family: 'Segoe UI';");
        searchField.focusedProperty().addListener((observable, wasFocused, isFocused) ->
                searchField.setStyle(isFocused
                        ? "-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 14px; -fx-border-color: #138a45; -fx-border-radius: 14px; -fx-padding: 14px 16px; -fx-font-size: 13px; -fx-font-family: 'Segoe UI';"
                        : "-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 14px; -fx-border-color: #e2e8f0; -fx-border-radius: 14px; -fx-padding: 14px 16px; -fx-font-size: 13px; -fx-font-family: 'Segoe UI';"));

        Label filterTitle = new Label("⚲  Filters");
        filterTitle.setStyle("-fx-text-fill: #172033; -fx-font-size: 16px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        Button resetButton = new Button("Reset all");
        resetButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #138a45; -fx-font-size: 11px; -fx-font-family: 'Segoe UI'; -fx-cursor: hand;");
        HBox filterHeader = new HBox(filterTitle, resetButton);
        filterHeader.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(filterTitle, Priority.ALWAYS);

        ComboBox<String> categoryBox = new ComboBox<String>();
        categoryBox.getItems().addAll("All Categories", "Grocery", "Fresh Produce",
                "Pharmacy", "Bakery", "Dairy", "Household", "Electronics");
        if (categoryBox.getItems().contains(selectedCategory)) {
            categoryBox.setValue(selectedCategory);
        } else {
            categoryBox.setValue("All Categories");
        }
        categoryBox.setMaxWidth(Double.MAX_VALUE);
        categoryBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 4px; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';");

        TextField minPriceField = createPriceField("Min");
        TextField maxPriceField = createPriceField("Max");
        Label toLabel = new Label("to");
        toLabel.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';");
        HBox priceFields = new HBox(7, minPriceField, toLabel, maxPriceField);
        priceFields.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(minPriceField, Priority.ALWAYS);
        HBox.setHgrow(maxPriceField, Priority.ALWAYS);

        TextField brandField = new TextField();
        brandField.setPromptText("e.g. Amul, Tata");
        brandField.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 10px; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';");
        brandField.focusedProperty().addListener((observable, wasFocused, isFocused) ->
                brandField.setStyle(isFocused
                        ? "-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 8px; -fx-border-color: #138a45; -fx-border-radius: 8px; -fx-padding: 10px; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';"
                        : "-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 10px; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';"));
        CheckBox inStockOnly = new CheckBox("In-stock only");
        inStockOnly.setStyle("-fx-text-fill: #475569; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';");

        VBox filters = new VBox(10,
                filterHeader,
                createFilterLabel("CATEGORY"), categoryBox,
                createFilterLabel("PRICE RANGE (₹)"), priceFields,
                createFilterLabel("BRAND NAME"), brandField,
                inStockOnly);
        filters.setPadding(new Insets(16));
        filters.setPrefWidth(264);
        filters.setMinWidth(240);
        filters.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 16px; -fx-border-color: #e2e8f0; -fx-border-radius: 16px; -fx-effect: dropshadow(gaussian, rgba(23, 32, 51, 0.05), 12, 0, 0, 3);");

        Label resultCount = new Label();
        resultCount.setStyle("-fx-text-fill: #172033; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        Label sortLabel = new Label("Sort by:");
        sortLabel.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';");
        ComboBox<String> sortBox = new ComboBox<String>();
        sortBox.getItems().addAll("Relevance", "Price: Low to High", "Price: High to Low");
        sortBox.setValue("Relevance");
        sortBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 3px; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';");
        HBox sortRow = new HBox(8, sortLabel, sortBox);
        sortRow.setAlignment(Pos.CENTER_RIGHT);

        HBox resultsHeader = new HBox(resultCount, sortRow);
        resultsHeader.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(resultCount, Priority.ALWAYS);

        FlowPane productGrid = new FlowPane(16, 16);
        productGrid.setAlignment(Pos.TOP_LEFT);
        productGrid.widthProperty().addListener((observable, oldWidth, newWidth) ->
                resizeProductCards(productGrid, newWidth.doubleValue()));
        Label emptyMessage = new Label("No products match your search. Try changing your filters.");
        emptyMessage.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: 'Segoe UI'; -fx-padding: 18px;");

        Runnable refreshProducts = () -> {
            List<ProductItem> matchingProducts = filterProducts(
                    products, searchField.getText(), categoryBox.getValue(),
                    brandField.getText(), minPriceField.getText(),
                    maxPriceField.getText(), inStockOnly.isSelected(), offersOnly);

            if ("Price: Low to High".equals(sortBox.getValue())) {
                matchingProducts.sort(Comparator.comparingDouble(product -> product.price));
            } else if ("Price: High to Low".equals(sortBox.getValue())) {
                matchingProducts.sort((first, second) -> Double.compare(second.price, first.price));
            }

            resultCount.setText(matchingProducts.size() + " products found");
            productGrid.getChildren().clear();
            for (ProductItem product : matchingProducts) {
                productGrid.getChildren().add(createProductCard(product));
            }
            if (matchingProducts.isEmpty()) {
                productGrid.getChildren().add(emptyMessage);
            }
            resizeProductCards(productGrid, productGrid.getWidth());
        };

        searchField.textProperty().addListener((observable, oldValue, newValue) -> refreshProducts.run());
        brandField.textProperty().addListener((observable, oldValue, newValue) -> refreshProducts.run());
        minPriceField.textProperty().addListener((observable, oldValue, newValue) -> refreshProducts.run());
        maxPriceField.textProperty().addListener((observable, oldValue, newValue) -> refreshProducts.run());
        categoryBox.setOnAction(e -> refreshProducts.run());
        inStockOnly.setOnAction(e -> refreshProducts.run());
        sortBox.setOnAction(e -> refreshProducts.run());
        resetButton.setOnAction(e -> {
            searchField.clear();
            categoryBox.setValue("All Categories");
            minPriceField.clear();
            maxPriceField.clear();
            brandField.clear();
            inStockOnly.setSelected(false);
            sortBox.setValue("Relevance");
            refreshProducts.run();
        });

        VBox results = new VBox(12, resultsHeader, productGrid);
        HBox.setHgrow(results, Priority.ALWAYS);
        HBox contentRow = new HBox(16, filters, results);
        contentRow.setAlignment(Pos.TOP_LEFT);

        Label pageTitle = new Label(offersOnly ? "Deals & Offers" : "Product Catalog");
        pageTitle.setStyle("-fx-text-fill: #172033; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        Label pageSubtitle = new Label(offersOnly ? "Browse products with offers from nearby stores."
                : "Search products across all nearby stores.");
        pageSubtitle.setStyle("-fx-text-fill: #64748b; -fx-font-size: 13px; -fx-font-family: 'Segoe UI';");
        VBox pageHeading = new VBox(4, pageTitle, pageSubtitle);
        VBox page = new VBox(16, pageHeading, searchField, contentRow);
        page.setStyle("-fx-background-color: #f5f7fa; -fx-padding: 24px 28px;");
        refreshProducts.run();
        return page;
    }

    private List<ProductItem> createProducts() {
        List<ProductItem> products = new ArrayList<ProductItem>();
        products.add(new ProductItem("🥛", "Amul Milk", "Amul", "Fresh Basket",
                "500 ml", "Dairy", 28, 30, true));
        products.add(new ProductItem("🧅", "Onions", "Local Produce", "Daily Needs Kirana",
                "1 kg", "Fresh Produce", 32, 38, true));
        products.add(new ProductItem("💊", "Dolo 650", "Micro Labs", "Baner Medical Store",
                "15 tablets", "Pharmacy", 18, 20, true));
        products.add(new ProductItem("🍞", "Fresh Bread", "Harvest", "New Sunrise Grocery",
                "400 g", "Bakery", 35, 40, true));
        products.add(new ProductItem("🥚", "Eggs (12)", "Farm Fresh", "Fresh Basket",
                "12 pieces", "Dairy", 84, 90, true));
        products.add(new ProductItem("🧂", "Tata Salt", "Tata", "Fresh Basket",
                "1 kg · Iodised", "Grocery", 24, 26, true));
        products.add(new ProductItem("🌾", "Aashirvaad Atta", "Aashirvaad", "Daily Needs Kirana",
                "5 kg", "Grocery", 270, 285, true));
        products.add(new ProductItem("🧴", "Dettol Handwash", "Dettol", "New Sunrise Grocery",
                "200 ml", "Household", 75, 0, false));
        return products;
    }

    private List<ProductItem> filterProducts(List<ProductItem> products, String search,
            String category, String brand, String minPrice, String maxPrice, boolean inStockOnly,
            boolean offersOnly) {
        String searchText = search.trim().toLowerCase();
        String brandText = brand.trim().toLowerCase();
        double minimum = minPrice.isEmpty() ? 0 : Double.parseDouble(minPrice);
        double maximum = maxPrice.isEmpty() ? Double.MAX_VALUE : Double.parseDouble(maxPrice);
        List<ProductItem> matchingProducts = new ArrayList<ProductItem>();

        for (ProductItem product : products) {
            boolean matchesSearch = product.name.toLowerCase().contains(searchText)
                    || product.brand.toLowerCase().contains(searchText)
                    || product.store.toLowerCase().contains(searchText);
            boolean matchesCategory = "All Categories".equals(category)
                    || product.category.equals(category);
            boolean matchesBrand = product.brand.toLowerCase().contains(brandText);
            boolean matchesPrice = product.price >= minimum && product.price <= maximum;
            boolean matchesStock = !inStockOnly || product.inStock;
            boolean matchesOffer = !offersOnly || product.oldPrice > product.price;

            if (matchesSearch && matchesCategory && matchesBrand && matchesPrice
                    && matchesStock && matchesOffer) {
                matchingProducts.add(product);
            }
        }
        return matchingProducts;
    }

    private TextField createPriceField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        UnaryOperator<TextFormatter.Change> numbersOnly = change ->
                change.getControlNewText().matches("\\d*") ? change : null;
        field.setTextFormatter(new TextFormatter<String>(numbersOnly));
        field.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 10px; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';");
        field.focusedProperty().addListener((observable, wasFocused, isFocused) ->
                field.setStyle(isFocused
                        ? "-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 8px; -fx-border-color: #138a45; -fx-border-radius: 8px; -fx-padding: 10px; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';"
                        : "-fx-background-color: #ffffff; -fx-text-fill: #172033; -fx-prompt-text-fill: #94a3b8; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 10px; -fx-font-size: 11px; -fx-font-family: 'Segoe UI';"));
        HBox.setHgrow(field, Priority.ALWAYS);
        return field;
    }

    private Label createFilterLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: #475569; -fx-font-size: 10px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI'; -fx-padding: 4px 0 0 0;");
        return label;
    }

    private VBox createProductCard(ProductItem product) {
        Label productIcon = new Label(product.icon);
        productIcon.setStyle("-fx-font-size: 48px;");
        StackPane image = new StackPane(productIcon);
        image.setMinHeight(130);
        image.setPrefHeight(130);
        image.setMaxHeight(130);
        image.setStyle("-fx-background-color: #f0f2f7; -fx-background-radius: 15px 15px 0 0;");

        Label store = new Label("⌂  " + product.store);
        store.setStyle("-fx-text-fill: #087443; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        Label brand = new Label(product.brand.toUpperCase());
        brand.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        Label name = new Label(product.name);
        name.setWrapText(true);
        name.setMinHeight(36);
        name.setMaxHeight(36);
        name.setStyle("-fx-text-fill: #172033; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        Label size = new Label(product.size);
        size.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: 'Segoe UI';");

        Label price = new Label("₹" + formatPrice(product.price));
        price.setStyle("-fx-text-fill: #172033; -fx-font-size: 16px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        HBox priceRow = new HBox(8, price);
        priceRow.setAlignment(Pos.CENTER_LEFT);
        if (product.oldPrice > product.price) {
            Label oldPrice = new Label("₹" + formatPrice(product.oldPrice));
            oldPrice.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px; -fx-strikethrough: true; -fx-font-family: 'Segoe UI';");
            priceRow.getChildren().add(oldPrice);
        }
        if (product.oldPrice > product.price) {
            double discount = Math.round((product.oldPrice - product.price) * 100 / product.oldPrice);
            Label offerBadge = new Label(discount + "% OFF");
            offerBadge.setStyle("-fx-background-color: #e8f8ef; -fx-text-fill: #078449; -fx-background-radius: 12px; -fx-padding: 5px 7px; -fx-font-size: 9px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
            priceRow.getChildren().add(offerBadge);
        }

        Button addButton = new Button(product.inStock ? "+  Add" : "Out of stock");
        addButton.setDisable(!product.inStock);
        String addButtonStyle = product.inStock
                ? "-fx-background-color: #138a45; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI'; -fx-background-radius: 10px; -fx-padding: 8px 13px; -fx-cursor: hand;"
                : "-fx-background-color: #e2e8f0; -fx-text-fill: #64748b; -fx-font-size: 10px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI'; -fx-background-radius: 10px; -fx-padding: 8px 10px;";
        addButton.setStyle(addButtonStyle);
        addButton.setOnMouseEntered(e -> {
            if (product.inStock) {
                addButton.setStyle("-fx-background-color: #087443; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI'; -fx-background-radius: 10px; -fx-padding: 8px 13px; -fx-cursor: hand;");
            }
        });
        addButton.setOnMouseExited(e -> addButton.setStyle(addButtonStyle));
        addButton.setOnAction(e -> addButton.setText("✓  Added"));
        HBox priceAndButton = new HBox(priceRow, addButton);
        priceAndButton.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(priceRow, Priority.ALWAYS);

        Button compareButton = new Button("Compare nearby store prices  →");
        compareButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #138a45; -fx-font-size: 10px; -fx-font-family: 'Segoe UI'; -fx-padding: 0; -fx-cursor: hand;");
        compareButton.setOnMouseEntered(e ->
                compareButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #087443; -fx-underline: true; -fx-font-size: 10px; -fx-font-family: 'Segoe UI'; -fx-padding: 0; -fx-cursor: hand;"));
        compareButton.setOnMouseExited(e ->
                compareButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #138a45; -fx-font-size: 10px; -fx-font-family: 'Segoe UI'; -fx-padding: 0; -fx-cursor: hand;"));
        VBox details = new VBox(7, store, brand, name, size, priceAndButton, compareButton);
        details.setPadding(new Insets(14));
        details.setPrefHeight(220);
        details.setMinHeight(220);
        details.setMaxHeight(220);

        VBox card = new VBox(image, details);
        card.setPrefWidth(240);
        card.setPrefHeight(350);
        card.setMinHeight(350);
        card.setMaxHeight(350);
        String cardStyle = "-fx-background-color: #ffffff; -fx-background-radius: 15px; -fx-border-color: #e2e8f0; -fx-border-radius: 15px; -fx-effect: dropshadow(gaussian, rgba(23, 32, 51, 0.05), 10, 0, 0, 2);";
        card.setStyle(cardStyle);
        card.setOnMouseEntered(e ->
                card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 15px; -fx-border-color: #d4e7d9; -fx-border-radius: 15px; -fx-effect: dropshadow(gaussian, rgba(23, 32, 51, 0.12), 14, 0, 0, 4);"));
        card.setOnMouseExited(e -> card.setStyle(cardStyle));
        return card;
    }

    private void resizeProductCards(FlowPane productGrid, double availableWidth) {
        int columns = availableWidth >= 760 ? 3 : availableWidth >= 500 ? 2 : 1;
        double cardWidth = Math.max(180, (availableWidth - 16 * (columns - 1)) / columns);
        for (Node node : productGrid.getChildren()) {
            if (node instanceof VBox) {
                ((VBox) node).setPrefWidth(cardWidth);
            }
        }
    }

    private String formatPrice(double price) {
        if (price == Math.rint(price)) {
            return String.valueOf((int) price);
        }
        return String.valueOf(price);
    }

    private static class ProductItem {
        private final String icon;
        private final String name;
        private final String brand;
        private final String store;
        private final String size;
        private final String category;
        private final double price;
        private final double oldPrice;
        private final boolean inStock;

        private ProductItem(String icon, String name, String brand, String store,
                String size, String category, double price, double oldPrice, boolean inStock) {
            this.icon = icon;
            this.name = name;
            this.brand = brand;
            this.store = store;
            this.size = size;
            this.category = category;
            this.price = price;
            this.oldPrice = oldPrice;
            this.inStock = inStock;
        }
    }
}
