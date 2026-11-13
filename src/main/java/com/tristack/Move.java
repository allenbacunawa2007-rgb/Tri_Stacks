package com.tristack;

public class Move {
    
    private final int from_Rod;
    private final int to_Rod;
    private final int disk_Size;

    public Move(int from_Rod, int to_Rod, int disk_Size) {
        this.from_Rod = from_Rod;
        this.to_Rod = to_Rod;
        this.disk_Size = disk_Size;
    }

    public int get_FromRod() {
        return from_Rod;
    }

    public int get_ToRod() {
        return to_Rod;
    }

    public int get_DiskSize() {
        return disk_Size;
    }

    @Override
    public String toString() {
        return "Move disk " + disk_Size +
               " from Rod " + from_Rod +
               " to Rod " + to_Rod;
    }
}
