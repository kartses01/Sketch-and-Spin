package com.spinsketch.ui;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class SpinWheelScreen {
    public static Scene create() {
        StackPane root = new StackPane(new Label("Spin wheel screen"));
        return new Scene(root, 1000, 700);
    }
}
