package com.tristack;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        stage.setTitle("Tri-Stack: The Tower Puzzle Game");
        stage.setWidth(1000);
        stage.setHeight(700);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
