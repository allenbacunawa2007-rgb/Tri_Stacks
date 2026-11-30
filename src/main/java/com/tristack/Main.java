
package com.tristack;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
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

public class Main extends Application {

    private int selectedRod = -1;
    private Label statusLabel;

    @Override
    public void start(Stage stage) throws IOException {

    FXMLLoader loader = new FXMLLoader(
        getClass().getResource("/fxml/main_menu.fxml")
    );

    Scene scene = new Scene(loader.load(), 1280, 720);

    stage.setTitle("Tri-Stack");
    stage.setScene(scene);
    stage.setResizable(false);
    stage.centerOnScreen();
    stage.show();
}

    private Pane createRodView(int index) {

        Pane rodArea = new Pane();

        rodArea.setPrefSize(220, 330);
        rodArea.setMinSize(220, 330);
        rodArea.setMaxSize(220, 330);
        rodArea.setPickOnBounds(true);

        // Vertical rod
        Rectangle shaft = new Rectangle(104, 30, 12, 240);
        shaft.setFill(Color.web("#39D9D0"));

        // Horizontal base
        Rectangle base = new Rectangle(25, 270, 170, 16);
        base.setFill(Color.web("#354B59"));

        // Rod label
        Label rodLabel = new Label("ROD " + (char) ('A' + index));
        rodLabel.setLayoutX(88);
        rodLabel.setLayoutY(295);
        rodLabel.setStyle("-fx-text-fill: white; -fx-font-size: 15px;");
        rodLabel.setMouseTransparent(true);

        rodArea.getChildren().addAll(shaft, base, rodLabel);

        // Click interaction
        rodArea.setOnMouseClicked(event -> handleRodClick(index));
        rodArea.setCursor(Cursor.HAND);

        return rodArea;
    }

    private void handleRodClick(int clickedRod) {

        if (selectedRod == -1) {

            selectedRod = clickedRod;

            statusLabel.setText(
                "SOURCE SELECTED: ROD " + (char) ('A' + clickedRod)
            );

        } else {

            statusLabel.setText(
                "SELECTED MOVE: ROD " +
                (char) ('A' + selectedRod) +
                " TO ROD " +
                (char) ('A' + clickedRod)
            );

            selectedRod = -1;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
