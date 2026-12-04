
package com.tristack;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GameScreenController {

    @FXML
    private AnchorPane gamePane;

    @FXML
    private Label stepCountLabel;

    @FXML
    private Label diskCountLabel;

    @FXML
    private Button autoSolveButton;

    @FXML
    private Button pauseButton;

    @FXML
    private VBox victoryOverlay;

    @FXML
    private Label victoryDiskLabel;

    @FXML
    private Label victoryStepLabel;

    private GameModel gameModel;

    private MediaPlayer mediaPlayer;

    private List<Rectangle> diskViews = new ArrayList<>();

    private final Random random = new Random();

    private int selectedRod = -1;

    private HanoiSolver hanoiSolver = new HanoiSolver();

    private Timeline autoSolveTimeline;

    private final double[] rodCenters = {341, 648, 925};

    private final Color[] diskColors = new Color[10];

    @FXML
    public void initialize() {
        gameModel = new GameModel(3);

        stepCountLabel.setText("0");
        diskCountLabel.setText("3");

        gamePane.setOnMouseClicked(event -> {
            handleRodClick(event.getX());
        });

        displayDisks();
    }

    public void setDiskCount(int diskCount) {

        for (int i = 0; i < diskCount; i++) {
            diskColors[i] = Color.hsb(
                random.nextDouble() * 360, 0.75, 0.9
            );
        }

        gameModel = new GameModel(diskCount);
        selectedRod = -1;

        stepCountLabel.setText("0");
        diskCountLabel.setText(String.valueOf(diskCount));

        displayDisks();
    }

    private void displayDisks() {

        gamePane.getChildren().removeAll(diskViews);
        diskViews.clear();

        double baseY = 660;
        double diskHeight = 25;

        for (int rodIndex = 0; rodIndex < 3; rodIndex++) {
            
            final int currentRod = rodIndex;

            Rod rod = gameModel.get_Rod(rodIndex);
            List<Disk> disks = rod.get_Disks();

            for (int i = 0; i < disks.size(); i++) {

                Disk disk = disks.get(i);

                double diskWidth = 75 + (disk.get_Size() * 16);

                Rectangle diskRectangle = new Rectangle(
                    diskWidth,
                    diskHeight
                );

                diskRectangle.setArcWidth(8);
                diskRectangle.setArcHeight(8);

                diskRectangle.setFill(diskColors[disk.get_Size() - 1]);

                diskRectangle.setStroke(Color.BLACK);

                diskRectangle.setLayoutX(
                    rodCenters[rodIndex] - diskWidth / 2
                );

                diskRectangle.setLayoutY(
                    baseY - diskHeight * (i + 1)
                );

                // Highlight the selected top disk
                if (rodIndex == selectedRod && i == disks.size() - 1) {
                    diskRectangle.setStroke(Color.GOLD);
                    diskRectangle.setStrokeWidth(3);
                }

                // Prevent disk clicks from reaching the pane handler
                diskRectangle.setOnMouseClicked(event -> {
                    event.consume();
                });

                // Only the top disk can be selected
                if (i == disks.size() - 1) {
                    diskRectangle.setOnMouseClicked(event -> {
                        selectedRod = (selectedRod == currentRod) ? -1 : currentRod;
                        displayDisks();
                        event.consume();
                    });
                }

                gamePane.getChildren().add(diskRectangle);
                diskViews.add(diskRectangle);
            }
        }
    }

    private void handleRodClick(double clickX) {

        AudioManager.playClickSound();

        if (selectedRod == -1) {
            return;
        }

        int destinationRod;

        if (clickX < 494.5) {
            destinationRod = 0;
        } else if (clickX < 786.5) {
            destinationRod = 1;
        } else {
            destinationRod = 2;
        }

        if (gameModel.move_Disk(selectedRod, destinationRod)){

            stepCountLabel.setText(
                String.valueOf(gameModel.get_MoveCount())
            );

            selectedRod = -1;
            displayDisks();

            if (gameModel.is_GameWon()) {
                showVictoryScreen();
            }
        }
    }

   @FXML
    private void handleAutoSolve() {
        AudioManager.playClickSound();

        if (autoSolveTimeline != null && autoSolveTimeline.getStatus() == Timeline.Status.RUNNING) {
            return;
        }

       selectedRod = -1;

        // Reset the puzzle to its initial state
        gameModel.reset_Game();

        stepCountLabel.setText("0");
        displayDisks();

        // Generate solution from the initial state
        List<Move> solution = hanoiSolver.solve(gameModel.get_DiskCount());

        autoSolveButton.setDisable(true);

        autoSolveTimeline = new Timeline();

        for (int i = 0; i < solution.size(); i++) {

            final int moveIndex = i;

            KeyFrame keyFrame = new KeyFrame(
                Duration.millis(500 * (i + 1)),
                event -> {

                    Move move = solution.get(moveIndex);

                    boolean successfulMove = gameModel.move_Disk(
                        move.get_FromRod(),
                        move.get_ToRod()
                    );

                    if (successfulMove) {
                        stepCountLabel.setText(
                            String.valueOf(gameModel.get_MoveCount())
                        );

                        displayDisks();
                    }
                }
            );

            autoSolveTimeline.getKeyFrames().add(keyFrame);
        }

        autoSolveTimeline.setOnFinished(event -> {
            if (gameModel.is_GameWon()) {
                showVictoryScreen();
            } else {
                autoSolveButton.setDisable(false);
             }
        });

        autoSolveTimeline.play();
    }

    @FXML
    private void handlePauseClick(ActionEvent event) {

        AudioManager.playClickSound();

        if (autoSolveTimeline != null) {
            autoSolveTimeline.stop();
            autoSolveButton.setDisable(false);
        }

        try {
            Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/pause_screen.fxml")
            );

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root, 1280, 720));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showVictoryScreen() {

        victoryDiskLabel.setText(
            "DISKS: " + gameModel.get_DiskCount()
        );

        victoryStepLabel.setText(
            "STEPS: " + gameModel.get_MoveCount()
        );

        victoryOverlay.setVisible(true);
        victoryOverlay.toFront();

        autoSolveButton.setDisable(true);
    }

    @FXML
    private void handleVictoryContinue() {

        AudioManager.playClickSound();

        AudioManager.pauseBackgroundMusic();
        try {
            
            // String videoPath = getClass()
            //         .getResource("/videos/CMSC_122_OUTRO.mp4")
            //         .toExternalForm();
            var videoResource = getClass().getResource("/videos/CMSC_122_OUTRO.mp4");

                if (videoResource == null) {
                    System.out.println("OUTRO VIDEO NOT FOUND!");
                    return;
                }

                String videoPath = videoResource.toExternalForm();

            Media media = new Media(videoPath);
            mediaPlayer = new MediaPlayer(media);

            media.setOnError(() -> {
                System.out.println("MEDIA ERROR: " + media.getError());
            });

            mediaPlayer.setOnError(() -> {
                System.out.println("PLAYER ERROR: " + mediaPlayer.getError());
            });

            MediaView mediaView = new MediaView(mediaPlayer);

            mediaView.setFitWidth(1280);
            mediaView.setFitHeight(720);
            mediaView.setPreserveRatio(false);

            gamePane.getChildren().clear();
            gamePane.getChildren().add(mediaView);

            // Load pause screen after the video finishes
            mediaPlayer.setOnEndOfMedia(() -> {
            mediaPlayer.dispose();

            try {
                    Parent root = FXMLLoader.load(
                        getClass().getResource("/fxml/pause_screen.fxml")
                    );

                    Stage stage = (Stage) gamePane.getScene().getWindow();

                    stage.setScene(new Scene(root, 1280, 720));
                    stage.show();

                    AudioManager.restartBackgroundMusic();

                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            mediaPlayer.setOnReady(() -> {
                System.out.println("VIDEO READY");
            });

            mediaPlayer.setOnPlaying(() -> {
                System.out.println("VIDEO PLAYING");
            });
            
            mediaPlayer.play();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
