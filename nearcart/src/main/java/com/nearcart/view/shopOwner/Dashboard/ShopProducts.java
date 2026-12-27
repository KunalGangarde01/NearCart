package com.nearcart.view.shopOwner.Dashboard;

import com.nearcart.config.CloudinaryConfig;
import com.nearcart.controller.admin.AdminController;
import com.nearcart.controller.shopOwner.ShopController;
import com.nearcart.view.admin.Dashboard.AdminData;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;

public class ShopProducts {

    private VBox tableRows = new VBox();
    private TextField searchField = new TextField();
    private ComboBox<String> categoryBox = new ComboBox<>();
    private VBox formBox = new VBox(12);
    private ShopData.ProductItem editingItem = null;

    // Form fields for Add / Edit
    private Label formTitleLabel = new Label("Add New Product");
    private TextField nameInput = new TextField();
    private TextField brandInput = new TextField();
    private ComboBox<String> catInput = new ComboBox<>();
    private TextField sizeInput = new TextField();
    private TextField variantInput = new TextField();
    private TextField priceInput = new TextField();
    private TextField mrpInput = new TextField();
    private TextField stockInput = new TextField();
    private Label formErrorLabel = new Label();
    private String uploadedImageUrl = "";
    private Label imgStatusLabel = new Label("No image selected");

