package com.tristack;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CreditsController {

    @FXML
    private void handleBackClick(ActionEvent event) {
        
        AudioManager.playClickSound();
        try {
            Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/main_menu.fxml")
            );

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root, 1280, 720));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}