
package com.tristack;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import java.io.IOException;


import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;


public class Main extends Application {

    private int selectedRod = -1;
    private Label statusLabel;

    @Override
    public void start(Stage stage) {

        try {
            String videoPath = getClass()
                    .getResource("/videos/CMSC_INTRO_FINAL.mp4")
                    .toExternalForm();

            Media media = new Media(videoPath);
            MediaPlayer mediaPlayer = new MediaPlayer(media);

            MediaView mediaView = new MediaView(mediaPlayer);

            mediaView.setFitWidth(1280);
            mediaView.setFitHeight(720);
            mediaView.setPreserveRatio(false);

            StackPane introRoot = new StackPane(mediaView);
            Scene introScene = new Scene(introRoot, 1280, 720);

            stage.setTitle("Tri-Stack");
            stage.setScene(introScene);
            stage.setResizable(false);
            stage.show();

            // Transition to the main menu after playback
            mediaPlayer.setOnEndOfMedia(() -> {

                mediaPlayer.stop();
                mediaPlayer.dispose();

                try {
                    FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/fxml/main_menu.fxml")
                    );

                    Parent root = loader.load();

                    stage.setScene(new Scene(root, 1280, 720));
                    stage.show();

                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            // Handle video errors
            mediaPlayer.setOnError(() -> {
                System.out.println("INTRO VIDEO ERROR: " + mediaPlayer.getError());
            });

            mediaPlayer.play();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
