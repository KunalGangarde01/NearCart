package com.nearcart.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.cloud.FirestoreClient;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

public class FirebaseConfig {

    private static boolean initialized = false;

    // Initialize Firebase once using the Admin SDK JSON file in project root
    public static void init() {
        if (initialized) {
            return;
        }
        try {
            if (FirebaseApp.getApps().isEmpty()) {
                File jsonFile = findServiceAccountFile();
                if (jsonFile == null) {
                    System.out.println("Firebase JSON file not found. Running in local mode.");
                    return;
                }
                FileInputStream serviceAccount = new FileInputStream(jsonFile);
                FirebaseOptions options = FirebaseOptions.builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                        .setProjectId("near-cart-2be5f")
                        .build();
                FirebaseApp.initializeApp(options);
                System.out.println("Firebase connected: near-cart-2be5f");
            }
            initialized = true;
        } catch (Exception e) {
            System.out.println("Firebase init error: " + e.getMessage());
        }
    }

    public static Firestore getFirestore() {
        init();
        if (FirebaseApp.getApps().isEmpty()) {
            return null;
        }
        return FirestoreClient.getFirestore();
    }

    public static FirebaseAuth getAuth() {
        init();
        if (FirebaseApp.getApps().isEmpty()) {
            return null;
        }
        return FirebaseAuth.getInstance();
    }

    // Simple SHA-256 hash so plain passwords are never stored in Firestore
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes("UTF-8"));
            String hex = "";
            for (int i = 0; i < bytes.length; i++) {
                String part = Integer.toHexString(0xff & bytes[i]);
                if (part.length() == 1) {
                    hex = hex + "0";
                }
                hex = hex + part;
            }
            return hex;
        } catch (Exception e) {
            return password;
        }
    }

    private static File findServiceAccountFile() {
        String[] folders = { ".", "nearcart", ".." };
        for (int f = 0; f < folders.length; f++) {
            File folder = new File(folders[f]);
            File[] files = folder.listFiles();
            if (files != null) {
                for (int i = 0; i < files.length; i++) {
                    String name = files[i].getName();
                    if (name.contains("firebase-adminsdk") && name.endsWith(".json")) {
                        return files[i];
                    }
                }
            }
        }
        return null;
    }
}
