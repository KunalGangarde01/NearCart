package com.nearcart.view.admin.Dashboard;

import com.nearcart.config.CloudinaryConfig;
import com.nearcart.controller.admin.AdminController;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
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

public class AdminCategories {

    public ScrollPane getCategoriesView() {

        // 1. HEADER
        Label pageHeading = new Label("Master Item Catalog & Categories");
        pageHeading.setStyle(
                "-fx-text-fill: #0f172a; -fx-font-size: 24px; -fx-font-weight: bold; -fx-font-family: System;");
        Label pageSub = new Label(
                "Add standard products with categories and variants so shop owners can select and add them in 1 click");
        pageSub.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px; -fx-font-family: System;");
        VBox titleBox = new VBox(2, pageHeading, pageSub);

        Button addItemBtn = new Button("+ Add Master Item");
        addItemBtn.setStyle(
                "-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 16px; -fx-background-radius: 8px; -fx-cursor: hand;");

        BorderPane headerRow = new BorderPane();
        headerRow.setLeft(titleBox);
        headerRow.setRight(addItemBtn);

        // 2. INLINE ADD / EDIT FORM
        Label formHeading = new Label("Add Item to Master Catalog");
        formHeading.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 15px; -fx-font-weight: bold;");

        String inputStyle = "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 7px 10px; -fx-font-size: 12px;";
        TextField nameField = new TextField();
        nameField.setPromptText("Item Name (e.g. Tata Salt)");
        nameField.setStyle(inputStyle);
        HBox.setHgrow(nameField, Priority.ALWAYS);

        TextField brandField = new TextField();
        brandField.setPromptText("Brand (e.g. TATA)");
        brandField.setStyle(inputStyle);
        HBox.setHgrow(brandField, Priority.ALWAYS);

        ComboBox<String> catCombo = new ComboBox<>();
        catCombo.getItems().addAll("Grocery", "Dairy", "Snacks", "Beverages", "Household", "Personal Care",
                "Fruits & Veg", "Pharmacy");
        catCombo.setValue("Grocery");
        catCombo.setStyle(
                "-fx-background-color: #ffffff; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 3px 6px; -fx-font-size: 12px;");

        HBox row1 = new HBox(10, nameField, brandField, catCombo);

        TextField sizeField = new TextField();
        sizeField.setPromptText("Size (e.g. 1 kg)");
        sizeField.setStyle(inputStyle);
        HBox.setHgrow(sizeField, Priority.ALWAYS);

        TextField variantField = new TextField();
        variantField.setPromptText("Variant (e.g. Iodised)");
        variantField.setStyle(inputStyle);
        HBox.setHgrow(variantField, Priority.ALWAYS);

        TextField priceField = new TextField();
        priceField.setPromptText("Suggested Price (₹)");
        priceField.setStyle(inputStyle);
        HBox.setHgrow(priceField, Priority.ALWAYS);

        TextField mrpField = new TextField();
        mrpField.setPromptText("MRP (₹)");
        mrpField.setStyle(inputStyle);
        HBox.setHgrow(mrpField, Priority.ALWAYS);

        HBox row2 = new HBox(10, sizeField, variantField, priceField, mrpField);

        Button uploadImgBtn = new Button("📷 Choose Product Image");
        uploadImgBtn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #4f46e5; -fx-font-size: 11.5px; -fx-font-weight: bold; -fx-padding: 6px 12px; -fx-background-radius: 8px; -fx-border-color: #c7d2fe; -fx-border-radius: 8px; -fx-cursor: hand;");
        Label imgStatusLbl = new Label("No image selected");
        imgStatusLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px;");
        String[] uploadedImageUrl = { "" };

        uploadImgBtn.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Select Product Image");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.webp"));
            File selected = chooser.showOpenDialog(uploadImgBtn.getScene().getWindow());
            if (selected != null) {
                imgStatusLbl.setText("Uploading to Cloudinary...");
                new Thread(() -> {
                    String url = CloudinaryConfig.uploadFile(selected);
                    Platform.runLater(() -> {
                        if (url != null) {
                            uploadedImageUrl[0] = url;
                            imgStatusLbl.setText("✓ Uploaded: " + selected.getName());
                        } else {
                            imgStatusLbl.setText("Upload failed. Check internet/preset.");
                        }
                    });
                }).start();
            }
        });

        HBox row3 = new HBox(10, uploadImgBtn, imgStatusLbl);
        row3.setAlignment(Pos.CENTER_LEFT);

        Label errorLbl = new Label();
        errorLbl.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 11.5px; -fx-font-weight: bold;");
        errorLbl.setVisible(false);
        errorLbl.setManaged(false);

        Button saveBtn = new Button("Save to Master List");
        saveBtn.setStyle(
                "-fx-background-color: #10b981; -fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 16px; -fx-background-radius: 8px; -fx-cursor: hand;");

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle(
                "-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 7px 14px; -fx-background-radius: 8px; -fx-cursor: hand;");

        HBox formBtns = new HBox(10, saveBtn, cancelBtn);
        formBtns.setAlignment(Pos.CENTER_RIGHT);

        VBox formBox = new VBox(12, formHeading, row1, row2, row3, errorLbl, formBtns);
        formBox.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #c7d2fe; -fx-border-radius: 12px; -fx-padding: 16px;");
        formBox.setVisible(false);
        formBox.setManaged(false);

        // 3. SEARCH & CATEGORY FILTER
        Label searchIcon = new Label("🔍");
        searchIcon.setStyle("-fx-text-fill: #94a3b8;");
        TextField searchField = new TextField();
        searchField.setPromptText("Search master catalog by name, brand, or size...");
        searchField.setStyle("-fx-background-color: transparent; -fx-text-fill: #1e293b; -fx-font-size: 12.5px;");
        HBox.setHgrow(searchField, Priority.ALWAYS);

        HBox searchBar = new HBox(8, searchIcon, searchField);
        searchBar.setAlignment(Pos.CENTER_LEFT);
        searchBar.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 6px 14px;");
        HBox.setHgrow(searchBar, Priority.ALWAYS);

        ComboBox<String> filterCombo = new ComboBox<>();
        filterCombo.getItems().addAll("All Categories", "Grocery", "Dairy", "Snacks", "Beverages", "Household",
                "Personal Care", "Fruits & Veg", "Pharmacy");
        filterCombo.setValue("All Categories");
        filterCombo.setStyle(
                "-fx-background-color: #ffffff; -fx-font-size: 12.5px; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 3px 8px; -fx-cursor: hand;");

        HBox filterRow = new HBox(14, searchBar, filterCombo);
        filterRow.setAlignment(Pos.CENTER_LEFT);

        // 4. TABLE HEADER & ROWS
        HBox tableHeader = new HBox(10,
                createHeaderLbl("Product", 260),
                createHeaderLbl("Category", 150),
                createHeaderLbl("Size / Variant", 200),
                createHeaderLbl("Suggested Price / MRP", 160),
                createHeaderLbl("Actions", 120));
        tableHeader.setAlignment(Pos.CENTER_LEFT);
        tableHeader.setStyle("-fx-padding: 10px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0;");

        VBox tableRows = new VBox();

        AdminData.MasterItem[] editingItem = { null };

        Runnable[] refreshTable = new Runnable[1];
        refreshTable[0] = () -> {
            tableRows.getChildren().clear();
            String q = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase();
            String cat = filterCombo.getValue();
            int shown = 0;

            for (int i = 0; i < AdminData.masterCatalogList.size(); i++) {
                AdminData.MasterItem item = AdminData.masterCatalogList.get(i);
                boolean matchSearch = q.isEmpty()
                        || item.name.toLowerCase().contains(q)
                        || item.brand.toLowerCase().contains(q)
                        || item.sizeBadge.toLowerCase().contains(q);
                boolean matchCat = cat.equals("All Categories") || item.category.equalsIgnoreCase(cat);

                if (matchSearch && matchCat) {
                    tableRows.getChildren().add(createItemRow(item, () -> {
                        editingItem[0] = item;
                        formHeading.setText("Edit Master Item: " + item.name);
                        nameField.setText(item.name);
                        brandField.setText(item.brand);
                        catCombo.setValue(item.category);
                        sizeField.setText(item.sizeBadge);
                        variantField.setText(item.variant);
                        priceField.setText(String.valueOf(item.price));
                        mrpField.setText(String.valueOf(item.mrp));
                        uploadedImageUrl[0] = item.imageUrl != null ? item.imageUrl : "";
                        imgStatusLbl.setText(uploadedImageUrl[0].isEmpty() ? "No image selected" : "✓ Image attached");
                        errorLbl.setVisible(false);
                        errorLbl.setManaged(false);
                        formBox.setVisible(true);
                        formBox.setManaged(true);
                    }, refreshTable[0]));
                    shown++;
                }
            }

            if (shown == 0) {
                Label emptyLbl = new Label(
                        "No items in Master Catalog yet. Click '+ Add Master Item' to create a product list for shop owners.");
                emptyLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 13px; -fx-padding: 32px;");
                tableRows.getChildren().add(emptyLbl);
            }
        };

        addItemBtn.setOnAction(e -> {
            editingItem[0] = null;
            formHeading.setText("Add Item to Master Catalog");
            nameField.clear();
            brandField.clear();
            catCombo.setValue("Grocery");
            sizeField.clear();
            variantField.clear();
            priceField.clear();
            mrpField.clear();
            uploadedImageUrl[0] = "";
            imgStatusLbl.setText("No image selected");
            errorLbl.setVisible(false);
            errorLbl.setManaged(false);
            formBox.setVisible(true);
            formBox.setManaged(true);
        });

        cancelBtn.setOnAction(e -> {
            formBox.setVisible(false);
            formBox.setManaged(false);
        });

        saveBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String brand = brandField.getText().trim().toUpperCase();
            String category = catCombo.getValue();
            String size = sizeField.getText().trim();
            String variant = variantField.getText().trim();

            if (name.isEmpty() || brand.isEmpty() || size.isEmpty()) {
                errorLbl.setText("Please enter item name, brand, and size.");
                errorLbl.setVisible(true);
                errorLbl.setManaged(true);
                return;
            }

            int price;
            int mrp;
            try {
                price = Integer.parseInt(priceField.getText().trim());
                mrp = Integer.parseInt(mrpField.getText().trim());
            } catch (NumberFormatException ex) {
                errorLbl.setText("Suggested Price and MRP must be valid numbers.");
                errorLbl.setVisible(true);
                errorLbl.setManaged(true);
                return;
            }

            if (variant.isEmpty())
                variant = "(Standard)";
            if (!variant.startsWith("("))
                variant = "(" + variant + ")";

            if (editingItem[0] == null) {
                AdminData.masterCatalogList.add(0,
                        new AdminData.MasterItem(name, brand, category, size, variant, price, mrp, uploadedImageUrl[0]));
            } else {
                editingItem[0].name = name;
                editingItem[0].brand = brand;
                editingItem[0].category = category;
                editingItem[0].sizeBadge = size;
                editingItem[0].variant = variant;
                editingItem[0].price = price;
                editingItem[0].mrp = mrp;
                editingItem[0].imageUrl = uploadedImageUrl[0];
            }

            String docId = name.replaceAll("[^a-zA-Z0-9]", "_") + "_" + size.replaceAll("[^a-zA-Z0-9]", "_");
            new AdminController().addOrUpdateMasterItem(docId, name, brand, category, size, variant, price, mrp, uploadedImageUrl[0]);

            formBox.setVisible(false);
            formBox.setManaged(false);
            refreshTable[0].run();
            if (AdminSideNavBar.refreshSidebar != null) {
                AdminSideNavBar.refreshSidebar.run();
            }
        });

        searchField.textProperty().addListener((obs, o, n) -> refreshTable[0].run());
        filterCombo.setOnAction(e -> refreshTable[0].run());
        refreshTable[0].run();

        VBox tableCard = new VBox(tableHeader, tableRows);
        tableCard.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #f1f5f9; -fx-border-radius: 12px;");

        VBox mainContent = new VBox(18, headerRow, formBox, filterRow, tableCard);
        mainContent.setStyle("-fx-background-color: #f8fafc; -fx-padding: 24px;");

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc; -fx-border-color: transparent;");
        return scroll;
    }

    private Label createHeaderLbl(String text, double width) {
        Label lbl = new Label(text);
        lbl.setPrefWidth(width);
        lbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11px; -fx-font-weight: bold;");
        return lbl;
    }

    private HBox createItemRow(AdminData.MasterItem item, Runnable onEdit, Runnable onDeleteRefresh) {
        StackPane iconBox = new StackPane();
        iconBox.setPrefSize(36, 36);
        iconBox.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 6px; -fx-border-color: #e2e8f0; -fx-border-radius: 6px;");
        if (item.imageUrl != null && !item.imageUrl.isEmpty()) {
            iconBox.getChildren().add(new ImageView(CloudinaryConfig.getFastImage(item.imageUrl, 32, 32)));
        } else {
            iconBox.getChildren().add(new Label("📦"));
        }

        Label lblName = new Label(item.name);
        lblName.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");
        Label lblBrand = new Label(item.brand);
        lblBrand.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10px; -fx-font-weight: bold;");
        VBox metaBox = new VBox(1, lblName, lblBrand);

        HBox prodCol = new HBox(10, iconBox, metaBox);
        prodCol.setAlignment(Pos.CENTER_LEFT);
        prodCol.setPrefWidth(260);

        Label catLbl = new Label(item.category);
        catLbl.setPrefWidth(150);
        catLbl.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

        Label sizeBadge = new Label(item.sizeBadge);
        sizeBadge.setStyle(
                "-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-size: 10.5px; -fx-font-weight: bold; -fx-padding: 2px 6px; -fx-background-radius: 4px;");
        Label varLbl = new Label(item.variant);
        varLbl.setStyle("-fx-text-fill: #64748b; -fx-font-size: 11.5px;");
        HBox varCol = new HBox(6, sizeBadge, varLbl);
        varCol.setAlignment(Pos.CENTER_LEFT);
        varCol.setPrefWidth(200);

        Label priceLbl = new Label("₹" + item.price);
        priceLbl.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 12.5px; -fx-font-weight: bold;");
        Label mrpLbl = new Label("₹" + item.mrp);
        mrpLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10.5px; -fx-strikethrough: true;");
        VBox priceCol = new VBox(1, priceLbl, mrpLbl);
        priceCol.setPrefWidth(160);

        Button editBtn = new Button("✎ Edit");
        editBtn.setStyle(
                "-fx-background-color: #f8fafc; -fx-text-fill: #4f46e5; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 8px; -fx-background-radius: 6px; -fx-border-color: #e2e8f0; -fx-border-radius: 6px; -fx-cursor: hand;");
        editBtn.setOnAction(e -> onEdit.run());

        Button delBtn = new Button("✕");
        delBtn.setStyle(
                "-fx-background-color: #fef2f2; -fx-text-fill: #dc2626; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4px 8px; -fx-background-radius: 6px; -fx-border-color: #fecaca; -fx-border-radius: 6px; -fx-cursor: hand;");
        delBtn.setOnAction(e -> {
            AdminData.masterCatalogList.remove(item);
            String docId = item.name.replaceAll("[^a-zA-Z0-9]", "_") + "_"
                    + item.sizeBadge.replaceAll("[^a-zA-Z0-9]", "_");
            new AdminController().deleteMasterItem(docId);
            onDeleteRefresh.run();
            if (AdminSideNavBar.refreshSidebar != null) {
                AdminSideNavBar.refreshSidebar.run();
            }
        });

        HBox actionsCol = new HBox(6, editBtn, delBtn);
        actionsCol.setAlignment(Pos.CENTER_LEFT);
        actionsCol.setPrefWidth(120);

        HBox row = new HBox(10, prodCol, catLbl, varCol, priceCol, actionsCol);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle(
                "-fx-padding: 10px 16px; -fx-border-color: #f1f5f9; -fx-border-width: 0 0 1px 0; -fx-background-color: #ffffff;");
        return row;
    }
}
