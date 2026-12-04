
package com.tristack;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class AudioManager {

    private static MediaPlayer bgMusic;

    public static void playBackgroundMusic() {

        if (bgMusic != null) {
            return;
        }

        String musicPath = AudioManager.class
                .getResource("/audio/bg_music.mp3")
                .toExternalForm();

        Media music = new Media(musicPath);

        bgMusic = new MediaPlayer(music);
        bgMusic.setCycleCount(MediaPlayer.INDEFINITE);
        bgMusic.setVolume(0.35);
        bgMusic.play();
    }

    public static void stopBackgroundMusic() {
        if (bgMusic != null) {
            bgMusic.stop();
            bgMusic.dispose();
            bgMusic = null;
        }
    }

    public static void pauseBackgroundMusic() {
        if (bgMusic != null) {
            bgMusic.pause();
        }
    }

    public static void restartBackgroundMusic() {
        if (bgMusic != null) {
            bgMusic.stop();
            bgMusic.seek(javafx.util.Duration.ZERO);
            bgMusic.play();
        }
    }
    
    public static void playClickSound() {
        String soundPath = AudioManager.class
                .getResource("/audio/click_final.mp3")
                .toExternalForm();

        AudioClip clickSound = new AudioClip(soundPath);
        clickSound.setVolume(0.6);
        clickSound.play();
    }
}
