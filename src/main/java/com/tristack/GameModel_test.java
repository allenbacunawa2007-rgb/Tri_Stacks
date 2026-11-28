package com.tristack;

public class GameModel_test {

    public static void main(String[] args) {

        GameModel game = new GameModel(3);

        // Test initial setup
        System.out.println("Initial setup:");
        System.out.println(game.get_Rod(0));
        System.out.println(game.get_Rod(1));
        System.out.println(game.get_Rod(2));

        // Test valid move
        System.out.println("\nMove A to C: " + game.move_Disk(0, 2));

        // Test invalid move
        System.out.println("Move A to C again: " + game.move_Disk(0, 2));

        // Test undo
        System.out.println("Undo: " + game.undo_Move());

        // Test move counter
        System.out.println("Move count: " + game.get_MoveCount());

        // Test reset
        game.reset_Game();
        System.out.println("\nAfter reset:");
        System.out.println(game.get_Rod(0));
        System.out.println("Move count: " + game.get_MoveCount());

        // Test win detection
        game.move_Disk(0, 2);
        game.move_Disk(0, 1);
        game.move_Disk(2, 1);
        game.move_Disk(0, 2);
        game.move_Disk(1, 0);
        game.move_Disk(1, 2);
        game.move_Disk(0, 2);

        System.out.println("\nGame won: " + game.is_GameWon());
    }
}