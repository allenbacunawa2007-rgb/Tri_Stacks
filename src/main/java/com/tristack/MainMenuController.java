
package com.tristack;

import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;


public class MainMenuController {

    @FXML
    private void handlePlayClick(MouseEvent event) {

        AudioManager.playClickSound();
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/story_screen.fxml")
            );

            Parent gameRoot = loader.load();
            Scene gameScene = new Scene(gameRoot, 1280, 720);

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(gameScene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadScreen(MouseEvent event, String fxmlPath) {
    try {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource(fxmlPath)
        );

        Parent root = loader.load();
        Scene scene = new Scene(root, 1280, 720);

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(scene);
        stage.show();

    } catch (IOException e) {
        e.printStackTrace();
     }
    } 

    @FXML
    private void handleTutorialClick(MouseEvent event) {
        AudioManager.playClickSound();
        loadScreen(event, "/fxml/tutorial_screen.fxml");
    }

    @FXML
    private void handleCreditsClick(MouseEvent event) {
        AudioManager.playClickSound();
        loadScreen(event, "/fxml/credits_screen.fxml");
    }

    public void handleExitClick(MouseEvent event) {
        AudioManager.playClickSound();
        System.out.println("EXIT clicked");
        Platform.exit();
    }

    
}
