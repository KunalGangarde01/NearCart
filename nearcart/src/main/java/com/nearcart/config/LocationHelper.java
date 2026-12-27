package com.nearcart.config;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class LocationHelper {

    public static class LocationResult {
        public String city;
        public String region;
        public String zip;
        public String lat;
        public String lng;
        public String fullAddress;

        public LocationResult(String city, String region, String zip, String lat, String lng) {
            this.city = city;
            this.region = region;
            this.zip = zip;
            this.lat = lat;
            this.lng = lng;
            this.fullAddress = city + ", " + region + (zip.isEmpty() ? "" : " " + zip) + ", India";
        }
    }

    // Detect current approximate location using IP geolocation (runs fast in background thread)
    public static LocationResult detectCurrentLocation() {
        try {
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(4))
                    .build();
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create("http://ip-api.com/json/?fields=city,regionName,zip,lat,lon"))
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() == 200) {
                String json = res.body();
                String city = extractString(json, "city");
                String region = extractString(json, "regionName");
                String zip = extractString(json, "zip");
                String lat = extractNumber(json, "lat");
                String lng = extractNumber(json, "lon");
                if (!city.isEmpty()) {
                    return new LocationResult(city, region, zip, lat + "° N", lng + "° E");
                }
            }
        } catch (Exception e) {
            System.out.println("Location detect error: " + e.getMessage());
        }
        return null;
    }

    private static String extractString(String json, String key) {
        String pattern = "\"" + key + "\":\"";
        int idx = json.indexOf(pattern);
        if (idx == -1) return "";
        int start = idx + pattern.length();
        int end = json.indexOf("\"", start);
        return end == -1 ? "" : json.substring(start, end);
    }

    private static String extractNumber(String json, String key) {
        String pattern = "\"" + key + "\":";
        int idx = json.indexOf(pattern);
        if (idx == -1) return "";
        int start = idx + pattern.length();
        int end = start;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '.' || json.charAt(end) == '-')) {
            end++;
        }
        return json.substring(start, end);
    }
}
