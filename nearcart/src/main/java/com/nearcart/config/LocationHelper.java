package com.nearcart.config;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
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
        public double latNum;
        public double lngNum;
        public String fullAddress;

        public LocationResult(String fullAddress, String city, String region, String zip, double latNum, double lngNum) {
            this.city = city;
            this.region = region;
            this.zip = zip;
            this.latNum = latNum;
            this.lngNum = lngNum;
            this.lat = String.format("%.4f° N", latNum);
            this.lng = String.format("%.4f° E", lngNum);
            this.fullAddress = fullAddress;
        }
    }

    // Detect real device location via Windows Location Services + Nominatim reverse-geocoding,
    // falling back to IP geolocation if Windows Location is disabled.
    public static LocationResult detectCurrentLocation() {
        double[] coords = detectWindowsCoordinates();
        if (coords != null) {
            LocationResult nominatim = reverseGeocode(coords[0], coords[1]);
            if (nominatim != null) {
                return nominatim;
            }
            return new LocationResult(
                    String.format("%.4f, %.4f (Live GPS)", coords[0], coords[1]),
                    "Pune", "Maharashtra", "", coords[0], coords[1]);
        }
        return detectByIp();
    }

    private static double[] detectWindowsCoordinates() {
        try {
            String psCmd = "Add-Type -AssemblyName System.Device; "
                    + "$w = New-Object System.Device.Location.GeoCoordinateWatcher; "
                    + "$w.TryStart($false, [TimeSpan]::FromMilliseconds(4000)) | Out-Null; "
                    + "$i = 0; while ($w.Position.Location.IsUnknown -and $i -lt 15) { Start-Sleep -Milliseconds 250; $i++ }; "
                    + "$loc = $w.Position.Location; "
                    + "if (-not $loc.IsUnknown) { Write-Output ($loc.Latitude.ToString() + ',' + $loc.Longitude.ToString()) }; "
                    + "$w.Dispose()";

            ProcessBuilder pb = new ProcessBuilder("powershell", "-NoProfile", "-Command", psCmd);
            pb.redirectErrorStream(true);
            Process p = pb.start();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.contains(",")) {
                        String[] parts = line.split(",");
                        double lat = Double.parseDouble(parts[0].trim());
                        double lon = Double.parseDouble(parts[1].trim());
                        if (lat != 0.0 && lon != 0.0) {
                            return new double[]{lat, lon};
                        }
                    }
                }
            }
            p.waitFor();
        } catch (Exception ignored) {
        }
        return null;
    }

    private static LocationResult reverseGeocode(double lat, double lon) {
        try {
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(5))
                    .build();
            String url = "https://nominatim.openstreetmap.org/reverse?format=json&lat=" + lat + "&lon=" + lon;
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("User-Agent", "NearCartApp/1.0")
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() == 200) {
                JsonObject root = JsonParser.parseString(res.body()).getAsJsonObject();
                JsonObject addr = root.has("address") ? root.getAsJsonObject("address") : null;
                String suburb = getJsonStr(addr, "suburb");
                if (suburb.isEmpty()) suburb = getJsonStr(addr, "neighbourhood");
                if (suburb.isEmpty()) suburb = getJsonStr(addr, "road");
                String city = getJsonStr(addr, "city");
                if (city.isEmpty()) city = getJsonStr(addr, "town");
                if (city.isEmpty()) city = getJsonStr(addr, "state_district");
                String state = getJsonStr(addr, "state");
                String zip = getJsonStr(addr, "postcode");

                String full = (suburb.isEmpty() ? "" : suburb + ", ")
                        + (city.isEmpty() ? "" : city + ", ")
                        + (state.isEmpty() ? "Maharashtra" : state)
                        + (zip.isEmpty() ? "" : " " + zip);
                return new LocationResult(full, city.isEmpty() ? "Pune" : city, state, zip, lat, lon);
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private static LocationResult detectByIp() {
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
                JsonObject json = JsonParser.parseString(res.body()).getAsJsonObject();
                String city = getJsonStr(json, "city");
                String region = getJsonStr(json, "regionName");
                String zip = getJsonStr(json, "zip");
                double lat = json.has("lat") ? json.get("lat").getAsDouble() : 18.4481;
                double lon = json.has("lon") ? json.get("lon").getAsDouble() : 73.8226;
                if (!city.isEmpty()) {
                    String full = city + ", " + region + (zip.isEmpty() ? "" : " " + zip) + ", India";
                    return new LocationResult(full, city, region, zip, lat, lon);
                }
            }
        } catch (Exception e) {
            System.out.println("Location detect error: " + e.getMessage());
        }
        return null;
    }

    private static String getJsonStr(JsonObject obj, String key) {
        if (obj == null || !obj.has(key) || obj.get(key).isJsonNull()) return "";
        return obj.get(key).getAsString().trim();
    }
}