    public ScrollPane getShopProductsView() {

        // 1. HEADER SECTION
        Label pageHeading = new Label("Product Catalog & Inventory");
        pageHeading.setStyle(
                "-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");

        Label pageSubHeading = new Label("Manage stock, listings, pricing, and exact size variants for your store");
        pageSubHeading.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");

        VBox titleBox = new VBox(2, pageHeading, pageSubHeading);

        Button quickPickBtn = new Button("⚡ Quick Add from Admin List");
        quickPickBtn.setStyle(
                "-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 14px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");

        Button addProductBtn = new Button("+ Add New Product");
        addProductBtn.setStyle(
                "-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 16px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-font-family: System;");

        HBox headerBtns = new HBox(10, quickPickBtn, addProductBtn);
        headerBtns.setAlignment(Pos.CENTER_RIGHT);

        BorderPane headerRow = new BorderPane();
        headerRow.setLeft(titleBox);
        headerRow.setRight(headerBtns);

        // Quick Add from Admin Master Catalog Panel (Hidden initially)
        VBox quickPickBox = new VBox(12);
        quickPickBox.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #a7f3d0; -fx-border-radius: 12px; -fx-padding: 16px;");
        quickPickBox.setVisible(false);
        quickPickBox.setManaged(false);

        Label qpTitle = new Label("Select Product from Admin Master Catalog");
        qpTitle.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");
        Button closeQpBtn = new Button("Close");
        closeQpBtn.setStyle(
                "-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 6px; -fx-cursor: hand;");
        closeQpBtn.setOnAction(e -> {
            quickPickBox.setVisible(false);
            quickPickBox.setManaged(false);
        });
        BorderPane qpTop = new BorderPane();
        qpTop.setLeft(qpTitle);
        qpTop.setRight(closeQpBtn);

        TextField qpSearch = new TextField();
        qpSearch.setPromptText("Search admin items...");
        qpSearch.setStyle(
                "-fx-background-color: #f8fafc; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 6px 12px; -fx-font-size: 12px;");
        HBox.setHgrow(qpSearch, Priority.ALWAYS);

        ComboBox<String> qpCat = new ComboBox<>();
        qpCat.getItems().addAll("All Categories", "Grocery", "Dairy", "Snacks", "Beverages", "Household",
                "Personal Care", "Fruits & Veg", "Pharmacy");
        qpCat.setValue("All Categories");
        qpCat.setStyle(
                "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-font-size: 12px;");

        HBox qpFilterRow = new HBox(10, qpSearch, qpCat);
        VBox qpListBox = new VBox(8);

        Runnable[] refreshQuickPick = new Runnable[1];
        refreshQuickPick[0] = () -> {
            qpListBox.getChildren().clear();
            String q = qpSearch.getText() == null ? "" : qpSearch.getText().trim().toLowerCase();
            String cat = qpCat.getValue();
            int shown = 0;

            for (int i = 0; i < AdminData.masterCatalogList.size(); i++) {
                AdminData.MasterItem m = AdminData.masterCatalogList.get(i);
                boolean matchQ = q.isEmpty() || m.name.toLowerCase().contains(q) || m.brand.toLowerCase().contains(q);
                boolean matchC = cat.equals("All Categories") || m.category.equalsIgnoreCase(cat);
                if (matchQ && matchC) {
                    Label itemInfo = new Label(m.name + " (" + m.brand + " • " + m.sizeBadge + " " + m.variant
                            + ")  —  " + m.category + "  •  ₹" + m.price);
                    itemInfo.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");

                    TextField qtyField = new TextField("10");
                    qtyField.setPrefWidth(50);
                    qtyField.setStyle(
                            "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-padding: 3px 6px; -fx-font-size: 12px;");

                    Button selectBtn = new Button("+ Add to Shop");
                    selectBtn.setStyle(
                            "-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 6px; -fx-cursor: hand;");
                    selectBtn.setOnAction(ev -> {
                        int qty = 10;
                        try {
                            qty = Integer.parseInt(qtyField.getText().trim());
                        } catch (NumberFormatException ignored) {
                        }
                        String st = qty <= 0 ? "Out of Stock" : "Active";
                        ShopData.ProductItem added = new ShopData.ProductItem(m.name, m.brand, m.category, m.sizeBadge,
                                m.variant, m.price, m.mrp, qty, st, m.imageUrl);
                        ShopData.productList.add(0, added);
                        new ShopController().saveProduct(added);
                        refreshTable();
                        if (ShopSidebarNavbar.refreshSidebar != null) {
                            ShopSidebarNavbar.refreshSidebar.run();
                        }
                        selectBtn.setText("✓ Added");
                        selectBtn.setStyle(
                                "-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 5px 12px; -fx-background-radius: 6px;");
                    });

                    HBox right = new HBox(8, new Label("Qty:"), qtyField, selectBtn);
                    right.setAlignment(Pos.CENTER_RIGHT);

                    BorderPane row = new BorderPane();
                    row.setLeft(itemInfo);
                    row.setRight(right);
                    row.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8px; -fx-padding: 8px 12px;");
                    qpListBox.getChildren().add(row);
                    shown++;
                }
            }

            if (shown == 0) {
                Label emptyQp = new Label(
                        "No items in Admin Master Catalog yet. Ask Admin to add items in Item Catalog.");
                emptyQp.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-padding: 12px;");
                qpListBox.getChildren().add(emptyQp);
            }
        };

        qpSearch.textProperty().addListener((obs, o, n) -> refreshQuickPick[0].run());
        qpCat.setOnAction(e -> refreshQuickPick[0].run());

        quickPickBox.getChildren().addAll(qpTop, qpFilterRow, qpListBox);

        quickPickBtn.setOnAction(e -> {
            new AdminController().loadMasterCatalog();
            refreshQuickPick[0].run();
            boolean show = !quickPickBox.isVisible();
            quickPickBox.setVisible(show);
            quickPickBox.setManaged(show);
        });

        addProductBtn.setOnAction(e -> {
            editingItem = null;
            formTitleLabel.setText("Add New Product");
            clearForm();
            formBox.setVisible(true);
            formBox.setManaged(true);
        });

        // Inline Add/Edit Form (Hidden initially)
        buildProductForm();
        formBox.setVisible(false);
        formBox.setManaged(false);

        // 2. SEARCH & FILTER ROW
        Label searchIcon = new Label("🔍");
        searchIcon.setStyle("-fx-text-fill: #94a3b8;");

        searchField.setPromptText("Search by product name, brand, or size...");
        searchField.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #1e293b; -fx-font-size: 12.5px; -fx-font-family: System;");
        HBox.setHgrow(searchField, Priority.ALWAYS);
        searchField.textProperty().addListener((obs, oldVal, newVal) -> refreshTable());

        HBox searchBar = new HBox(8, searchIcon, searchField);
        searchBar.setAlignment(Pos.CENTER_LEFT);
        searchBar.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 6px 14px;");
        HBox.setHgrow(searchBar, Priority.ALWAYS);

        categoryBox.getItems().addAll("All Categories", "Grocery", "Dairy", "Snacks", "Beverages", "Household",
                "Personal Care");
        categoryBox.setValue("All Categories");
        categoryBox.setStyle(
                "-fx-background-color: #ffffff; -fx-font-size: 12.5px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 3px 8px; -fx-cursor: hand;");
        categoryBox.setOnAction(e -> refreshTable());

        HBox filterRow = new HBox(14, searchBar, categoryBox);
        filterRow.setAlignment(Pos.CENTER_LEFT);

        // 3. TABLE HEADER ROW
        Label thProduct = createHeaderLbl("Product", 240);
        Label thCategory = createHeaderLbl("Category", 140);
        Label thVariant = createHeaderLbl("Size / Variant", 180);
        Label thPrice = createHeaderLbl("Price / MRP", 130);
        Label thStock = createHeaderLbl("Stock Quantity", 140);
        Label thStatus = createHeaderLbl("Listing Status", 130);
        Label thActions = createHeaderLbl("Actions", 100);

        HBox tableHeader = new HBox(10, thProduct, thCategory, thVariant, thPrice, thStock, thStatus, thActions);
        tableHeader.setAlignment(Pos.CENTER_LEFT);
        tableHeader.setStyle("-fx-padding: 10px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0;");

        // 4. TABLE ROWS
        refreshTable();

        VBox tableCard = new VBox(tableHeader, tableRows);
        tableCard.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");

        VBox mainContent = new VBox(18, headerRow, quickPickBox, formBox, filterRow, tableCard);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");

        return scroll;
    }

