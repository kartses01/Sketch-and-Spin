package com.spinsketch;

import com.spinsketch.service.SceneManager;
import com.spinsketch.ui.WelcomeScreen;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        SceneManager.setStage(stage);

        stage.setTitle("Spin and Sketch");
        stage.setWidth(900);
        stage.setHeight(650);

        // Start with the Welcome screen
        Scene welcomeScene = WelcomeScreen.create();
        SceneManager.switchTo(welcomeScene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
