package com.nearcart.config;

import com.sun.net.httpserver.HttpServer;
import javafx.application.Platform;
import javafx.concurrent.Worker;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import netscape.javascript.JSObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Properties;

public class RazorpayConfig {

    public static String KEY_ID = "";
    public static String KEY_SECRET = "";
    private static String lastError = "";
    private static RazorpayJsBridge activeBridge;

    public interface PaymentCallback {
        void onSuccess(String paymentId);
        void onCancel(String reason);
    }

    static {
        loadFromProperties();
    }

    private static void loadFromProperties() {
        try {
            File[] candidates = {
                    new File("razorpay-config.properties"),
                    new File("nearcart/razorpay-config.properties")
            };
            for (File f : candidates) {
                if (f.exists()) {
                    Properties props = new Properties();
                    try (FileInputStream fis = new FileInputStream(f)) {
                        props.load(fis);
                    }
                    KEY_ID = props.getProperty("razorpay.key_id", "").trim();
                    KEY_SECRET = props.getProperty("razorpay.key_secret", "").trim();
                    break;
                }
            }
        } catch (Exception ignored) {
        }
    }

    public static void saveKeys(String keyId, String keySecret) {
        KEY_ID = keyId.trim();
        KEY_SECRET = keySecret.trim();
        try {
            File target = new File("nearcart").exists()
                    ? new File("nearcart/razorpay-config.properties")
                    : new File("razorpay-config.properties");
            Properties props = new Properties();
            props.setProperty("razorpay.key_id", KEY_ID);
            props.setProperty("razorpay.key_secret", KEY_SECRET);
            try (FileOutputStream fos = new FileOutputStream(target)) {
                props.store(fos, "Razorpay Test Mode API Keys (Gitignored)");
            }
        } catch (Exception e) {
            System.out.println("Could not save razorpay-config.properties: " + e.getMessage());
        }
    }

    public static boolean hasKeys() {
        return KEY_ID != null && (KEY_ID.startsWith("rzp_test_") || KEY_ID.startsWith("rzp_live_"))
                && KEY_SECRET != null && !KEY_SECRET.isEmpty();
    }

