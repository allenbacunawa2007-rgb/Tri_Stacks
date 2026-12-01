package com.tristack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Rod {
    
    private String name;
    private Stack<Disk> disks;

    public Rod (String name) {
        this.name = name;
        this.disks = new Stack<>();
    }

    public List<Disk> get_Disks() {
        return new ArrayList<>(disks);
    }

    public boolean push_Disk(Disk disk) {

        if (disk == null) {
            return false;
        }

        if (!disks.isEmpty() && disk.get_Size() > disks.peek().get_Size()) {
            return false;
        }

        disks.push(disk);
        return true;
    }

    public Disk pop_Disk() {

        if (disks.isEmpty()) {
            return null;
        }

        return disks.pop();
    }

    public Disk peek_Disk() {

        if (disks.isEmpty()) {
            return null;
        }

        return disks.peek();
    }

    public boolean is_Empty() {
        return disks.isEmpty();
    }

    public int get_DiskCount() {
        return disks.size();
    }

    public String get_Name() {
        return name;
    }

    @Override
    public String toString() {
        return name + ": " + disks;
    }
}
