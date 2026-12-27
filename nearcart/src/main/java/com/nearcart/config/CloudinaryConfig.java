package com.nearcart.config;

import javafx.scene.image.Image;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;

public class CloudinaryConfig {

    private static final String CLOUD_NAME = "ql56cdql";
    private static final String UPLOAD_PRESET = "default-1";
    private static final HashMap<String, Image> imageCache = new HashMap<>();

    // Fast cached image loader with Cloudinary auto-resize (w_200,q_auto:low,f_jpg)
    public static Image getFastImage(String url, double w, double h) {
        if (url == null || url.isEmpty()) {
            return null;
        }
        String key = url + "_" + (int) w + "x" + (int) h;
        if (imageCache.containsKey(key)) {
            return imageCache.get(key);
        }
        String fastUrl = url;
        if (fastUrl.contains("/image/upload/") && !fastUrl.contains("/w_200,")) {
            fastUrl = fastUrl.replace("/image/upload/", "/image/upload/w_200,q_auto:low,f_jpg/");
        }
        Image img = new Image(fastUrl, w, h, true, true, true);
        imageCache.put(key, img);
        return img;
    }

    // Upload an image or PDF file to Cloudinary and return its secure_url (or null if failed)
    public static String uploadFile(File file) {
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            String boundary = "NearCartBoundary" + System.currentTimeMillis();
            ByteArrayOutputStream body = new ByteArrayOutputStream();

            // Part 1: upload_preset
            String presetPart = "--" + boundary + "\r\n"
                    + "Content-Disposition: form-data; name=\"upload_preset\"\r\n\r\n"
                    + UPLOAD_PRESET + "\r\n";
            body.write(presetPart.getBytes(StandardCharsets.UTF_8));

            // Part 2: file bytes
            String fileHeader = "--" + boundary + "\r\n"
                    + "Content-Disposition: form-data; name=\"file\"; filename=\"" + file.getName() + "\"\r\n"
                    + "Content-Type: application/octet-stream\r\n\r\n";
            body.write(fileHeader.getBytes(StandardCharsets.UTF_8));
            body.write(Files.readAllBytes(file.toPath()));
            body.write(("\r\n--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));

            String url = "https://api.cloudinary.com/v1_1/" + CLOUD_NAME + "/auto/upload";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "multipart/form-data; boundary=" + boundary)
                    .POST(HttpRequest.BodyPublishers.ofByteArray(body.toByteArray()))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return extractSecureUrl(response.body());
            } else {
                System.out.println("Cloudinary upload failed (" + response.statusCode() + "): " + response.body());
                return null;
            }
        } catch (Exception e) {
            System.out.println("Cloudinary error: " + e.getMessage());
            return null;
        }
    }

    private static String extractSecureUrl(String json) {
        String key = "\"secure_url\":\"";
        int start = json.indexOf(key);
        if (start == -1) {
            return null;
        }
        start = start + key.length();
        int end = json.indexOf("\"", start);
        if (end == -1) {
            return null;
        }
        return json.substring(start, end).replace("\\/", "/");
    }
}