    // Create a real Razorpay Order via REST API (amount in INR)
    public static String createRazorpayOrder(int amountInRupees, String receiptId) {
        lastError = "";
        if (!hasKeys()) {
            lastError = "Razorpay Test Key ID and Key Secret are required.";
            return null;
        }
        try {
            String auth = Base64.getEncoder().encodeToString((KEY_ID + ":" + KEY_SECRET).getBytes(StandardCharsets.UTF_8));
            String jsonBody = "{\"amount\":" + (amountInRupees * 100) + ",\"currency\":\"INR\",\"receipt\":\"" + receiptId + "\"}";

            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.razorpay.com/v1/orders"))
                    .header("Authorization", "Basic " + auth)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> resp = HttpClient.newHttpClient().send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() == 200 || resp.statusCode() == 201) {
                String body = resp.body();
                String key = "\"id\":\"";
                int idx = body.indexOf(key);
                if (idx != -1) {
                    int start = idx + key.length();
                    int end = body.indexOf("\"", start);
                    if (end != -1) {
                        return body.substring(start, end);
                    }
                }
            }
            lastError = "Razorpay API (" + resp.statusCode() + "): " + resp.body();
        } catch (Exception e) {
            lastError = "Razorpay connection error: " + e.getMessage();
        }
        return null;
    }

    // Opens Real Razorpay Test Mode Checkout inside the app's WebView
    public static void openPaymentModal(Stage owner, int amountInRupees, String orderRef,
                                        String customerName, String customerEmail, String customerPhone,
                                        PaymentCallback callback) {
        if (!hasKeys()) {
            openKeySetupDialog(owner, amountInRupees, orderRef, customerName, customerEmail, customerPhone, callback);
            return;
        }
        openWebViewCheckout(owner, amountInRupees, orderRef, customerName, customerEmail, customerPhone, callback);
    }

    private static void openKeySetupDialog(Stage owner, int amountInRupees, String orderRef,
                                           String customerName, String customerEmail, String customerPhone,
                                           PaymentCallback callback) {
        Stage setup = new Stage();
        if (owner != null) setup.initOwner(owner);
        setup.initModality(Modality.APPLICATION_MODAL);
        setup.setTitle("Razorpay Test Keys Required");

        Label title = new Label("Connect Real Razorpay Test Mode");
        title.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 16px; -fx-font-weight: bold;");
        Label info = new Label("Paste your Test Key ID (rzp_test_...) and Key Secret from Razorpay Dashboard → Account & Settings → API Keys. Saved locally in razorpay-config.properties (gitignored).");
        info.setWrapText(true);
        info.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

        TextField keyIdField = new TextField();
        keyIdField.setPromptText("rzp_test_xxxxxxxxxxxxxx");
        keyIdField.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8px; -fx-padding: 9px 12px;");

        PasswordField secretField = new PasswordField();
        secretField.setPromptText("Razorpay Key Secret");
        secretField.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8px; -fx-padding: 9px 12px;");

        Label errLbl = new Label("");
        errLbl.setStyle("-fx-text-fill: #ef4444; -fx-font-size: 11.5px;");

        Button saveBtn = new Button("Save & Open Razorpay Checkout →");
        saveBtn.setMaxWidth(Double.MAX_VALUE);
        saveBtn.setStyle("-fx-background-color: #3395ff; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-padding: 10px; -fx-background-radius: 8px; -fx-cursor: hand;");

        saveBtn.setOnAction(e -> {
            String k = keyIdField.getText().trim();
            String s = secretField.getText().trim();
            if (!k.startsWith("rzp_test_") && !k.startsWith("rzp_live_")) {
                errLbl.setText("Key ID must start with rzp_test_");
                return;
            }
            if (s.isEmpty()) {
                errLbl.setText("Please enter your Key Secret.");
                return;
            }
            saveKeys(k, s);
            setup.close();
            openWebViewCheckout(owner, amountInRupees, orderRef, customerName, customerEmail, customerPhone, callback);
        });

        VBox box = new VBox(12, title, info, new Label("Test Key ID"), keyIdField, new Label("Key Secret"), secretField, errLbl, saveBtn);
        box.setStyle("-fx-background-color: #ffffff; -fx-padding: 24px;");
        setup.setScene(new Scene(box, 440, 360));
        setup.showAndWait();
    }

    // Bridge object exposed to JavaScript inside Razorpay WebView
    public static class RazorpayJsBridge {
        private final Stage modal;
        private final PaymentCallback callback;

        public RazorpayJsBridge(Stage modal, PaymentCallback callback) {
            this.modal = modal;
            this.callback = callback;
        }

        public void onPaymentSuccess(String paymentId) {
            Platform.runLater(() -> {
                modal.close();
                if (callback != null) callback.onSuccess(paymentId);
            });
        }

        public void onPaymentDismiss() {
            Platform.runLater(() -> {
                modal.close();
                if (callback != null) callback.onCancel("Payment cancelled in Razorpay Checkout.");
            });
        }
    }

    private static void openWebViewCheckout(Stage owner, int amountInRupees, String orderRef,
                                            String customerName, String customerEmail, String customerPhone,
                                            PaymentCallback callback) {
        Stage modal = new Stage();
        if (owner != null) modal.initOwner(owner);
        modal.initModality(Modality.APPLICATION_MODAL);
        modal.setTitle("NearCart • Razorpay Checkout (Test Mode)");

        ProgressIndicator spinner = new ProgressIndicator();
        Label loadingLbl = new Label("Creating Razorpay Order & opening Checkout...");
        loadingLbl.setStyle("-fx-text-fill: #334155; -fx-font-size: 13px;");
        VBox loadingBox = new VBox(12, spinner, loadingLbl);
        loadingBox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(loadingBox, 520, 680);
        modal.setScene(scene);
        modal.show();

        new Thread(() -> {
            String rzpOrderId = createRazorpayOrder(amountInRupees, orderRef);
            Platform.runLater(() -> {
                if (rzpOrderId == null) {
                    modal.close();
                    Alert err = new Alert(Alert.AlertType.ERROR);
                    err.setTitle("Razorpay Error");
                    err.setHeaderText("Could not create Razorpay order");
                    err.setContentText(lastError);
                    err.showAndWait();
                    if (callback != null) callback.onCancel(lastError);
                    return;
                }

                WebView webView = new WebView();
                WebEngine engine = webView.getEngine();
                engine.setJavaScriptEnabled(true);
                activeBridge = new RazorpayJsBridge(modal, callback);

                // Allow Razorpay Bank OTP / NetBanking / ACS popups inside the app
                engine.setCreatePopupHandler(popupFeatures -> {
                    Stage popupStage = new Stage();
                    popupStage.initOwner(modal);
                    popupStage.initModality(Modality.APPLICATION_MODAL);
                    popupStage.setTitle("Razorpay Bank / OTP Verification");
                    WebView popupView = new WebView();
                    WebEngine popupEngine = popupView.getEngine();
                    popupEngine.setJavaScriptEnabled(true);
                    popupEngine.setOnStatusChanged(ev -> {
                        if ("close".equalsIgnoreCase(ev.getData())) {
                            popupStage.close();
                        }
                    });
                    modal.setOnHidden(ev -> popupStage.close());
                    popupStage.setScene(new Scene(popupView, 480, 620));
                    popupStage.show();
                    return popupEngine;
                });

                engine.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
                    if (newState == Worker.State.SUCCEEDED) {
                        JSObject window = (JSObject) engine.executeScript("window");
                        window.setMember("javaBridge", activeBridge);
                    }
                });

                // Rock-solid URL hash fallback in case JSObject bridge is delayed
                engine.locationProperty().addListener((obs, oldLoc, newLoc) -> {
                    if (newLoc != null && newLoc.contains("#RZP_PAID:")) {
                        String payId = newLoc.substring(newLoc.indexOf("#RZP_PAID:") + 10);
                        Platform.runLater(() -> {
                            modal.close();
                            if (callback != null) callback.onSuccess(payId);
                        });
                    } else if (newLoc != null && newLoc.contains("#RZP_CANCEL")) {
                        Platform.runLater(() -> {
                            modal.close();
                            if (callback != null) callback.onCancel("Payment cancelled in Razorpay Checkout.");
                        });
                    }
                });

                String html = "<!DOCTYPE html><html><head><meta charset='utf-8'>"
                        + "<script src='https://checkout.razorpay.com/v1/checkout.js'></script></head>"
                        + "<body style='margin:0;font-family:sans-serif;background:#f8fafc;display:flex;align-items:center;justify-content:center;height:100vh;'>"
                        + "<div style='text-align:center;color:#334155;'>Loading Razorpay Test Checkout...</div>"
                        + "<script>"
                        + "var options = {"
                        + "  key: '" + KEY_ID + "',"
                        + "  amount: " + (amountInRupees * 100) + ","
                        + "  currency: 'INR',"
                        + "  name: 'NearCart',"
                        + "  description: 'Order " + safeJs(orderRef) + "',"
                        + "  order_id: '" + rzpOrderId + "',"
                        + "  prefill: { name: '" + safeJs(customerName) + "', email: '" + safeJs(customerEmail) + "', contact: '" + safeJs(customerPhone) + "' },"
                        + "  theme: { color: '#10b981' },"
                        + "  handler: function(resp) {"
                        + "    if(window.javaBridge) { window.javaBridge.onPaymentSuccess(resp.razorpay_payment_id); }"
                        + "    else { window.location.hash = 'RZP_PAID:' + resp.razorpay_payment_id; }"
                        + "  },"
                        + "  modal: { ondismiss: function() {"
                        + "    if(window.javaBridge) { window.javaBridge.onPaymentDismiss(); }"
                        + "    else { window.location.hash = 'RZP_CANCEL'; }"
                        + "  } }"
                        + "};"
                        + "var rzp = new Razorpay(options); rzp.open();"
                        + "</script></body></html>";

                try {
                    HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
                    byte[] htmlBytes = html.getBytes(StandardCharsets.UTF_8);
                    server.createContext("/checkout", exchange -> {
                        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
                        exchange.sendResponseHeaders(200, htmlBytes.length);
                        try (OutputStream os = exchange.getResponseBody()) {
                            os.write(htmlBytes);
                        }
                    });
                    server.start();
                    int port = server.getAddress().getPort();
                    modal.setOnCloseRequest(ev -> server.stop(0));
                    modal.setOnHidden(ev -> server.stop(0));
                    engine.load("http://127.0.0.1:" + port + "/checkout");
                } catch (Exception ex) {
                    engine.loadContent(html);
                }
                scene.setRoot(webView);
            });
        }).start();
    }

    private static String safeJs(String val) {
        if (val == null) return "";
        return val.replace("'", "").replace("\"", "");
    }
}
