package com.nearcart.view;

import java.io.File;
import java.io.InputStream;

import com.nearcart.config.FirebaseConfig;
import com.nearcart.view.user.UserLoginPage;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SplashPage extends Application {

    public static Stage primaryStage;
    public Scene splashScene;
    public static double screenWidth = 1550;
    public static double screenHeight = 850;

    private Timeline splashTimer;
    private TranslateTransition riderMove;
    private TranslateTransition scooterBounce;
    private RotateTransition frontWheelSpin;
    private RotateTransition rearWheelSpin;
    private Runnable replayAnimation;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("NearCart - Hyperlocal Quick Commerce");

        // Initialize Firebase in background
        new Thread(() -> FirebaseConfig.init()).start();

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        screenWidth = screenBounds.getWidth();
        screenHeight = screenBounds.getHeight();

        // 1. Background Image Layer (Light Cartoon Neighborhood)
        ImageView bgView = loadBackgroundImage();
        bgView.setFitWidth(screenWidth);
        bgView.setFitHeight(screenHeight);
        bgView.setPreserveRatio(false);

        // Soft light overlay so foreground elements always pop cleanly
        Pane lightOverlay = new Pane();
        lightOverlay.setStyle("-fx-background-color: rgba(248, 250, 252, 0.35);");

        // 2. Animated Drifting Clouds in Sky
        Pane skyLayer = new Pane();
        skyLayer.setPickOnBounds(false);
        Group cloud1 = createCloud(1.0);
        cloud1.setLayoutX(120);
        cloud1.setLayoutY(65);
        Group cloud2 = createCloud(0.75);
        cloud2.setLayoutX(980);
        cloud2.setLayoutY(95);
        skyLayer.getChildren().addAll(cloud1, cloud2);

        TranslateTransition cloud1Move = new TranslateTransition(Duration.seconds(12), cloud1);
        cloud1Move.setByX(180);
        cloud1Move.setAutoReverse(true);
        cloud1Move.setCycleCount(Animation.INDEFINITE);
        cloud1Move.play();

        TranslateTransition cloud2Move = new TranslateTransition(Duration.seconds(15), cloud2);
        cloud2Move.setByX(-160);
        cloud2Move.setAutoReverse(true);
        cloud2Move.setCycleCount(Animation.INDEFINITE);
        cloud2Move.play();

        // 3. Brand Header (Vector Logo + Title)
        StackPane vectorLogo = createVectorLogo();
        Label brandName = new Label("NearCart");
        brandName.setStyle(
                "-fx-text-fill: #0f172a; -fx-font-size: 42px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox logoRow = new HBox(14, vectorLogo, brandName);
        logoRow.setAlignment(Pos.CENTER);

        Label tagline = new Label("Fresh groceries from your local store in 15 minutes");
        tagline.setStyle("-fx-text-fill: #334155; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: System;");

        VBox headerCard = new VBox(8, logoRow, tagline);
        headerCard.setAlignment(Pos.CENTER);
        headerCard.setMaxWidth(520);
        headerCard.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.90); -fx-background-radius: 24px; "
                + "-fx-border-color: rgba(226, 232, 240, 0.9); -fx-border-radius: 24px; "
                + "-fx-padding: 20px 36px; "
                + "-fx-effect: dropshadow(gaussian, rgba(15, 23, 42, 0.08), 24, 0, 0, 8);");

        // 4. Cartoon Video-Style Delivery Stage (Store -> Rider -> Customer)
        double stageW = 920;
        double stageH = 260;
        Pane cartoonStage = new Pane();
        cartoonStage.setPrefSize(stageW, stageH);
        cartoonStage.setMinSize(stageW, stageH);
        cartoonStage.setMaxSize(stageW, stageH);

        // Sidewalk & Asphalt Road
        Rectangle sidewalk = new Rectangle(0, 198, stageW, 14);
        sidewalk.setArcWidth(10);
        sidewalk.setArcHeight(10);
        sidewalk.setFill(Color.web("#e2e8f0"));

        Rectangle road = new Rectangle(0, 210, stageW, 44);
        road.setArcWidth(16);
        road.setArcHeight(16);
        road.setFill(Color.web("#334155"));

        // Road center dashed lines
        Pane dashesPane = new Pane();
        for (int i = 20; i < stageW - 30; i += 52) {
            Rectangle dash = new Rectangle(i, 230, 28, 4);
            dash.setArcWidth(4);
            dash.setArcHeight(4);
            dash.setFill(Color.web("#f8fafc", 0.75));
            dashesPane.getChildren().add(dash);
        }

        // Green delivery progress strip along top of road
        Rectangle progressStrip = new Rectangle(140, 210, 0, 4);
        progressStrip.setFill(Color.web("#10b981"));

        // Left: Cartoon Store
        Group storeGroup = createCartoonStore();
        storeGroup.setLayoutX(35);
        storeGroup.setLayoutY(58);

        // Right: Cartoon Customer House & Character
        Group customerArm = new Group();
        Group parcelBox = createParcelBox();
        parcelBox.setLayoutX(748);
        parcelBox.setLayoutY(182);
        parcelBox.setOpacity(0);
        Group customerGroup = createCartoonCustomerHouse(customerArm);
        customerGroup.setLayoutX(735);
        customerGroup.setLayoutY(48);

        // Moving: Cartoon Delivery Scooter & Rider
        Group frontWheel = createCartoonWheel();
        Group rearWheel = createCartoonWheel();
        Group riderScooter = createCartoonRider(frontWheel, rearWheel);
        riderScooter.setLayoutX(145);
        riderScooter.setLayoutY(138);

        cartoonStage.getChildren().addAll(
                sidewalk, road, dashesPane, progressStrip,
                storeGroup, customerGroup, parcelBox, riderScooter
        );

        // 5. Status Pill & Skip Button
        Circle liveDot = new Circle(5, Color.web("#10b981"));
        Label statusLabel = new Label("Packing your order at NearCart Mart...");
        statusLabel.setStyle("-fx-text-fill: #0f172a; -fx-font-size: 13px; -fx-font-weight: bold; -fx-font-family: System;");

        HBox statusPill = new HBox(10, liveDot, statusLabel);
        statusPill.setAlignment(Pos.CENTER);
        statusPill.setMaxWidth(360);
        statusPill.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.94); -fx-background-radius: 20px; "
                + "-fx-border-color: #cbd5e1; -fx-border-radius: 20px; -fx-padding: 9px 20px; "
                + "-fx-effect: dropshadow(gaussian, rgba(15, 23, 42, 0.06), 12, 0, 0, 4);");

        Button continueBtn = new Button("Skip to Login");
        continueBtn.setStyle(
                "-fx-background-color: #0f172a; -fx-text-fill: #ffffff; "
                + "-fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 8px 20px; "
                + "-fx-background-radius: 18px; -fx-cursor: hand; -fx-font-family: System;");
        continueBtn.setOnAction(e -> openLoginPage());

        VBox mainLayout = new VBox(22, headerCard, cartoonStage, statusPill, continueBtn);
        mainLayout.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(bgView, lightOverlay, skyLayer, mainLayout);

        Scene splashSc = new Scene(root, screenWidth, screenHeight);
        splashScene = splashSc;
        primaryStage.setScene(splashSc);
        primaryStage.setMaximized(true);

        primaryStage.sceneProperty().addListener((obs, oldScene, newScene) -> {
            primaryStage.setMaximized(true);
            if (newScene != null && newScene.getRoot() != null) {
                FadeTransition fade = new FadeTransition(Duration.millis(140), newScene.getRoot());
                fade.setFromValue(0.65);
                fade.setToValue(1.0);
                fade.play();
            }
        });

        primaryStage.show();

        // --- Start Cartoon Video Animations ---
        // Spin scooter wheels
        frontWheelSpin = new RotateTransition(Duration.millis(350), frontWheel);
        frontWheelSpin.setByAngle(360);
        frontWheelSpin.setCycleCount(Animation.INDEFINITE);
        frontWheelSpin.play();

        rearWheelSpin = new RotateTransition(Duration.millis(350), rearWheel);
        rearWheelSpin.setByAngle(360);
        rearWheelSpin.setCycleCount(Animation.INDEFINITE);
        rearWheelSpin.play();

        // Subtle scooter bounce
        scooterBounce = new TranslateTransition(Duration.millis(180), riderScooter);
        scooterBounce.setByY(-2.5);
        scooterBounce.setAutoReverse(true);
        scooterBounce.setCycleCount(Animation.INDEFINITE);

        // Store pop when order leaves
        ScaleTransition storePop = new ScaleTransition(Duration.millis(300), storeGroup);
        storePop.setToX(1.06);
        storePop.setToY(1.06);
        storePop.setAutoReverse(true);
        storePop.setCycleCount(2);

        // Move rider from Store to Customer
        double travelDistance = 530;
        riderMove = new TranslateTransition(Duration.seconds(2.5), riderScooter);
        riderMove.setFromX(0);
        riderMove.setToX(travelDistance);

        // Timeline for status updates, parcel drop, waving customer, and auto-redirect
        splashTimer = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(progressStrip.widthProperty(), 0)),
                new KeyFrame(Duration.seconds(0.8), e -> statusLabel.setText("Delivery rider is on the way!"),
                        new KeyValue(progressStrip.widthProperty(), travelDistance * 0.4)),
                new KeyFrame(Duration.seconds(2.4), e -> {
                    statusLabel.setText("Delivered at Customer doorstep!");
                    frontWheelSpin.stop();
                    rearWheelSpin.stop();
                    scooterBounce.stop();

                    // Show parcel box at doorstep
                    FadeTransition boxFade = new FadeTransition(Duration.millis(250), parcelBox);
                    boxFade.setToValue(1.0);
                    boxFade.play();

                    // Customer waves hand happily
                    RotateTransition wave = new RotateTransition(Duration.millis(220), customerArm);
                    wave.setFromAngle(0);
                    wave.setToAngle(-35);
                    wave.setAutoReverse(true);
                    wave.setCycleCount(4);
                    wave.play();
                }, new KeyValue(progressStrip.widthProperty(), travelDistance)),
                new KeyFrame(Duration.seconds(3.3))
        );
        splashTimer.setOnFinished(e -> openLoginPage());

        replayAnimation = () -> {
            riderScooter.setTranslateX(0);
            riderScooter.setTranslateY(0);
            progressStrip.setWidth(0);
            parcelBox.setOpacity(0);
            customerArm.setRotate(0);
            statusLabel.setText("Packing your order at NearCart Mart...");

            frontWheelSpin.playFromStart();
            rearWheelSpin.playFromStart();
            scooterBounce.playFromStart();
            storePop.playFromStart();
            riderMove.playFromStart();
            splashTimer.playFromStart();
        };

        replayAnimation.run();
    }

    private void openLoginPage() {
        if (splashTimer != null) splashTimer.stop();
        if (riderMove != null) riderMove.stop();
        if (scooterBounce != null) scooterBounce.stop();
        if (frontWheelSpin != null) frontWheelSpin.stop();
        if (rearWheelSpin != null) rearWheelSpin.stop();

        Runnable backToSplash = new Runnable() {
            @Override
            public void run() {
                primaryStage.setScene(splashScene);
                if (replayAnimation != null) {
                    replayAnimation.run();
                }
            }
        };
        UserLoginPage loginPage = new UserLoginPage();
        primaryStage.setScene(loginPage.getLoginScene(backToSplash));
    }

    private ImageView loadBackgroundImage() {
        Image img = null;
        try {
            InputStream is = SplashPage.class.getResourceAsStream("/images/splash_bg.jpg");
            if (is != null) {
                img = new Image(is);
            } else {
                File f = new File("src/main/resources/images/splash_bg.jpg");
                if (f.exists()) {
                    img = new Image(f.toURI().toString());
                }
            }
        } catch (Exception e) {
            img = null;
        }
        ImageView view = new ImageView();
        if (img != null) {
            view.setImage(img);
        }
        return view;
    }

    private StackPane createVectorLogo() {
        Rectangle bg = new Rectangle(52, 52);
        bg.setArcWidth(16);
        bg.setArcHeight(16);
        bg.setFill(Color.web("#10b981"));

        // Simple vector shopping cart inside logo
        Polygon basket = new Polygon(
                14.0, 18.0,
                38.0, 18.0,
                34.0, 31.0,
                18.0, 31.0
        );
        basket.setFill(Color.WHITE);
        Line handle = new Line(10, 14, 15, 18);
        handle.setStroke(Color.WHITE);
        handle.setStrokeWidth(3);
        Circle w1 = new Circle(20, 36, 3, Color.WHITE);
        Circle w2 = new Circle(32, 36, 3, Color.WHITE);

        Group cartIcon = new Group(basket, handle, w1, w2);
        return new StackPane(bg, cartIcon);
    }

    private Group createCloud(double scale) {
        Circle c1 = new Circle(0, 18, 18, Color.web("#ffffff", 0.92));
        Circle c2 = new Circle(22, 10, 24, Color.web("#ffffff", 0.95));
        Circle c3 = new Circle(46, 16, 19, Color.web("#ffffff", 0.92));
        Rectangle base = new Rectangle(0, 16, 46, 20);
        base.setFill(Color.web("#ffffff", 0.92));
        Group cloud = new Group(base, c1, c2, c3);
        cloud.setScaleX(scale);
        cloud.setScaleY(scale);
        return cloud;
    }

    private Group createCartoonStore() {
        // Store building body
        Rectangle wall = new Rectangle(12, 42, 118, 100);
        wall.setArcWidth(10);
        wall.setArcHeight(10);
        wall.setFill(Color.web("#ffffff"));
        wall.setStroke(Color.web("#cbd5e1"));
        wall.setStrokeWidth(2);

        // Top sign board
        Rectangle signBoard = new Rectangle(22, 16, 98, 22);
        signBoard.setArcWidth(8);
        signBoard.setArcHeight(8);
        signBoard.setFill(Color.web("#0f172a"));
        Label signText = new Label("NEARCART MART");
        signText.setLayoutX(30);
        signText.setLayoutY(20);
        signText.setStyle("-fx-text-fill: #6ee7b7; -fx-font-size: 9.5px; -fx-font-weight: bold; -fx-font-family: System;");

        // Striped awning
        Group awning = new Group();
        for (int i = 0; i < 6; i++) {
            Rectangle stripe = new Rectangle(6 + (i * 21.5), 38, 21.5, 22);
            stripe.setArcWidth(6);
            stripe.setArcHeight(6);
            stripe.setFill(i % 2 == 0 ? Color.web("#10b981") : Color.web("#ffffff"));
            stripe.setStroke(Color.web("#059669"));
            stripe.setStrokeWidth(1);
            awning.getChildren().add(stripe);
        }

        // Glass window & door
        Rectangle window = new Rectangle(24, 72, 46, 40);
        window.setArcWidth(6);
        window.setArcHeight(6);
        window.setFill(Color.web("#bae6fd"));
        window.setStroke(Color.web("#38bdf8"));
        window.setStrokeWidth(2);

        Rectangle door = new Rectangle(80, 72, 36, 70);
        door.setArcWidth(6);
        door.setArcHeight(6);
        door.setFill(Color.web("#10b981"));
        Circle knob = new Circle(87, 108, 3, Color.web("#fef3c7"));

        return new Group(wall, signBoard, signText, awning, window, door, knob);
    }

    private Group createCartoonWheel() {
        Circle tire = new Circle(0, 0, 13, Color.web("#1e293b"));
        Circle rim = new Circle(0, 0, 7, Color.web("#e2e8f0"));
        Line spoke1 = new Line(-6, 0, 6, 0);
        spoke1.setStroke(Color.web("#64748b"));
        spoke1.setStrokeWidth(1.8);
        Line spoke2 = new Line(0, -6, 0, 6);
        spoke2.setStroke(Color.web("#64748b"));
        spoke2.setStrokeWidth(1.8);
        return new Group(tire, rim, spoke1, spoke2);
    }

    private Group createCartoonRider(Group frontWheel, Group rearWheel) {
        rearWheel.setLayoutX(18);
        rearWheel.setLayoutY(58);
        frontWheel.setLayoutX(78);
        frontWheel.setLayoutY(58);

        // Headlight glow beam
        Polygon beam = new Polygon(88.0, 32.0, 145.0, 18.0, 145.0, 48.0);
        beam.setFill(Color.web("#fde047", 0.35));

        // Delivery Box on back of scooter
        Rectangle deliveryBox = new Rectangle(2, 18, 28, 24);
        deliveryBox.setArcWidth(6);
        deliveryBox.setArcHeight(6);
        deliveryBox.setFill(Color.web("#10b981"));
        deliveryBox.setStroke(Color.web("#047857"));
        deliveryBox.setStrokeWidth(1.5);
        Label boxLogo = new Label("NC");
        boxLogo.setLayoutX(9);
        boxLogo.setLayoutY(23);
        boxLogo.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 9px; -fx-font-weight: bold;");

        // Scooter Body & Front Shield
        Rectangle deck = new Rectangle(12, 42, 62, 14);
        deck.setArcWidth(12);
        deck.setArcHeight(12);
        deck.setFill(Color.web("#059669"));

        Polygon shield = new Polygon(64.0, 48.0, 82.0, 48.0, 76.0, 22.0, 64.0, 22.0);
        shield.setFill(Color.web("#10b981"));

        Circle headlight = new Circle(81, 30, 5, Color.web("#fef08a"));

        // Seat
        Rectangle seat = new Rectangle(30, 35, 24, 8);
        seat.setArcWidth(6);
        seat.setArcHeight(6);
        seat.setFill(Color.web("#1e293b"));

        // Rider Body, Arm, Head & Helmet
        Rectangle torso = new Rectangle(36, 14, 16, 22);
        torso.setArcWidth(8);
        torso.setArcHeight(8);
        torso.setFill(Color.web("#0f172a"));

        Line arm = new Line(48, 20, 68, 24);
        arm.setStroke(Color.web("#fdba74"));
        arm.setStrokeWidth(4.5);

        Circle head = new Circle(46, 6, 9, Color.web("#fdba74"));
        Arc helmet = new Arc(46, 5, 11, 10, 0, 180);
        helmet.setType(ArcType.CHORD);
        helmet.setFill(Color.web("#10b981"));
        Rectangle visor = new Rectangle(51, 3, 6, 4);
        visor.setArcWidth(2);
        visor.setArcHeight(2);
        visor.setFill(Color.web("#0f172a"));

        return new Group(
                beam, rearWheel, frontWheel, deck, shield, headlight,
                seat, deliveryBox, boxLogo, torso, arm, head, helmet, visor
        );
    }

    private Group createCartoonCustomerHouse(Group customerArm) {
        // House roof
        Polygon roof = new Polygon(15.0, 52.0, 85.0, 8.0, 155.0, 52.0);
        roof.setFill(Color.web("#f97316"));
        roof.setStroke(Color.web("#ea580c"));
        roof.setStrokeWidth(2);

        // House wall
        Rectangle wall = new Rectangle(28, 52, 114, 100);
        wall.setArcWidth(8);
        wall.setArcHeight(8);
        wall.setFill(Color.web("#fffbeb"));
        wall.setStroke(Color.web("#fde68a"));
        wall.setStrokeWidth(2);

        // Window & Door
        Rectangle window = new Rectangle(42, 74, 34, 32);
        window.setArcWidth(6);
        window.setArcHeight(6);
        window.setFill(Color.web("#bae6fd"));
        window.setStroke(Color.web("#38bdf8"));
        window.setStrokeWidth(2);

        Rectangle door = new Rectangle(92, 82, 34, 70);
        door.setArcWidth(6);
        door.setArcHeight(6);
        door.setFill(Color.web("#b45309"));

        // Smiling Cartoon Customer standing next to porch
        Circle head = new Circle(16, 104, 10, Color.web("#fdba74"));
        Circle hair = new Circle(15, 99, 9, Color.web("#1e293b"));
        Rectangle shirt = new Rectangle(7, 114, 18, 22);
        shirt.setArcWidth(8);
        shirt.setArcHeight(8);
        shirt.setFill(Color.web("#3b82f6"));
        Rectangle legs = new Rectangle(9, 134, 14, 18);
        legs.setFill(Color.web("#1e293b"));

        // Waving arm
        Line armLine = new Line(0, 0, -10, -12);
        armLine.setStroke(Color.web("#fdba74"));
        armLine.setStrokeWidth(4);
        customerArm.getChildren().add(armLine);
        customerArm.setLayoutX(8);
        customerArm.setLayoutY(118);

        return new Group(wall, roof, window, door, legs, shirt, hair, head, customerArm);
    }

    private Group createParcelBox() {
        Rectangle box = new Rectangle(0, 0, 22, 18);
        box.setArcWidth(4);
        box.setArcHeight(4);
        box.setFill(Color.web("#d97706"));
        box.setStroke(Color.web("#92400e"));
        box.setStrokeWidth(1.2);
        Rectangle tape = new Rectangle(8, 0, 6, 18);
        tape.setFill(Color.web("#fef3c7"));
        return new Group(box, tape);
    }
}
