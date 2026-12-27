package com.nearcart.config;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;

public class ThemeHelper {

    public static void applyTheme(Node rootNode, boolean isDark) {
        if (rootNode == null) {
            return;
        }

        // Save original light style once so toggling back to Light is 100% lossless
        String currentStyle = rootNode.getStyle();
        if (currentStyle == null) {
            currentStyle = "";
        }
        if (!rootNode.getProperties().containsKey("lightStyle")) {
            rootNode.getProperties().put("lightStyle", currentStyle);
        }
        String lightStyle = (String) rootNode.getProperties().get("lightStyle");

        if (isDark) {
            String darkStyle = convertToDarkStyle(lightStyle);
            rootNode.setStyle(darkStyle);
        } else {
            rootNode.setStyle(lightStyle);
        }

        if (rootNode instanceof ScrollPane) {
            ScrollPane sp = (ScrollPane) rootNode;
            if (sp.getContent() != null) {
                applyTheme(sp.getContent(), isDark);
            }
        }

        if (rootNode instanceof Parent) {
            Parent p = (Parent) rootNode;
            for (int i = 0; i < p.getChildrenUnmodifiable().size(); i++) {
                applyTheme(p.getChildrenUnmodifiable().get(i), isDark);
            }
        }
    }

    private static String convertToDarkStyle(String style) {
        if (style == null || style.isEmpty()) {
            return "";
        }
        String s = style;

        // 1. Backgrounds
        s = s.replace("#f8fafc", "#0f172a");
        s = s.replace("#f5f7fa", "#0f172a");
        s = s.replace("#f1f5f9", "#1e293b");
        s = s.replace("#ffffff", "#1e293b");
        s = s.replace("background-color: white", "background-color: #1e293b");
        s = s.replace("-fx-background: #f8fafc", "-fx-background: #0f172a");
        s = s.replace("-fx-background: #f5f7fa", "-fx-background: #0f172a");

        // 2. Soft tinted pills/cards -> rich dark equivalents
        s = s.replace("#eef2ff", "#312e81");
        s = s.replace("#ecfdf5", "#064e3b");
        s = s.replace("#fef2f2", "#7f1d1d");
        s = s.replace("#fffbeb", "#78350f");
        s = s.replace("#eff6ff", "#1e3a8a");
        s = s.replace("#f5f3ff", "#4c1d95");
        s = s.replace("#f0fdf4", "#064e3b");
        s = s.replace("#fef3c7", "#78350f");

        // 3. Borders
        s = s.replace("#e2e8f0", "#334155");
        s = s.replace("#e5e7eb", "#334155");
        s = s.replace("#c7d2fe", "#4f46e5");
        s = s.replace("#a7f3d0", "#059669");
        s = s.replace("#fecaca", "#dc2626");
        s = s.replace("#fde68a", "#d97706");

        // 4. Text colors (keep #ffffff text white; brighten dark text)
        s = s.replace("-fx-text-fill: #0f172a", "-fx-text-fill: #f8fafc");
        s = s.replace("-fx-text-fill: #111827", "-fx-text-fill: #f8fafc");
        s = s.replace("-fx-text-fill: #1e293b", "-fx-text-fill: #f1f5f9");
        s = s.replace("-fx-text-fill: #334155", "-fx-text-fill: #e2e8f0");
        s = s.replace("-fx-text-fill: #475569", "-fx-text-fill: #cbd5e1");
        s = s.replace("-fx-text-fill: #64748b", "-fx-text-fill: #94a3b8");
        s = s.replace("-fx-text-fill: #4f46e5", "-fx-text-fill: #a5b4fc");
        s = s.replace("-fx-text-fill: #059669", "-fx-text-fill: #34d399");
        s = s.replace("-fx-text-fill: #dc2626", "-fx-text-fill: #fca5a5");
        s = s.replace("-fx-text-fill: #d97706", "-fx-text-fill: #fcd34d");
        s = s.replace("-fx-text-fill: #991b1b", "-fx-text-fill: #fecaca");
        s = s.replace("-fx-text-fill: #92400e", "-fx-text-fill: #fde68a");
        s = s.replace("-fx-text-fill: #166534", "-fx-text-fill: #bbf7d0");

        return s;
    }
}
