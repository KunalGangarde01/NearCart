package com.nearcart.view.user.Dashboard;

import com.nearcart.config.CloudinaryConfig;
import java.io.File;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;

public class UserPrescriptionPage {

    public VBox getPrescriptionView() {
        VBox heading = UserDashboardComponents.createPageHeading(
                "Upload Prescription", "Share your prescription with a nearby pharmacy.");

        Label uploadIcon = new Label("📄");
        uploadIcon.setStyle("-fx-font-size: 32px;");
        Label uploadTitle = new Label("Choose a prescription file");
        uploadTitle.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 14px; -fx-font-weight: bold;");
        Label uploadText = new Label("Accepted formats: PDF, JPG, PNG");
        uploadText.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        Label selectedFile = new Label("No file selected");
        selectedFile.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        Label status = new Label("No prescriptions uploaded yet");
        status.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        Label statusDetails = new Label("Upload a prescription to see pharmacist review and order updates here.");
        statusDetails.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");

        Button chooseFileButton = new Button("Choose File");
        chooseFileButton.setStyle("-fx-background-color: #4f46e5; -fx-text-fill: #ffffff; -fx-background-radius: 8px; -fx-padding: 9px 16px; -fx-font-size: 10px; -fx-font-weight: bold; -fx-cursor: hand;");
        Button submitButton = new Button("Submit Prescription");
        submitButton.setDisable(true);
        submitButton.setStyle("-fx-background-color: #eef2ff; -fx-text-fill: #4f46e5; -fx-background-radius: 8px; -fx-padding: 9px 16px; -fx-font-size: 10px; -fx-font-weight: bold;");
        File[] chosenFile = { null };
        chooseFileButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Choose Prescription");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Prescription files", "*.pdf", "*.jpg", "*.jpeg", "*.png"));
            File file = fileChooser.showOpenDialog(chooseFileButton.getScene().getWindow());
            if (file != null) {
                chosenFile[0] = file;
                selectedFile.setText("Selected: " + file.getName());
                status.setText("Ready to upload to Cloudinary.");
                submitButton.setDisable(false);
            }
        });
        submitButton.setOnAction(e -> {
            if (chosenFile[0] == null) return;
            status.setText("Uploading prescription to Cloudinary...");
            submitButton.setDisable(true);
            new Thread(() -> {
                String url = CloudinaryConfig.uploadFile(chosenFile[0]);
                Platform.runLater(() -> {
                    submitButton.setDisable(false);
                    if (url != null) {
                        UserData.prescriptionList.add(0, url);
                        status.setText("✓ Prescription uploaded successfully!");
                        statusDetails.setText("Cloud URL: " + url);
                    } else {
                        status.setText("Upload failed. Please check internet / preset.");
                    }
                });
            }).start();
        });

        VBox uploadCard = new VBox(10, uploadIcon, uploadTitle, uploadText,
                chooseFileButton, selectedFile, submitButton);
        uploadCard.setAlignment(Pos.CENTER);
        uploadCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 14px; -fx-border-color: #c7d2fe; -fx-border-style: dashed; -fx-border-radius: 14px; -fx-padding: 32px;");
        Label note = new Label("Frontend demo only: the selected file is not sent to a server or pharmacy.");
        note.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        Label statusTitle = new Label("Prescription status");
        statusTitle.setStyle("-fx-text-fill: #111827; -fx-font-size: 13px; -fx-font-weight: bold;");
        VBox statusCard = new VBox(8, statusTitle, status, statusDetails);
        statusCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 16px;");

        Label pharmacyTitle = new Label("Nearby pharmacy");
        pharmacyTitle.setStyle("-fx-text-fill: #111827; -fx-font-size: 13px; -fx-font-weight: bold;");
        Label pharmacyName = new Label("Local Zone Medical Store");
        pharmacyName.setStyle("-fx-text-fill: #334155; -fx-font-size: 11px; -fx-font-weight: bold;");
        Label pharmacyDetails = new Label("Licensed local pharmacy · Estimated review: 15-20 min");
        pharmacyDetails.setStyle("-fx-text-fill: #64748b; -fx-font-size: 10px;");
        HBox pharmacyCard = new HBox(10, new Label("✚"), new VBox(5, pharmacyName, pharmacyDetails));
        pharmacyCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-border-color: #e5e7eb; -fx-border-radius: 12px; -fx-padding: 14px;");
        return new VBox(16, heading, uploadCard, note, statusCard, pharmacyTitle, pharmacyCard);
    }
}
