//main package import
package com.spinsketch.ui;

//javaFX imports, needed for BG, shading, filling out the bg, 
//making boxes and colors, shapes, texts, fonts  --- because we use external fonts "Modak" and its formatting

import com.spinsketch.service.SceneManager;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

                //main class, in other words, an object of a welcome screen
                //line27-32 -- loads the modak font 
                //line36-41 -- linear gradient like in a figma prototype
                //line44-50 -- title with Modak font and its outline
public class WelcomeScreen {

    public static Scene create() {
        // Load Modak font
        Font modak = Font.loadFont(
                WelcomeScreen.class.getResourceAsStream("/fonts/Modak-Regular.ttf"),
                80
        );

          // Background image --- cats
      
        Image bgImage = new Image(
                WelcomeScreen.class.getResourceAsStream("/images/cats-bg.jpg")
        );
        ImageView background = new ImageView(bgImage);
        background.setPreserveRatio(false);
        background.setFitWidth(1000);
        background.setFitHeight(700);

        LinearGradient gradient = new LinearGradient(
                0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#ff006a")),
                new Stop(0.5, Color.web("#70e5ff")),
                new Stop(1, Color.web("#2516cc"))
        );

        StackPane gradientOverlay = new StackPane();
        gradientOverlay.setBackground(new Background(new BackgroundFill(gradient, null, null)));
        gradientOverlay.setOpacity(0.3);
        
        Text title = new Text("Welcome to\nSpin + Sketch");
        title.setFont(modak);
        title.setFill(Color.WHITE);
        title.setTextAlignment(TextAlignment.CENTER);
        title.setStroke(Color.BLACK);
        title.setStrokeWidth(4);
        title.setEffect(new DropShadow(6, 5, 5, Color.BLACK));

            //line53-65 -- creates a new start button from the FX package, sets its visual attributes -- width, height, drop shadows
        
        Button startButton = new Button("Start the game");
        startButton.setFont(Font.loadFont(
                WelcomeScreen.class.getResourceAsStream("/fonts/Modak-Regular.ttf"),
                36
        ));
        startButton.setPrefWidth(500);
        startButton.setPrefHeight(110);
        startButton.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 48;" +
                "-fx-text-fill: #111;" +
                "-fx-effect: dropshadow(gaussian, #222, 0, 0, 0, 8);"
        );

        startButton.setOnMouseEntered(e -> startButton.setStyle(
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 48;" +
                "-fx-text-fill: #111;" +
                "-fx-effect: dropshadow(gaussian, #222, 0, 0, 0, 12);"
        ));
        startButton.setOnMouseExited(e -> startButton.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 48;" +
                "-fx-text-fill: #111;" +
                "-fx-effect: dropshadow(gaussian, #222, 0, 0, 0, 8);"
        ));

            //line69-77 -- creates action for the button -- hover on movements and a nav to the main game
        
        startButton.setOnAction(e -> SceneManager.switchTo(SpinWheelScreen.create()));

        VBox content = new VBox(50, title, startButton);
        content.setAlignment(Pos.CENTER);

        StackPane root = new StackPane();
        root.getChildren().addAll(background, gradientOverlay, content);

        return new Scene(root, 1000, 700);
    }
}
