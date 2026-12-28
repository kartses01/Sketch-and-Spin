package com.spinsketch.service;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
    private static Stage primaryStage;

    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    public static void switchTo(Scene scene) {
        if (primaryStage != null) {
            primaryStage.setScene(scene);
            primaryStage.show();
        }
    }

    public static Stage getStage() {
        return primaryStage;
    }
}
