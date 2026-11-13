// package com.tristack;

// import javafx.application.Application;
// import javafx.stage.Stage;

// public class Main extends Application {

//     @Override
//     public void start(Stage stage) {

//         stage.setTitle("Tri-Stack: The Tower Puzzle Game");
//         stage.setWidth(1000);
//         stage.setHeight(700);

//         stage.show();
//     }

//     public static void main(String[] args) {
//         launch(args);
//     }
// }

package com.tristack;

public class Main {

    public static void main(String[] args) {

        Rod rodA = new Rod("Rod A");

        rodA.push_Disk(new Disk(3));
        rodA.push_Disk(new Disk(2));
        rodA.push_Disk(new Disk(1));

        System.out.println(rodA);

        System.out.println("Top disk: " + rodA.peek_Disk());

        System.out.println("Removed: " + rodA.pop_Disk());

        System.out.println(rodA);
    }
}