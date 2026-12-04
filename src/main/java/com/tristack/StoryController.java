
package com.tristack;

import java.io.IOException;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class StoryController {

    @FXML
    private Label dialogueLabel;

    @FXML
    private VBox diskSelection;

    @FXML
    private Label diskCountLabel;

    @FXML
    private Button continueButton;

    private Timeline typingTimeline;
    private PauseTransition dialoguePause;

    private int characterIndex = 0;
    private int dialogueIndex = 0;
    private int diskCount = 3;

    private final String[] dialogues = {
        "Ah... another presence.",

        "Something has disrupted the flow of energy throughout this city. " +
        "Its lights have faded, its systems have fallen silent, " +
        "and the city now stands on the brink of darkness.",

        "But there may still be a way to restore it. " +
        "Before you lies an ancient mechanism. Solve its puzzle, " +
        "and you may bring this city back to life.",

        "The number of disks you choose will determine how difficult " +
        "it is to restore the city's energy. A greater challenge " +
        "may take longer to overcome, but the restored energy " +
        "will endure for longer.",

        "Now, tell me... How many disks shall you choose?"
    };

    @FXML
    public void initialize() {

        diskSelection.setVisible(false);

        diskCountLabel.setText("3");

        showDialogue();
    }

   
    private void showDialogue() {

        String currentDialogue = dialogues[dialogueIndex];

        // Add a paragraph break before the next dialogue
        if (dialogueIndex > 0) {
            dialogueLabel.setText(
                dialogueLabel.getText() + "\n\n"
            );
        }

        characterIndex = 0;

        typingTimeline = new Timeline(
            new KeyFrame(Duration.millis(25), event -> {

                if (characterIndex < currentDialogue.length()) {

                    dialogueLabel.setText(
                        dialogueLabel.getText() +
                        currentDialogue.charAt(characterIndex)
                    );

                    characterIndex++;
                }
            })
        );

        typingTimeline.setCycleCount(currentDialogue.length());

        typingTimeline.setOnFinished(event -> {

            dialoguePause = new PauseTransition(
                Duration.millis(700)
            );

            dialoguePause.setOnFinished(e -> {

                if (dialogueIndex < dialogues.length - 1) {

                    dialogueIndex++;
                    showDialogue();

                } else {

                    diskSelection.setVisible(true);
                }
            });

            dialoguePause.play();
        });

        typingTimeline.play();
    }


    @FXML
    private void increaseDiskCount() {

        if (diskCount < 10) {
            diskCount++;
            diskCountLabel.setText(String.valueOf(diskCount));
        }
    }

    @FXML
    private void decreaseDiskCount() {

        if (diskCount > 1) {
            diskCount--;
            diskCountLabel.setText(String.valueOf(diskCount));
        }
    }

    @FXML
    private void handleContinue(ActionEvent event) {

        AudioManager.playClickSound();

        System.out.println("Selected disks: " + diskCount);

        try {

            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/game_screen.fxml")
            );

            Parent root = loader.load();

            GameScreenController controller = loader.getController();
            controller.setDiskCount(diskCount);

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root, 1280, 720));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
