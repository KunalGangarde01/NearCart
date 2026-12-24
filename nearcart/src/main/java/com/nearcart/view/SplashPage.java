package com.nearcart.view;

import com.nearcart.view.user.UserLoginPage;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SplashPage extends Application {
    
    public static Stage primaryStage;
    public Scene splashScene;
    public static double screenWidth = 1550;
    public static double screenHeight = 850;
    
    public void start(Stage arg0){

        primaryStage = arg0;
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        screenWidth = screenBounds.getWidth();
        screenHeight = screenBounds.getHeight();

        Text tx = new Text("Splash Page");
        tx.setStyle("-fx-font-size : 50px;-fx-font-weight:bold;");

        Button loginButton = new Button("Login Page");
        loginButton.setStyle(
                "-fx-background-color:black;-fx-text-fill:white;-fx-padding:10px 20px 10px 20px;-fx-font-size:16px;-fx-font-weight:bold;-fx-border-radius:20px;");

        loginButton.setOnAction(e -> {
            Runnable obj = new Runnable() {
                @Override
                public void run() {
                    primaryStage.setScene(splashScene);
                }
            };

            UserLoginPage ab = new UserLoginPage();
            primaryStage.setScene(ab.getLoginScene(obj));
        });

        VBox vb = new VBox(30,tx,loginButton);
        vb.setStyle("-fx-alignment:center;");
        Scene spalshSc = new Scene(vb, screenWidth, screenHeight);
        splashScene = spalshSc;
        primaryStage.setScene(spalshSc);
        primaryStage.setMaximized(true);
        primaryStage.sceneProperty().addListener((obs, oldScene, newScene) -> {
            primaryStage.setMaximized(true);
            if (newScene != null && newScene.getRoot() != null) {
                FadeTransition fade = new FadeTransition(Duration.millis(200), newScene.getRoot());
                fade.setFromValue(0.35);
                fade.setToValue(1.0);
                fade.play();
            }
        });
        primaryStage.show();
    }
}
