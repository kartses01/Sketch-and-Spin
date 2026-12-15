package com.spinsketch;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/** Entry point for the Spin and Sketch JavaFX application. */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Spin and Sketch");
        stage.setScene(new Scene(new StackPane(), 800, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