    private void buildProductForm() {
        formTitleLabel.setStyle(
                "-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        String inputStyle = "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 7px 10px; -fx-font-size: 12px;";
        nameInput.setPromptText("Product Name (e.g. Amul Butter)");
        nameInput.setStyle(inputStyle);
        HBox.setHgrow(nameInput, Priority.ALWAYS);

        brandInput.setPromptText("Brand (e.g. AMUL)");
        brandInput.setStyle(inputStyle);
        HBox.setHgrow(brandInput, Priority.ALWAYS);

        catInput.getItems().addAll("Grocery", "Dairy", "Snacks", "Beverages", "Household", "Personal Care");
        catInput.setValue("Grocery");
        catInput.setStyle(
                "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 3px 6px; -fx-font-size: 12px;");

        sizeInput.setPromptText("Size (e.g. 500 g)");
        sizeInput.setStyle(inputStyle);

        variantInput.setPromptText("Variant (e.g. Salted)");
        variantInput.setStyle(inputStyle);

        priceInput.setPromptText("Selling Price (₹)");
        priceInput.setStyle(inputStyle);

        mrpInput.setPromptText("MRP (₹)");
        mrpInput.setStyle(inputStyle);

        stockInput.setPromptText("Stock Qty");
        stockInput.setStyle(inputStyle);

        HBox row1 = new HBox(10, nameInput, brandInput, catInput);
        HBox row2 = new HBox(10, sizeInput, variantInput, priceInput, mrpInput, stockInput);
        HBox.setHgrow(sizeInput, Priority.ALWAYS);
        HBox.setHgrow(variantInput, Priority.ALWAYS);
        HBox.setHgrow(priceInput, Priority.ALWAYS);
        HBox.setHgrow(mrpInput, Priority.ALWAYS);
        HBox.setHgrow(stockInput, Priority.ALWAYS);

        Button uploadImgBtn = new Button("📷 Choose Product Image");
        uploadImgBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-border-color: #c7d2fe; -fx-border-radius: 8px; -fx-cursor: hand;");
        imgStatusLabel.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px;");
        uploadImgBtn.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Select Product Image");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.webp"));
            File selected = chooser.showOpenDialog(uploadImgBtn.getScene().getWindow());
            if (selected != null) {
                imgStatusLabel.setText("Uploading to Cloudinary...");
                new Thread(() -> {
                    String url = CloudinaryConfig.uploadFile(selected);
                    Platform.runLater(() -> {
                        if (url != null) {
                            uploadedImageUrl = url;
                            imgStatusLabel.setText("✓ Uploaded: " + selected.getName());
                        } else {
                            imgStatusLabel.setText("Upload failed. Check internet/preset.");
                        }
                    });
                }).start();
            }
        });
        HBox row3 = new HBox(10, uploadImgBtn, imgStatusLabel);
        row3.setAlignment(Pos.CENTER_LEFT);

        formErrorLabel.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 11.5px; -fx-font-weight: bold;");
        formErrorLabel.setVisible(false);
        formErrorLabel.setManaged(false);

        Button saveBtn = new Button("Save Product");
        saveBtn.setStyle(
                "-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 16px; -fx-background-radius: 8px; -fx-cursor: hand;");
        saveBtn.setOnAction(e -> saveProductForm());

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle(
                "-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");
        cancelBtn.setOnAction(e -> {
            formBox.setVisible(false);
            formBox.setManaged(false);
        });

        HBox btnRow = new HBox(10, saveBtn, cancelBtn);
        btnRow.setAlignment(Pos.CENTER_RIGHT);

        formBox.getChildren().setAll(formTitleLabel, row1, row2, row3, formErrorLabel, btnRow);
        formBox.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #c7d2fe; -fx-border-radius: 12px; -fx-padding: 16px;");
    }

    private void clearForm() {
        nameInput.clear();
        brandInput.clear();
        catInput.setValue("Grocery");
        sizeInput.clear();
        variantInput.clear();
        priceInput.clear();
        mrpInput.clear();
        stockInput.clear();
        uploadedImageUrl = "";
        imgStatusLabel.setText("No image selected");
        formErrorLabel.setVisible(false);
        formErrorLabel.setManaged(false);
    }

    private void saveProductForm() {
        String name = nameInput.getText().trim();
        String brand = brandInput.getText().trim().toUpperCase();
        String cat = catInput.getValue();
        String size = sizeInput.getText().trim();
        String variant = variantInput.getText().trim();

        if (name.isEmpty() || brand.isEmpty() || size.isEmpty()) {
            formErrorLabel.setText("Please enter product name, brand, and size.");
            formErrorLabel.setVisible(true);
            formErrorLabel.setManaged(true);
            return;
        }

        int price;
        int mrp;
        int stock;
        try {
            price = Integer.parseInt(priceInput.getText().trim());
            mrp = Integer.parseInt(mrpInput.getText().trim());
            stock = Integer.parseInt(stockInput.getText().trim());
        } catch (NumberFormatException ex) {
            formErrorLabel.setText("Price, MRP, and Stock must be valid numbers.");
            formErrorLabel.setVisible(true);
            formErrorLabel.setManaged(true);
            return;
        }

        if (variant.isEmpty())
            variant = "(Standard)";
        if (!variant.startsWith("("))
            variant = "(" + variant + ")";
        String status = stock <= 0 ? "Out of Stock" : "Active";

        if (editingItem == null) {
            ShopData.ProductItem newItem = new ShopData.ProductItem(name, brand, cat, size, variant, price, mrp, stock,
                    status, uploadedImageUrl);
            ShopData.productList.add(0, newItem);
            new ShopController().saveProduct(newItem);
        } else {
            editingItem.name = name;
            editingItem.brand = brand;
            editingItem.category = cat;
            editingItem.sizeBadge = size;
            editingItem.variant = variant;
            editingItem.price = price;
            editingItem.mrp = mrp;
            editingItem.stock = stock;
            editingItem.status = status;
            editingItem.imageUrl = uploadedImageUrl;
            new ShopController().saveProduct(editingItem);
        }

        formBox.setVisible(false);
        formBox.setManaged(false);
        refreshTable();
        if (ShopSidebarNavbar.refreshSidebar != null) {
            ShopSidebarNavbar.refreshSidebar.run();
        }
    }

    private void refreshTable() {
        tableRows.getChildren().clear();
        String query = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase();
        String selectedCat = categoryBox.getValue() == null ? "All Categories" : categoryBox.getValue();

        int shown = 0;
        for (int i = 0; i < ShopData.productList.size(); i++) {
            ShopData.ProductItem item = ShopData.productList.get(i);

            boolean matchesSearch = query.isEmpty()
                    || item.name.toLowerCase().contains(query)
                    || item.brand.toLowerCase().contains(query)
                    || item.sizeBadge.toLowerCase().contains(query)
                    || item.variant.toLowerCase().contains(query);

            boolean matchesCat = selectedCat.equals("All Categories") || item.category.equalsIgnoreCase(selectedCat);

            if (matchesSearch && matchesCat) {
                tableRows.getChildren().add(createProductRow(item));
                shown++;
            }
        }

        if (shown == 0) {
            Label emptyLbl = new Label("No matching products found.");
            emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 24px;");
            tableRows.getChildren().add(emptyLbl);
        }
    }

    private Label createHeaderLbl(String text, double width) {
        Label lbl = new Label(text);
        lbl.setPrefWidth(width);
        lbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold; -fx-font-family: System;");
        return lbl;
    }

    private HBox createProductRow(ShopData.ProductItem item) {
        // Product Name & Brand
        StackPane iconBox = new StackPane();
        iconBox.setPrefSize(36, 36);
        iconBox.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 6px; -fx-border-color: #e2e8f0; -fx-border-radius: 6px;");
        if (item.imageUrl != null && !item.imageUrl.isEmpty()) {
            iconBox.getChildren().add(new ImageView(CloudinaryConfig.getFastImage(item.imageUrl, 32, 32)));
        } else {
            iconBox.getChildren().add(new Label("📦"));
        }

        Label lblName = new Label(item.name);
        lblName.setStyle(
                "-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label lblBrand = new Label(item.brand);
        lblBrand.setStyle(
                "-fx-text-fill: #94a3b8; -fx-font-size: 10px; -fx-font-weight: bold; -fx-font-family: System;");
        VBox metaBox = new VBox(1, lblName, lblBrand);

        HBox productCol = new HBox(10, iconBox, metaBox);
        productCol.setAlignment(Pos.CENTER_LEFT);
        productCol.setPrefWidth(240);

        // Category
        Label lblCategory = new Label(item.category);
        lblCategory.setPrefWidth(140);
        lblCategory.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-family: System;");

        // Variant
        Label badgeLabel = new Label(item.sizeBadge);
        badgeLabel.setStyle(
                "-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-padding: 2px 6px; -fx-background-radius: 4px; -fx-font-family: System;");
        Label variantLabel = new Label(item.variant);
        variantLabel.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px; -fx-font-family: System;");
        HBox variantCol = new HBox(6, badgeLabel, variantLabel);
        variantCol.setAlignment(Pos.CENTER_LEFT);
        variantCol.setPrefWidth(180);

        // Price
        Label lblPrice = new Label("₹" + item.price);
        lblPrice.setStyle(
                "-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold; -fx-font-family: System;");
        Label lblMrp = new Label("₹" + item.mrp);
        lblMrp.setStyle(
                "-fx-text-fill: #94a3b8; -fx-font-size: 10.5px; -fx-strikethrough: true; -fx-font-family: System;");
        VBox priceCol = new VBox(1, lblPrice, lblMrp);
        priceCol.setPrefWidth(130);

        // Stock
        TextField stockField = new TextField(String.valueOf(item.stock));
        stockField.setPrefWidth(55);
        stockField.setStyle(
                "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-padding: 3px 6px; -fx-font-size: 12px; -fx-text-fill: #1e293b;");

        Label warnIcon = new Label("⚠");
        warnIcon.setStyle("-fx-text-fill: #f59e0b; -fx-font-size: 13px;");
        warnIcon.setVisible(item.stock <= 5);

        Label statusBadge = new Label(item.status);
        updateStatusBadgeStyle(statusBadge, item.stock);

        stockField.setOnAction(e -> {
            try {
                int newStock = Integer.parseInt(stockField.getText().trim());
                if (newStock < 0)
                    newStock = 0;
                item.stock = newStock;
                item.status = newStock == 0 ? "Out of Stock" : "Active";
                warnIcon.setVisible(newStock <= 5);
                statusBadge.setText(item.status);
                updateStatusBadgeStyle(statusBadge, newStock);
                if (ShopSidebarNavbar.refreshSidebar != null) {
                    ShopSidebarNavbar.refreshSidebar.run();
                }
            } catch (NumberFormatException ex) {
                stockField.setText(String.valueOf(item.stock));
            }
        });

        HBox stockCol = new HBox(6, stockField, warnIcon);
        stockCol.setAlignment(Pos.CENTER_LEFT);
        stockCol.setPrefWidth(140);

        HBox statusCol = new HBox(statusBadge);
        statusCol.setAlignment(Pos.CENTER_LEFT);
        statusCol.setPrefWidth(130);

        // Actions
        Button editBtn = new Button("✎");
        editBtn.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-font-size: 13px; -fx-cursor: hand;");
        editBtn.setOnAction(e -> {
            editingItem = item;
            formTitleLabel.setText("Edit Product: " + item.name);
            nameInput.setText(item.name);
            brandInput.setText(item.brand);
            catInput.setValue(item.category);
            sizeInput.setText(item.sizeBadge);
            variantInput.setText(item.variant);
            priceInput.setText(String.valueOf(item.price));
            mrpInput.setText(String.valueOf(item.mrp));
            stockInput.setText(String.valueOf(item.stock));
            formErrorLabel.setVisible(false);
            formErrorLabel.setManaged(false);
            formBox.setVisible(true);
            formBox.setManaged(true);
        });

        Button deleteBtn = new Button("✕");
        deleteBtn.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #ef4444; -fx-font-size: 12px; -fx-cursor: hand;");
        deleteBtn.setOnAction(e -> {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete " + item.name + " from catalog?",
                    ButtonType.YES, ButtonType.NO);
            confirm.setHeaderText("Confirm Delete");
            confirm.showAndWait();
            if (confirm.getResult() == ButtonType.YES) {
                ShopData.productList.remove(item);
                new ShopController().deleteProduct(item);
                refreshTable();
                if (ShopSidebarNavbar.refreshSidebar != null) {
                    ShopSidebarNavbar.refreshSidebar.run();
                }
            }
        });

        HBox actionsCol = new HBox(4, editBtn, deleteBtn);
        actionsCol.setAlignment(Pos.CENTER_LEFT);
        actionsCol.setPrefWidth(100);

        HBox row = new HBox(10, productCol, lblCategory, variantCol, priceCol, stockCol, statusCol, actionsCol);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle(
                "-fx-padding: 10px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-background-color: #ffffff;");
        return row;
    }

    private void updateStatusBadgeStyle(Label badge, int stock) {
        if (stock <= 0) {
            badge.setStyle(
                    "-fx-background-color: #fef2f2; -fx-text-fill: #dc2626; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 10px; -fx-background-radius: 12px; -fx-border-color: #fecaca; -fx-border-radius: 12px; -fx-font-family: System;");
        } else {
            badge.setStyle(
                    "-fx-background-color: #ecfdf5; -fx-text-fill: #059669; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 2px 10px; -fx-background-radius: 12px; -fx-border-color: #a7f3d0; -fx-border-radius: 12px; -fx-font-family: System;");
        }
    }
}
