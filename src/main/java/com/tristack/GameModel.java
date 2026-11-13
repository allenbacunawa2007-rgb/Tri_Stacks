package com.tristack;

import java.util.Stack;

public class GameModel {
    
    private Rod[] rods;
    private Stack<Move> move_History;
    private int disk_Count;
    private int move_Count;

    public GameModel(int disk_Count) {
        this.disk_Count = disk_Count;
        this.move_History = new Stack<>();
        this.move_Count = 0;

        initializeGame();
    }

    private void initializeGame() {
        rods = new Rod[3];

        rods[0] = new Rod("A");
        rods[1] = new Rod("B");
        rods[2] = new Rod("C");

        for (int i = disk_Count; i >= 1; i--) {
            rods[0].push_Disk(new Disk(i));
        }
    }

    public boolean move_Disk(int from, int to) {

        if (from < 0 || from >= 3 || to < 0 || to >= 3) {
            return false;
        }

        if (from == to) {
            return false;
        }

        if (rods[from].is_Empty()) {
            return false;
        }

        Disk disk = rods[from].pop_Disk();

        if (!rods[to].push_Disk(disk)) {

            rods[from].push_Disk(disk);
            return false;

        }

        move_History.push(new Move(from, to, disk.get_Size()));

        move_Count++;
        return true;
    }

}
