package com.spinsketch.ui;

import com.spinsketch.service.SceneManager;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

public class WelcomeScreen {

    public static Scene create() {
        Button startButton = new Button("Start the game");
        startButton.setOnAction(e -> {
            // Switch to another screen (example)
            Scene nextScene = SpinWheelScreen.create();
            SceneManager.switchTo(nextScene);
        });

        VBox root = new VBox(30, startButton);
        root.setAlignment(Pos.CENTER);

        return new Scene(root, 900, 650);
    }
}
