
package com.tristack;

import javafx.application.Platform;
import javafx.scene.input.MouseEvent;

public class MainMenuController {

    public void handlePlayClick(MouseEvent event) {
        System.out.println("PLAY clicked");
        // Game screen will be connected here later.
    }

    public void handleTutorialClick(MouseEvent event) {
        System.out.println("TUTORIAL clicked");
        // Tutorial screen will be connected here later.
    }

    public void handleCreditsClick(MouseEvent event) {
        System.out.println("CREDITS clicked");
        // Credits screen will be connected here later.
    }

    public void handleExitClick(MouseEvent event) {
        System.out.println("EXIT clicked");
        Platform.exit();
    }
}
