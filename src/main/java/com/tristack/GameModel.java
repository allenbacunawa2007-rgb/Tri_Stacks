package com.tristack;

import java.util.Stack;

public class GameModel {
    
    private Rod[] rods;
    private Stack<Move> move_History;
    private int disk_Count;
    private int move_Count;

    public GameModel(int disk_Count) {

        if (disk_Count < 1 || disk_Count > 10) {
            throw new IllegalArgumentException("Disk count must be between 1 and 10.");
        }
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

    public boolean undo_Move() {

        if (move_History.isEmpty()) {
            return false;
        }

        Move lastMove = move_History.pop();

        int from = lastMove.get_FromRod();
        int to = lastMove.get_ToRod();

        Disk disk = rods[to].pop_Disk();

        rods[from].push_Disk(disk);

        move_Count--;
        return true;
    }

    public Rod get_Rod(int index) {

        if (index < 0|| index >= rods.length) {
            throw  new IllegalArgumentException("Invalid rod index.");
        }

        return rods[index];
    }

    public int get_MoveCount() {
        return move_Count;
    }

    public int get_DiskCount() {
        return disk_Count;
    }

    public void reset_Game() {
        move_History.clear();
        move_Count = 0;
        initializeGame();
    }

    public boolean is_GameWon() {
    for (Rod rod : rods) {
        if (rod.get_DiskCount() == disk_Count) {
            return true;
        }
    }

    return false;
}
}

